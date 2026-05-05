package com.thuan.cinema.service;

import java.util.List;
import java.util.Map;

import com.thuan.cinema.model.Seat;

/**
 * Seat Service Interface
 */
public interface SeatService {
    
    /**
     * Get seat layout structure
     */
    List<Map<String, Object>> getSeatLayout();
    
    /**
     * Get all seats
     */
    List<Seat> getAllSeats();
    
    /**
     * Get seats by cinema ID
     */
    List<Seat> getSeatsByCinemaId(Long cinemaId);
    
    /**
     * Update seat status
     */
    Seat updateSeatStatus(Long seatId, String status);
}
