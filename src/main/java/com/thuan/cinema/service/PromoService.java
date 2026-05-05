package com.thuan.cinema.service;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import com.thuan.cinema.model.Promo;

/**
 * Promo Service Interface
 */
public interface PromoService {
    
    /**
     * Get all promos
     */
    List<Promo> getAllPromos();
    
    /**
     * Get valid promo codes with discount percentages
     */
    Map<String, Integer> getValidPromos();
    
    /**
     * Get promo by ID
     */
    Optional<Promo> getPromoById(Long id);
    
    /**
     * Create a new promo
     */
    Promo createPromo(Promo promo);
    
    /**
     * Update an existing promo
     */
    Promo updatePromo(Long id, Promo promo);
    
    /**
     * Delete a promo
     */
    void deletePromo(Long id);
    
    /**
     * Validate promo code and get discount percentage
     */
    Optional<Integer> validatePromoCode(String code);
}
