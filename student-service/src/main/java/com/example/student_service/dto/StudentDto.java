package com.example.student_service.dto;

import jakarta.persistence.Entity;
import lombok.Data;

import java.util.HashMap;
import java.util.List;

@Data
public class StudentDto {
  private Integer id;
   private String studentName;
   private String fatherName;
   private String phoneNumber;
   private String dateOfBirth;
   private Integer courseId;
   private HashMap<String, List<String>> attendance;
}
