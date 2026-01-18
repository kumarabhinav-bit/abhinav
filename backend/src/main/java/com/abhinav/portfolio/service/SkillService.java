package com.abhinav.portfolio.service;

import com.abhinav.portfolio.entity.Skill;
import com.abhinav.portfolio.repository.SkillRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class SkillService {

    private final SkillRepository skillRepository;

    public List<Skill> getAllSkills() {
        return skillRepository.findByIsActiveTrue();
    }

    public List<Skill> getAllSkillsForAdmin() {
        return skillRepository.findAll();
    }

    public Skill createSkill(Skill skill) {
        return skillRepository.save(skill);
    }

    public Skill updateSkill(UUID id, Skill skill) {
        Skill existing = skillRepository.findById(id).orElseThrow(() -> new RuntimeException("Skill not found"));
        existing.setName(skill.getName());
        existing.setLevel(skill.getLevel());
        existing.setCategory(skill.getCategory());
        existing.setIconUrl(skill.getIconUrl());
        existing.setIsActive(skill.getIsActive());
        return skillRepository.save(existing);
    }

    public void deleteSkill(UUID id) {
        skillRepository.deleteById(id);
    }
}
