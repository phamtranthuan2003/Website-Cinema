package com.thuan.cinema.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.thuan.cinema.model.Cinema;
import com.thuan.cinema.repository.CinemaRepository;
import com.thuan.cinema.service.CinemaService;

import lombok.RequiredArgsConstructor;

/**
 * Cinema Service Implementation
 */
@Service
@RequiredArgsConstructor
public class CinemaServiceImpl implements CinemaService {
    
    private final CinemaRepository cinemaRepository;
    
    @Override
    public List<Cinema> getAllCinemas() {
        return cinemaRepository.findAll();
    }
    
    @Override
    public Optional<Cinema> getCinemaById(Long id) {
        return cinemaRepository.findById(id);
    }
    
    @Override
    public Cinema createCinema(Cinema cinema) {
        return cinemaRepository.save(cinema);
    }
    
    @Override
    public Cinema updateCinema(Long id, Cinema cinema) {
        Cinema existing = cinemaRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Cinema not found"));
        existing.setName(cinema.getName());
        existing.setLocation(cinema.getLocation());
        existing.setAddress(cinema.getAddress());
        existing.setSeatCapacity(cinema.getSeatCapacity());
        existing.setPhoneNumber(cinema.getPhoneNumber());
        return cinemaRepository.save(existing);
    }
    
    @Override
    public void deleteCinema(Long id) {
        cinemaRepository.deleteById(id);
    }
}
