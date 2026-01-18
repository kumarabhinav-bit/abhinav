package com.abhinav.portfolio.service;

import com.abhinav.portfolio.entity.Certification;
import com.abhinav.portfolio.repository.CertificationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CertificationService {

    private final CertificationRepository certificationRepository;

    public List<Certification> getAllCertifications() {
        return certificationRepository.findAll(Sort.by(Sort.Direction.DESC, "issueDate"));
    }

    public Certification createCertification(Certification certification) {
        return certificationRepository.save(certification);
    }

    public Certification updateCertification(UUID id, Certification certification) {
        Certification existing = certificationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Certification not found"));
        existing.setTitle(certification.getTitle());
        existing.setOrg(certification.getOrg());
        existing.setIssueDate(certification.getIssueDate());
        existing.setCertUrl(certification.getCertUrl());
        existing.setImageUrl(certification.getImageUrl());
        return certificationRepository.save(existing);
    }

    public void deleteCertification(UUID id) {
        certificationRepository.deleteById(id);
    }
}
