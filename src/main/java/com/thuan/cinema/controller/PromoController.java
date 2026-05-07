package com.thuan.cinema.controller;

import java.util.List;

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
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;

/**
 * Promo Controller - REST API for Promo Management
 */
@RestController
@RequestMapping("/api/promos")
@RequiredArgsConstructor
@Tag(name = "Promos", description = "Promotion Management APIs")
public class PromoController {

    private final PromoService promoService;

    @GetMapping
    @Operation(summary = "Get all promos")
    public ResponseEntity<List<Promo>> getAllPromos() {
        return ResponseEntity.ok(promoService.getAllPromos());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get promo by ID")
    public ResponseEntity<Promo> getPromoById(@PathVariable Long id) {
        return promoService.getPromoById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/validate")
    @Operation(summary = "Validate promo code and get discount percentage")
    public ResponseEntity<Integer> validatePromo(@RequestParam String code) {
        return promoService.validatePromoCode(code)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    @Operation(summary = "Create a new promo")
    public ResponseEntity<Promo> createPromo(@RequestBody Promo promo) {
        return ResponseEntity.status(HttpStatus.CREATED).body(promoService.createPromo(promo));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update a promo")
    public ResponseEntity<Promo> updatePromo(@PathVariable Long id, @RequestBody Promo promo) {
        try {
            return ResponseEntity.ok(promoService.updatePromo(id, promo));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a promo")
    public ResponseEntity<Void> deletePromo(@PathVariable Long id) {
        promoService.deletePromo(id);
        return ResponseEntity.noContent().build();
    }
}
