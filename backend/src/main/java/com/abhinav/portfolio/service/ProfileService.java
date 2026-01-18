package com.abhinav.portfolio.service;

import com.abhinav.portfolio.entity.Profile;
import com.abhinav.portfolio.repository.ProfileRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProfileService {

    private final ProfileRepository profileRepository;

    public Profile getProfile() {
        return profileRepository.findFirstByOrderByIdAsc().orElse(null);
    }

    public Profile updateProfile(Profile profile) {
        // Ensure we are updating the existing one if it exists, or create new
        Optional<Profile> existing = profileRepository.findFirstByOrderByIdAsc();
        if (existing.isPresent()) {
            Profile p = existing.get();
            p.setName(profile.getName());
            p.setHeadline(profile.getHeadline());
            p.setSummary(profile.getSummary());
            p.setEmail(profile.getEmail());
            p.setPhone(profile.getPhone());
            p.setLocation(profile.getLocation());
            p.setLinkedinUrl(profile.getLinkedinUrl());
            p.setGithubUrl(profile.getGithubUrl());
            p.setResumeUrl(profile.getResumeUrl());
            return profileRepository.save(p);
        } else {
            return profileRepository.save(profile);
        }
    }
}
