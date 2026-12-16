package com.bunnies.backend.repository;

import com.bunnies.backend.model.Bunny;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BunnyRepository extends JpaRepository<Bunny, Long> {
}