package com.thuan.cinema.service.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.thuan.cinema.model.Promo;
import com.thuan.cinema.repository.PromoRepository;
import com.thuan.cinema.service.PromoService;

import lombok.RequiredArgsConstructor;

/**
 * Promo Service Implementation
 */
@Service
@RequiredArgsConstructor
public class PromoServiceImpl implements PromoService {
    
    private final PromoRepository promoRepository;
    
    @Override
    public List<Promo> getAllPromos() {
        return promoRepository.findAll();
    }
    
    @Override
    public Map<String, Integer> getValidPromos() {
        Map<String, Integer> validPromos = new HashMap<>();
        
        // Define valid promo codes with discount percentages
        validPromos.put("WELCOME10", 10);
        validPromos.put("SUMMER20", 20);
        validPromos.put("STUDENT15", 15);
        validPromos.put("MEMBER25", 25);
        validPromos.put("FRIEND30", 30);
        validPromos.put("LUCKY50", 50);
        
        return validPromos;
    }
    
    @Override
    public Optional<Promo> getPromoById(Long id) {
        return promoRepository.findById(id);
    }
    
    @Override
    public Promo createPromo(Promo promo) {
        return promoRepository.save(promo);
    }
    
    @Override
    public Promo updatePromo(Long id, Promo promo) {
        Promo existing = promoRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Promo not found"));
        existing.setCode(promo.getCode());
        existing.setTitle(promo.getTitle());
        existing.setDescription(promo.getDescription());
        existing.setDiscountPercentage(promo.getDiscountPercentage());
        existing.setDiscountAmount(promo.getDiscountAmount());
        existing.setStartDate(promo.getStartDate());
        existing.setEndDate(promo.getEndDate());
        existing.setActive(promo.getActive());
        return promoRepository.save(existing);
    }
    
    @Override
    public void deletePromo(Long id) {
        promoRepository.deleteById(id);
    }
    
    @Override
    public Optional<Integer> validatePromoCode(String code) {
        return Optional.ofNullable(getValidPromos().get(code.toUpperCase()));
    }
}
