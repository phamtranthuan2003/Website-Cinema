package com.thuan.cinema.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.thuan.cinema.model.Cinema;
import com.thuan.cinema.service.CinemaService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/cinemas")
@RequiredArgsConstructor
@Tag(name = "Cinemas", description = "Cinema Management APIs")
public class CinemaController {

    private final CinemaService cinemaService;

    @GetMapping
    @Operation(summary = "Get all cinemas")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully retrieved cinemas list")
    })
    public ResponseEntity<List<Cinema>> getAllCinemas() {
        List<Cinema> cinemas = cinemaService.getAllCinemas();
        return ResponseEntity.ok(cinemas);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get cinema by ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Cinema found"),
            @ApiResponse(responseCode = "404", description = "Cinema not found")
    })
    public ResponseEntity<Cinema> getCinemaById(@PathVariable Long id) {
        return cinemaService.getCinemaById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    @Operation(summary = "Create a new cinema")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Cinema created successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid input")
    })
    public ResponseEntity<Cinema> createCinema(@RequestBody Cinema cinema) {
        Cinema createdCinema = cinemaService.createCinema(cinema);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdCinema);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update an existing cinema")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Cinema updated successfully"),
            @ApiResponse(responseCode = "404", description = "Cinema not found")
    })
    public ResponseEntity<Cinema> updateCinema(@PathVariable Long id, @RequestBody Cinema cinema) {
        try {
            Cinema updatedCinema = cinemaService.updateCinema(id, cinema);
            return ResponseEntity.ok(updatedCinema);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a cinema")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Cinema deleted successfully"),
            @ApiResponse(responseCode = "404", description = "Cinema not found")
    })
    public ResponseEntity<Void> deleteCinema(@PathVariable Long id) {
        cinemaService.deleteCinema(id);
        return ResponseEntity.noContent().build();
    }
}
