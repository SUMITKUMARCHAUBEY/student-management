package com.example.admin_service.repository;

import com.example.admin_service.entities.StudentAttendanceTable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentAttendanceTableRepository extends JpaRepository<StudentAttendanceTable, Integer> {
  public StudentAttendanceTable findByStudentId(Integer studentId);
}
