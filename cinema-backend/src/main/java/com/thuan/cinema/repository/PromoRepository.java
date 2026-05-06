package com.thuan.cinema.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.thuan.cinema.model.Promo;

@Repository
public interface PromoRepository extends JpaRepository<Promo, Long> {
    
    Optional<Promo> findByCode(String code);
    
    List<Promo> findByActive(Boolean active);
}
