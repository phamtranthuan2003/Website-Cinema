package com.thuan.cinema.controller;

import java.util.List;
import java.util.Map;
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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.thuan.cinema.model.Promo;
import com.thuan.cinema.service.PromoService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/promos")
@RequiredArgsConstructor
@Tag(name = "Promos", description = "Promo Management APIs")
public class PromoController {

    private final PromoService promoService;

    @GetMapping
    @Operation(summary = "Get all promos")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully retrieved promos list")
    })
    public ResponseEntity<List<Promo>> getAllPromos() {
        List<Promo> promos = promoService.getAllPromos();
        return ResponseEntity.ok(promos);
    }

    @GetMapping("/valid")
    @Operation(summary = "Get valid promo codes")
    public ResponseEntity<Map<String, Integer>> getValidPromos() {
        Map<String, Integer> validPromos = promoService.getValidPromos();
        return ResponseEntity.ok(validPromos);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get promo by ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Promo found"),
            @ApiResponse(responseCode = "404", description = "Promo not found")
    })
    public ResponseEntity<Promo> getPromoById(@PathVariable Long id) {
        return promoService.getPromoById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    @Operation(summary = "Create a new promo")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Promo created successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid input")
    })
    public ResponseEntity<Promo> createPromo(@RequestBody Promo promo) {
        Promo createdPromo = promoService.createPromo(promo);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdPromo);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update an existing promo")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Promo updated successfully"),
            @ApiResponse(responseCode = "404", description = "Promo not found")
    })
    public ResponseEntity<Promo> updatePromo(@PathVariable Long id, @RequestBody Promo promo) {
        try {
            Promo updatedPromo = promoService.updatePromo(id, promo);
            return ResponseEntity.ok(updatedPromo);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a promo")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Promo deleted successfully"),
            @ApiResponse(responseCode = "404", description = "Promo not found")
    })
    public ResponseEntity<Void> deletePromo(@PathVariable Long id) {
        promoService.deletePromo(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/validate")
    @Operation(summary = "Validate promo code")
    public ResponseEntity<Integer> validatePromoCode(@RequestParam String code) {
        return promoService.validatePromoCode(code)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}
