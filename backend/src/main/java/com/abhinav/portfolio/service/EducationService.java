package com.abhinav.portfolio.service;

import com.abhinav.portfolio.entity.Education;
import com.abhinav.portfolio.repository.EducationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class EducationService {

    private final EducationRepository educationRepository;

    public List<Education> getAllEducation() {
        return educationRepository.findAll(Sort.by(Sort.Direction.DESC, "startDate"));
    }

    public Education createEducation(Education education) {
        return educationRepository.save(education);
    }

    public Education updateEducation(UUID id, Education education) {
        Education existing = educationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Education not found"));
        existing.setDegree(education.getDegree());
        existing.setUniversity(education.getUniversity());
        existing.setLocation(education.getLocation());
        existing.setStartDate(education.getStartDate());
        existing.setEndDate(education.getEndDate());
        existing.setIsCurrent(education.getIsCurrent());
        existing.setDescription(education.getDescription());
        return educationRepository.save(existing);
    }

    public void deleteEducation(UUID id) {
        educationRepository.deleteById(id);
    }
}
