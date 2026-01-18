package com.abhinav.portfolio.service;

import com.abhinav.portfolio.entity.Testimonial;
import com.abhinav.portfolio.repository.TestimonialRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TestimonialService {

    private final TestimonialRepository testimonialRepository;

    public List<Testimonial> getAllTestimonials() {
        return testimonialRepository.findAll(Sort.by(Sort.Direction.DESC, "createdAt"));
    }

    public Testimonial createTestimonial(Testimonial testimonial) {
        return testimonialRepository.save(testimonial);
    }

    public Testimonial updateTestimonial(UUID id, Testimonial testimonial) {
        Testimonial existing = testimonialRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Testimonial not found"));
        existing.setName(testimonial.getName());
        existing.setRole(testimonial.getRole());
        existing.setMessage(testimonial.getMessage());
        existing.setPhotoUrl(testimonial.getPhotoUrl());
        existing.setRating(testimonial.getRating());
        return testimonialRepository.save(existing);
    }

    public void deleteTestimonial(UUID id) {
        testimonialRepository.deleteById(id);
    }
}
