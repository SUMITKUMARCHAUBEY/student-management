package com.example.admin_service.controllers;

import com.example.admin_service.dto.SkillDto;
import com.example.admin_service.entities.Skill;
import com.example.admin_service.repository.SkillRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/skill")
public class SkillController {
  private final SkillRepository skillRepository;
  public SkillController(SkillRepository skillRepository) {
    this.skillRepository = skillRepository;
  }
  @GetMapping("/get")
  public List<SkillDto> getAllSkills() {
    List<Skill> skills = skillRepository.findAll();
    return skills.stream().map(this::convertSkillToDto).toList();
  }
  @GetMapping("/get-by-id/{skillId}")
  public SkillDto getSkillById(@PathVariable Integer skillId) {
    Skill skill = skillRepository.findById(skillId).orElse(null);
    if(skill == null) return null;
    return convertSkillToDto(skill);
  }
  @GetMapping("/get-by-department/{departmentId}")
  public List<SkillDto> getSkillByDepartment(@PathVariable Integer departmentId) {
    List<Skill> skills = skillRepository.getSkillsByDepartmentId(departmentId);
    return skills.stream().map(this::convertSkillToDto).toList();
  }
  @PostMapping("/add")
  public SkillDto addSkill(@RequestBody SkillDto skill) {
    Skill skillEntity = new Skill();
    skillEntity.setSkillName(skill.getSkillName());
    skillEntity.setDepartmentId(skill.getDepartmentId());
    Skill savedSkill = skillRepository.save(skillEntity);
    return convertSkillToDto(savedSkill);
  }
  @PostMapping("/update")
  public SkillDto updateSkill(@RequestBody SkillDto skill) {
    Skill foundSkill = skillRepository.findById(skill.getSkillId()).orElse(null);
    if(foundSkill != null) {
      foundSkill.setSkillName(skill.getSkillName());
      foundSkill.setDepartmentId(skill.getDepartmentId());
      Skill updatedSkill = skillRepository.save(foundSkill);
      return convertSkillToDto(updatedSkill);
    }
    return null;
  }
  @DeleteMapping("/delete/{skillId}")
  public String deleteSkill(@PathVariable Integer skillId) {
    try {
      skillRepository.deleteById(skillId);
      return "Skill deleted";
    } catch (Exception e) {
      return "Skill not found";
    }
  }

  private SkillDto convertSkillToDto(Skill skill) {
    SkillDto skillDto = new SkillDto();
    skillDto.setSkillId(skill.getSkillId());
    skillDto.setSkillName(skill.getSkillName());
    skillDto.setDepartmentId(skill.getDepartmentId());
    return skillDto;
  }
}
