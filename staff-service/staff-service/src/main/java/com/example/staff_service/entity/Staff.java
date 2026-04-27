package com.example.staff_service.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

import java.util.List;

@Data
@Entity
public class Staff {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Integer staffId;
  private String staffName;
  private String dateOfBirth;
  private String phone;
  private String address;
  private Integer departmentId;
  private List<Integer> skills;
}
