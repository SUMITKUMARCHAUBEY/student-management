package com.example.staff_service.ipc;

import com.example.staff_service.dto.DepartmentDto;
import com.example.staff_service.dto.SkillDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient("ADMIN-SERVICE")
public interface AdminFeignClientService {
  @GetMapping("department/get-by-id/{departmentId}")
  public DepartmentDto getDepartmentById(@PathVariable Integer departmentId);

  @GetMapping("skill/get-by-id/{skillId}")
  public SkillDto getSkillById(@PathVariable Integer skillId);


}
