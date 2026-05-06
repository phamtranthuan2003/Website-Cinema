package com.thuan.cinema.service;

import java.util.List;
import java.util.Optional;

import com.thuan.cinema.model.Movie;

public interface MovieService {
    
    List<Movie> getAllMovies();
    
    Optional<Movie> getMovieById(Long id);
    
    Movie createMovie(Movie movie);
    
    Movie updateMovie(Long id, Movie movie);
    
    void deleteMovie(Long id);
    
    List<Movie> searchByGenre(String genre);
    
    List<Movie> searchByTitle(String title);
    
    List<Movie> getMoviesByStatus(String status);
}
