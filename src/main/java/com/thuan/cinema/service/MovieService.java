package com.thuan.cinema.service;

import java.util.List;
import java.util.Optional;

import com.thuan.cinema.model.Movie;

/**
 * Movie Service Interface
 */
public interface MovieService {
    
    /**
     * Get all movies
     */
    List<Movie> getAllMovies();
    
    /**
     * Get movie by ID
     */
    Optional<Movie> getMovieById(Long id);
    
    /**
     * Create a new movie
     */
    Movie createMovie(Movie movie);
    
    /**
     * Update an existing movie
     */
    Movie updateMovie(Long id, Movie movie);
    
    /**
     * Delete a movie
     */
    void deleteMovie(Long id);
    
    /**
     * Search movies by genre
     */
    List<Movie> searchByGenre(String genre);
    
    /**
     * Search movies by title
     */
    List<Movie> searchByTitle(String title);
}
