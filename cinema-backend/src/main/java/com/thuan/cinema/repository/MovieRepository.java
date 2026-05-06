package com.thuan.cinema.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.thuan.cinema.model.Movie;

@Repository
public interface MovieRepository extends JpaRepository<Movie, Long> {
    
    List<Movie> findByGenre(String genre);
    
    List<Movie> findByTitleContainingIgnoreCase(String title);
    
    List<Movie> findByRatingGreaterThanEqual(Double rating);

    List<Movie> findByStatus(String status);
}
