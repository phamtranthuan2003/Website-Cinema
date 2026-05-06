package com.thuan.cinema.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.thuan.cinema.model.Seat;

@Repository
public interface SeatRepository extends JpaRepository<Seat, Long> {
    
    List<Seat> findByCinemaId(Long cinemaId);
    
    List<Seat> findByRowAndCinemaId(String row, Long cinemaId);
}
