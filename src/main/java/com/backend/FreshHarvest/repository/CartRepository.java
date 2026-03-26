package com.backend.FreshHarvest.repository;

import com.backend.FreshHarvest.models.Cart;
import com.backend.FreshHarvest.models.User;
import jdk.jfr.Registered;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

@Registered
public interface CartRepository extends JpaRepository<Cart, UUID> {
    Optional<Cart> findByUser(User user);
}
