package com.example.staff_service.controller;
import com.example.staff_service.dto.DepartmentDto;
import com.example.staff_service.dto.SkillDto;
import com.example.staff_service.dto.StaffDto;
import com.example.staff_service.entity.Staff;
import com.example.staff_service.ipc.AdminFeignClientService;
import com.example.staff_service.repository.StaffRepository;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/staff")
public class StaffController {
  AdminFeignClientService adminFeignClientService;
  StaffRepository staffRepository;

  public StaffController(StaffRepository staffRepository, AdminFeignClientService adminFeignClientService) {
    this.adminFeignClientService = adminFeignClientService;
    this.staffRepository = staffRepository;
  }

  @GetMapping("/get/{staffId}")
  public StaffDto getStaff(@PathVariable Integer staffId) {
    Staff foundStaff= staffRepository.findById(staffId).orElse(null);
    if (foundStaff == null) return null;
    return convertStaffToDto(foundStaff);
  }

  @GetMapping("/get")
  public List<StaffDto> getAllStaff() {
    List<Staff> staffList = staffRepository.findAll();
    return staffList.stream().map(this::convertStaffToDto).toList();
  }

  @PostMapping("/add")
  public StaffDto addStaff(@RequestBody StaffDto staffDto) {
    Staff staff = convertStaffDtoToStaff(staffDto);
    Staff savedStaff = staffRepository.save(staff);
    return convertStaffToDto(savedStaff);
  }

  @PostMapping("/update")
  public StaffDto updateStaff(@RequestBody StaffDto staffDto) {
    Staff staff = staffRepository.findById(staffDto.getStaffId()).orElse(null);
    if (staff == null) return null;
    staff.setStaffName(staffDto.getStaffName());
    staff.setDateOfBirth(staffDto.getDateOfBirth());
    staff.setPhone(staffDto.getPhone());
    staff.setAddress(staff.getAddress());
    staff.setDepartmentId(staffDto.getDepartmentId());
    Staff savedStaff = staffRepository.save(staff);
    return convertStaffToDto(savedStaff);
  }

  @GetMapping("/assign-skill/{staffId}/{skillId}")
  public String assignSkill(@PathVariable Integer staffId, @PathVariable Integer skillId) {
    Staff staff = staffRepository.findById(staffId).orElse(null);
    if (staff == null) return "Staff not found";
    SkillDto skill = adminFeignClientService.getSkillById(skillId);
    if (skill==null || skill.getSkillId() == null) return "Skill not found";
    if(staff.getSkills() == null){
      staff.setSkills(List.of(skillId));
    }else if(staff.getSkills().contains(skillId)){
      return "Skill already assigned";
    } else {
      staff.getSkills().add(skillId);
    }
    try{
    staffRepository.save(staff);
    return "Skill assigned successfully";
    } catch (Exception e) {
      return "Error assigning skill: " + e.getMessage();
    }
  }

  @DeleteMapping ("/delete/{staffId}")
  public String deleteStaff(@PathVariable Integer staffId) {
    try{
      staffRepository.deleteById(staffId);
      return "Staff deleted successfully";
    } catch (Exception e) {
      return "Error deleting staff: " + e.getMessage();
    }
  }

  private StaffDto convertStaffToDto(Staff staff) {
    StaffDto staffDto = new StaffDto();
    staffDto.setStaffId(staff.getStaffId());
    staffDto.setStaffName(staff.getStaffName());
    staffDto.setAddress(staff.getAddress());
    staffDto.setPhone(staff.getPhone());
    staffDto.setDateOfBirth(staff.getDateOfBirth());
    DepartmentDto departmentDto = adminFeignClientService.getDepartmentById(staff.getDepartmentId());
    staffDto.setDepartmentName(departmentDto.getDepartmentName());
    staffDto.setDepartmentId(departmentDto.getDepartmentId());
    List<Integer> skillsIds = staff.getSkills();
    if (skillsIds != null) {
      List<String> skills = staff.getSkills().stream().map(skillId -> {
        return adminFeignClientService.getSkillById(skillId).getSkillName();
      }).toList();
      staffDto.setSkills(skills);
    }
    return staffDto;
  }

  private Staff convertStaffDtoToStaff(StaffDto staffDto) {
    Staff staff = new Staff();
    staff.setStaffName(staffDto.getStaffName());
    staff.setDateOfBirth(staffDto.getDateOfBirth());
    staff.setPhone(staffDto.getPhone());
    staff.setAddress(staff.getAddress());
    staff.setDepartmentId(staffDto.getDepartmentId());
    return staff;
  }
}
