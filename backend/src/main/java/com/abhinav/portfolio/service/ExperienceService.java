package com.abhinav.portfolio.service;

import com.abhinav.portfolio.entity.Experience;
import com.abhinav.portfolio.repository.ExperienceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ExperienceService {

    private final ExperienceRepository experienceRepository;

    public List<Experience> getAllExperience() {
        return experienceRepository.findAll(Sort.by(Sort.Direction.DESC, "startDate"));
    }

    public Experience createExperience(Experience experience) {
        return experienceRepository.save(experience);
    }

    public Experience updateExperience(UUID id, Experience experience) {
        Experience existing = experienceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Experience not found"));
        existing.setTitle(experience.getTitle());
        existing.setCompany(experience.getCompany());
        existing.setLocation(experience.getLocation());
        existing.setStartDate(experience.getStartDate());
        existing.setEndDate(experience.getEndDate());
        existing.setIsCurrent(experience.getIsCurrent());
        existing.setDescription(experience.getDescription());
        return experienceRepository.save(existing);
    }

    public void deleteExperience(UUID id) {
        experienceRepository.deleteById(id);
    }
}
