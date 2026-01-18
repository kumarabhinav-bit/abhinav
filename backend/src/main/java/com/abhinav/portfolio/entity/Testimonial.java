package com.abhinav.portfolio.entity;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Entity
@Table(name = "testimonials", schema = "public")
public class Testimonial {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;

    @Column(nullable = false)
    private String name;

    private String role;
    private String message;

    @Column(name = "photo_url")
    private String photoUrl;

    private Integer rating;

    @CreationTimestamp
    @Column(name = "created_at")
    private LocalDateTime createdAt;
}
