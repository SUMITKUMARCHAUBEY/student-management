package com.example.admin_service.controllers;

import com.example.admin_service.dto.StudentAttendanceDto;
import com.example.admin_service.entities.StudentAttendanceTable;
import com.example.admin_service.repository.StudentAttendanceTableRepository;
import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

@RestController
@RequestMapping("/attendance")
public class AttendanceController {
  StudentAttendanceTableRepository attendanceRepository;
  public AttendanceController(StudentAttendanceTableRepository attendanceRepository) {
    this.attendanceRepository = attendanceRepository;
  }

  @PostMapping("/register")
  public String registerAttendance(@RequestBody StudentAttendanceDto attendanceString) {
    StudentAttendanceTable newAttendance = new StudentAttendanceTable();
    newAttendance.setStudentId(attendanceString.getStudentId());
    newAttendance.setAttandanceString("");
    StudentAttendanceTable existingAttendance = attendanceRepository.findByStudentId(attendanceString.getStudentId());
    if(existingAttendance != null) return "Attendance already registered";
    StudentAttendanceTable savedAttendance = attendanceRepository.save(newAttendance);
    if( savedAttendance.getId() != null) return "Attendance registered successfully";
    return "Attendance registration failed";
  }

  @GetMapping("/mark-present/{studentId}")
  public String markPresent(@PathVariable Integer studentId) {
    try {
      StudentAttendanceTable attendance = attendanceRepository.findByStudentId(studentId);
      if(attendance == null) return "Student not found";

      String attendanceString = attendance.getAttandanceString();

      String today = getAttendanceString(attendance);

      if(attendanceString.contains(today)) return "Attendance already marked as present";

      if(attendanceString.isEmpty()) {
        attendanceString = today;
      }
      else {
        attendanceString += today + ",";
      }
      attendance.setAttandanceString(attendanceString);
      attendanceRepository.save(attendance);
      return "Attendance marked as present";
    } catch (Exception e) {
      throw new RuntimeException(e);
    }
  }

  @GetMapping("/mark-absent/{studentId}")
  public String markAbsent(@PathVariable Integer studentId) {
    try{
      StudentAttendanceTable attendance = attendanceRepository.findByStudentId(studentId);
      if(attendance == null) return "Student not found";
      String attendanceString = attendance.getAttandanceString();
      String today = getAttendanceString(attendance);
      if(attendanceString.contains(today)) {
        attendanceString = attendanceString.replace(today, "");
        attendance.setAttandanceString(attendanceString);
        attendanceRepository.save(attendance);
      } else {
        return "Attendance already marked as absent";
      }
      return "Attendance marked as absent";
    } catch (Exception e) {
      throw new RuntimeException(e);
    }

  }

  @GetMapping("/get-attendance/{studentId}")
  public ResponseEntity<?> getAttendance(@PathVariable Integer studentId){
    try {
      StudentAttendanceTable attendance = attendanceRepository.findByStudentId(studentId);
      if(attendance == null){
        return ResponseEntity.ok(new HashMap<String, List<String>>());
      }
      String attStr= attendance.getAttandanceString();
      List<String> attArr = Arrays.stream(attStr.split(",")).toList();
      HashMap<String,List<String>> attendanceMap = new HashMap<>();
      attArr.stream().forEach(date->{
        if(date.isBlank()) return;
        String month = Arrays.stream(date.split("-")).toList().get(1);
        if(!month.isBlank()){
        List<String> datesArr = attendanceMap.get(month);
        if(datesArr == null) {
          datesArr = new ArrayList<>();
          datesArr.add(date);
        } else {
          datesArr.add(date);
        }
        attendanceMap.put(month, datesArr);
        }
      });
      return ResponseEntity.status(200).body(attendanceMap);
    } catch (Exception e) {
      throw new RuntimeException(e);
    }
  }

  private String getAttendanceString(StudentAttendanceTable attendance) {
    LocalDate date = LocalDate.now();
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
    return date.format(formatter);
  }

}
