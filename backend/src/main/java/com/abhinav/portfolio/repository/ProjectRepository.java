package com.abhinav.portfolio.repository;

import com.abhinav.portfolio.entity.Project;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface ProjectRepository extends JpaRepository<Project, UUID> {
    List<Project> findByStatus(String status); // e.g. "published"

    List<Project> findByIsFeaturedTrue();
}
