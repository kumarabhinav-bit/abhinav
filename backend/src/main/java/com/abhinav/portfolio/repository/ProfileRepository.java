package com.abhinav.portfolio.repository;

import com.abhinav.portfolio.entity.Profile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface ProfileRepository extends JpaRepository<Profile, UUID> {
    // We assume there's only one profile usually, code can just get the first one
    Optional<Profile> findFirstByOrderByIdAsc();
}
