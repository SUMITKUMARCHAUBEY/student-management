package com.example.admin_service.controllers;

import com.example.admin_service.dto.DepartmentDto;
import com.example.admin_service.entities.Department;
import com.example.admin_service.repository.DepartmentRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/department")
public class DepartmentController {
  DepartmentRepository departmentRepository;
  public DepartmentController(DepartmentRepository departmentRepository) {
    this.departmentRepository = departmentRepository;
  }
  @GetMapping("/get-all")
  public Iterable<DepartmentDto> getAllDepartments() {
    List<Department> departments = departmentRepository.findAll();
    return departments.stream().map(this::convertDepartmentToDto).toList();
  }
  @GetMapping("/get-by-id/{departmentId}")
  public DepartmentDto getDepartmentById(@PathVariable Integer departmentId) {
    Department foundDepartment = departmentRepository.findById(departmentId).orElse(null);
    if(foundDepartment != null) {
      return convertDepartmentToDto(foundDepartment);
    }
    return null;
  }
  @PostMapping("/add")
  public DepartmentDto addDepartment(@RequestBody DepartmentDto department) {
    Department departmentEntity = new Department();
    departmentEntity.setDepartmentName(department.getDepartmentName());
    Department savedDepartment = departmentRepository.save(departmentEntity);
    return convertDepartmentToDto(savedDepartment);
  }

  @PostMapping("/update")
  public DepartmentDto updateDepartment(@RequestBody Department department) {
    Department foundDepartment = departmentRepository.findById(department.getDepartmentId()).orElse(null);
    if (foundDepartment != null) {
      foundDepartment.setDepartmentName(department.getDepartmentName());
      Department updatedDepartment = departmentRepository.save(foundDepartment);
      return convertDepartmentToDto(updatedDepartment);
    }
    return null;
  }

  @DeleteMapping("/delete/{departmentId}")
  public void deleteDepartment(@PathVariable Integer departmentId) {
    departmentRepository.deleteById(departmentId);
  }

  private DepartmentDto convertDepartmentToDto(Department department) {
    DepartmentDto departmentDto = new DepartmentDto();
    departmentDto.setDepartmentId(department.getDepartmentId());
    departmentDto.setDepartmentName(department.getDepartmentName());
    return departmentDto;
  }
}
