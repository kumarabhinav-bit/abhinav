package com.abhinav.portfolio.service;

import com.abhinav.portfolio.entity.Project;
import com.abhinav.portfolio.repository.ProjectRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ProjectService {

    private final ProjectRepository projectRepository;

    public List<Project> getPublishedProjects() {
        return projectRepository.findByStatus("published");
    }

    public Project getProject(UUID id) {
        return projectRepository.findById(id).orElseThrow(() -> new RuntimeException("Project not found"));
    }

    public List<Project> getAllProjectsForAdmin() {
        return projectRepository.findAll();
    }

    public Project createProject(Project project) {
        return projectRepository.save(project);
    }

    public Project updateProject(UUID id, Project project) {
        Project existing = projectRepository.findById(id).orElseThrow(() -> new RuntimeException("Project not found"));
        existing.setTitle(project.getTitle());
        existing.setShortDesc(project.getShortDesc());
        existing.setLongDesc(project.getLongDesc());
        existing.setTechStack(project.getTechStack());
        existing.setGithubUrl(project.getGithubUrl());
        existing.setLiveUrl(project.getLiveUrl());
        existing.setCoverImage(project.getCoverImage());
        existing.setGalleryImages(project.getGalleryImages());
        existing.setIsFeatured(project.getIsFeatured());
        existing.setStatus(project.getStatus());
        return projectRepository.save(existing);
    }

    public void deleteProject(UUID id) {
        projectRepository.deleteById(id);
    }
}
