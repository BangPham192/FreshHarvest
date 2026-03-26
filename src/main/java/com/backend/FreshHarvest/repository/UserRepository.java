package com.backend.FreshHarvest.repository;

import com.backend.FreshHarvest.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface UserRepository extends JpaRepository<User, UUID> {
    User findByPublicId(UUID uuid);
    User findByEmail(String email);
}
