package com.thuan.cinema.service;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import com.thuan.cinema.model.Promo;

public interface PromoService {
    
    List<Promo> getAllPromos();
    
    Map<String, Integer> getValidPromos();
    
    Optional<Promo> getPromoById(Long id);
    
    Promo createPromo(Promo promo);
    
    Promo updatePromo(Long id, Promo promo);
    
    void deletePromo(Long id);
    
    Optional<Integer> validatePromoCode(String code);
}
