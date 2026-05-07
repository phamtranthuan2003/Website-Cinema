package com.thuan.cinema.controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.thuan.cinema.model.Seat;
import com.thuan.cinema.service.SeatService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;

/**
 * Seat Controller - REST API for Seat Management
 */
@RestController
@RequestMapping("/api/seats")
@RequiredArgsConstructor
@Tag(name = "Seats", description = "Seat Management APIs")
public class SeatController {

    private final SeatService seatService;

    @GetMapping
    @Operation(summary = "Get all seats")
    public ResponseEntity<List<Seat>> getAllSeats() {
        return ResponseEntity.ok(seatService.getAllSeats());
    }

    @GetMapping("/layout")
    @Operation(summary = "Get seat layout structure")
    public ResponseEntity<List<Map<String, Object>>> getSeatLayout() {
        return ResponseEntity.ok(seatService.getSeatLayout());
    }

    @GetMapping("/cinema/{cinemaId}")
    @Operation(summary = "Get seats by cinema ID")
    public ResponseEntity<List<Seat>> getSeatsByCinemaId(@PathVariable Long cinemaId) {
        return ResponseEntity.ok(seatService.getSeatsByCinemaId(cinemaId));
    }

    @PutMapping("/{id}/status")
    @Operation(summary = "Update seat status")
    public ResponseEntity<Seat> updateSeatStatus(@PathVariable Long id, @RequestParam String status) {
        try {
            return ResponseEntity.ok(seatService.updateSeatStatus(id, status));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
