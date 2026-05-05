package com.thuan.cinema.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.thuan.cinema.model.Cinema;

/**
 * Cinema Repository - Data access for Cinema entity
 */
@Repository
public interface CinemaRepository extends JpaRepository<Cinema, Long> {
    // Add custom query methods if needed
}
