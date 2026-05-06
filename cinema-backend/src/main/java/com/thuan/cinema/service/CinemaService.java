package com.thuan.cinema.service;

import java.util.List;
import java.util.Optional;

import com.thuan.cinema.model.Cinema;

public interface CinemaService {
    
    List<Cinema> getAllCinemas();
    
    Optional<Cinema> getCinemaById(Long id);
    
    Cinema createCinema(Cinema cinema);
    
    Cinema updateCinema(Long id, Cinema cinema);
    
    void deleteCinema(Long id);
}
