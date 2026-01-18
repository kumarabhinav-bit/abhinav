package com.abhinav.portfolio.controller;

import com.abhinav.portfolio.entity.Certification;
import com.abhinav.portfolio.service.CertificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class CertificationController {

    private final CertificationService certificationService;

    // Public
    @GetMapping("/certifications")
    public ResponseEntity<List<Certification>> getCertifications() {
        return ResponseEntity.ok(certificationService.getAllCertifications());
    }

    // Admin
    @PostMapping("/admin/certifications")
    public ResponseEntity<Certification> createCertification(@RequestBody Certification certification) {
        return ResponseEntity.ok(certificationService.createCertification(certification));
    }

    @PutMapping("/admin/certifications/{id}")
    public ResponseEntity<Certification> updateCertification(@PathVariable UUID id,
            @RequestBody Certification certification) {
        return ResponseEntity.ok(certificationService.updateCertification(id, certification));
    }

    @DeleteMapping("/admin/certifications/{id}")
    public ResponseEntity<Void> deleteCertification(@PathVariable UUID id) {
        certificationService.deleteCertification(id);
        return ResponseEntity.noContent().build();
    }
}
