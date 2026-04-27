package com.example.staff_service.dto;

import lombok.Data;

import java.util.List;

@Data
public class StaffDto {
  private Integer staffId;
  private String staffName;
  private String dateOfBirth;
  private String phone;
  private String address;
  private String departmentName;
  private Integer departmentId;
  private List<String> skills;
}
