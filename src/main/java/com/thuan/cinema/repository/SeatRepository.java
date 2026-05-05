package com.thuan.cinema.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.thuan.cinema.model.Seat;

/**
 * Seat Repository - Data access for Seat entity
 */
@Repository
public interface SeatRepository extends JpaRepository<Seat, Long> {
    
    /**
     * Find all seats by cinema ID
     */
    List<Seat> findByCinemaId(Long cinemaId);
    
    /**
     * Find seats by row and cinema ID
     */
    List<Seat> findByRowAndCinemaId(String row, Long cinemaId);
}
