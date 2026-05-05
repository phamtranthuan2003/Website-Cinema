package com.thuan.cinema.service.impl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.thuan.cinema.model.Seat;
import com.thuan.cinema.repository.SeatRepository;
import com.thuan.cinema.service.SeatService;

import lombok.RequiredArgsConstructor;

/**
 * Seat Service Implementation
 */
@Service
@RequiredArgsConstructor
public class SeatServiceImpl implements SeatService {
    
    private final SeatRepository seatRepository;
    
    @Override
    public List<Map<String, Object>> getSeatLayout() {
        List<Map<String, Object>> layout = new ArrayList<>();
        
        // Define seat layout structure (Rows A-H with different VIP seats)
        String[] rows = {"A", "B", "C", "D", "E", "F", "G", "H"};
        
        for (String row : rows) {
            Map<String, Object> rowData = new HashMap<>();
            rowData.put("row", row);
            rowData.put("count", 10); // 10 seats per row
            
            // VIP seats at positions 4-7 (middle seats) for rows E and F
            List<Integer> vip = new ArrayList<>();
            if (row.equals("E") || row.equals("F")) {
                for (int i = 4; i <= 7; i++) {
                    vip.add(i);
                }
            }
            rowData.put("vip", vip);
            
            // Booked seats (sample data)
            List<Integer> booked = new ArrayList<>();
            if (row.equals("A") || row.equals("B")) {
                booked.add(5);
                booked.add(6);
            }
            rowData.put("booked", booked);
            
            layout.add(rowData);
        }
        
        return layout;
    }
    
    @Override
    public List<Seat> getAllSeats() {
        return seatRepository.findAll();
    }
    
    @Override
    public List<Seat> getSeatsByCinemaId(Long cinemaId) {
        return seatRepository.findByCinemaId(cinemaId);
    }
    
    @Override
    public Seat updateSeatStatus(Long seatId, String status) {
        Seat seat = seatRepository.findById(seatId)
            .orElseThrow(() -> new RuntimeException("Seat not found"));
        seat.setStatus(status);
        return seatRepository.save(seat);
    }
}
