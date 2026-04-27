package com.example.admin_service.dto;

import lombok.Data;

@Data
public class StudentAttendanceDto {
  private Integer studentId;
  private String attendanceString;
}
