package com.thuan.cinema.service;

import java.util.List;
import java.util.Map;

import com.thuan.cinema.model.Seat;

public interface SeatService {
    
    List<Map<String, Object>> getSeatLayout();
    
    List<Seat> getAllSeats();
    
    List<Seat> getSeatsByCinemaId(Long cinemaId);
    
    Seat updateSeatStatus(Long seatId, String status);
}
