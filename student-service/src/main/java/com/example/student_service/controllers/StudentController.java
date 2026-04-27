package com.example.student_service.controllers;

import com.example.student_service.dto.StudentAttendanceDto;
import com.example.student_service.dto.StudentDto;
import com.example.student_service.entities.Student;
import com.example.student_service.ipc.AttendanceOpenfeignClient;
import com.example.student_service.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;

@RestController
@RequestMapping("/student")
public class StudentController {

  StudentRepository studentRepository;
  @Autowired
  AttendanceOpenfeignClient attendanceOpenfeignClient;
  public StudentController(StudentRepository studentRepository) {
    this.studentRepository = studentRepository;
  }
  @PostMapping("/register")
  public String registerStudent(@RequestBody StudentDto student){
    Student studentEntity = new Student();
    studentEntity.setStudentName(student.getStudentName());
    studentEntity.setFatherName(student.getFatherName());
    studentEntity.setPhoneNumber(student.getPhoneNumber());
    studentEntity.setDateOfBirth(student.getDateOfBirth());
    studentEntity.setCourseId(student.getCourseId());

    Student savedStudent = studentRepository.save(studentEntity);
    if(savedStudent.getId()==null) return "Student Registration Failed";
    StudentAttendanceDto studentAttendanceDto = new StudentAttendanceDto();
    studentAttendanceDto.setStudentId(savedStudent.getId());
    String res= attendanceOpenfeignClient.registerAttendance(studentAttendanceDto);
    if(res.equals("Attendance Registered Successfully")) return "Student Registered Successfully";
    else return "Student Registration Failed";
  }

  @DeleteMapping("/delete/{id}")
  public String deleteStudent(@PathVariable Integer id){
    try{
      studentRepository.deleteById(id);
      return "Student Deleted Successfully";
    } catch (Exception e){
      return "Student Deletion Failed";
    }
  }
  @GetMapping("/get/{id}")
  public StudentDto getStudent(@PathVariable Integer id){
    Student foundStudent = studentRepository.findById(id).orElse(null);
    if(foundStudent==null) return null;
    return convertStudentToDto(foundStudent);
  }

  @GetMapping("/getAll")
  public Iterable<StudentDto> getAllStudents(){
    List<Student> students = studentRepository.findAll();
    return students.stream().map(this::convertStudentToDto).toList();
  }

  private StudentDto convertStudentToDto(Student std){
    StudentDto stdDto = new StudentDto();
    stdDto.setId(std.getId());
    stdDto.setStudentName(std.getStudentName());
    stdDto.setFatherName(std.getFatherName());
    stdDto.setPhoneNumber(std.getPhoneNumber());
    stdDto.setDateOfBirth(std.getDateOfBirth());
    stdDto.setCourseId(std.getCourseId());
    ResponseEntity<HashMap<String, List<String>>> attendanceResponse = attendanceOpenfeignClient.getAttendance(std.getId());
    if(attendanceResponse.getBody()!=null){
      stdDto.setAttendance(attendanceResponse.getBody());
    }
    return stdDto;
  }

}
