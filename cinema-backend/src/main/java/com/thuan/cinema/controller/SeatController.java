package com.thuan.cinema.controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.thuan.cinema.model.Seat;
import com.thuan.cinema.service.SeatService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/seats")
@RequiredArgsConstructor
@Tag(name = "Seats", description = "Seat Management APIs")
public class SeatController {

    private final SeatService seatService;

    @GetMapping("/layout")
    @Operation(summary = "Get seat layout")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully retrieved seat layout")
    })
    public ResponseEntity<List<Map<String, Object>>> getSeatLayout() {
        List<Map<String, Object>> layout = seatService.getSeatLayout();
        return ResponseEntity.ok(layout);
    }

    @GetMapping
    @Operation(summary = "Get all seats")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully retrieved seats list")
    })
    public ResponseEntity<List<Seat>> getAllSeats() {
        List<Seat> seats = seatService.getAllSeats();
        return ResponseEntity.ok(seats);
    }

    @GetMapping("/cinema/{cinemaId}")
    @Operation(summary = "Get seats by cinema ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Seats found"),
            @ApiResponse(responseCode = "404", description = "Cinema not found")
    })
    public ResponseEntity<List<Seat>> getSeatsByCinemaId(@PathVariable Long cinemaId) {
        List<Seat> seats = seatService.getSeatsByCinemaId(cinemaId);
        return ResponseEntity.ok(seats);
    }

    @PutMapping("/{seatId}/status")
    @Operation(summary = "Update seat status")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Seat status updated successfully"),
            @ApiResponse(responseCode = "404", description = "Seat not found")
    })
    public ResponseEntity<Seat> updateSeatStatus(@PathVariable Long seatId, @RequestBody Map<String, String> request) {
        String status = request.get("status");
        Seat updatedSeat = seatService.updateSeatStatus(seatId, status);
        return ResponseEntity.ok(updatedSeat);
    }
}
