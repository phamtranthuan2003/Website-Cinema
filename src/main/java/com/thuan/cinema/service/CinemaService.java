package com.thuan.cinema.service;

import java.util.List;
import java.util.Optional;

import com.thuan.cinema.model.Cinema;

/**
 * Cinema Service Interface
 */
public interface CinemaService {
    
    /**
     * Get all cinemas
     */
    List<Cinema> getAllCinemas();
    
    /**
     * Get cinema by ID
     */
    Optional<Cinema> getCinemaById(Long id);
    
    /**
     * Create a new cinema
     */
    Cinema createCinema(Cinema cinema);
    
    /**
     * Update an existing cinema
     */
    Cinema updateCinema(Long id, Cinema cinema);
    
    /**
     * Delete a cinema
     */
    void deleteCinema(Long id);
}
