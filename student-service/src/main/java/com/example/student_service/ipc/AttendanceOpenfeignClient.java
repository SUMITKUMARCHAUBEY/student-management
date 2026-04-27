package com.example.student_service.ipc;

import com.example.student_service.dto.StudentAttendanceDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.HashMap;
import java.util.List;

@FeignClient("ADMIN-SERVICE")
public interface AttendanceOpenfeignClient {
  @PostMapping("attendance/register")
  public String registerAttendance(@RequestBody StudentAttendanceDto studentAttendanceDto);

  @GetMapping("attendance/get-attendance/{studentId}")
  public ResponseEntity<HashMap<String, List<String>>> getAttendance(@PathVariable Integer studentId);

}
