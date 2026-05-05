package com.thuan.cinema.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.thuan.cinema.model.Promo;

/**
 * Promo Repository - Data access for Promo entity
 */
@Repository
public interface PromoRepository extends JpaRepository<Promo, Long> {
    
    /**
     * Find promo by code
     */
    Optional<Promo> findByCode(String code);
    
    /**
     * Find all active promos
     */
    List<Promo> findByActive(Boolean active);
}
