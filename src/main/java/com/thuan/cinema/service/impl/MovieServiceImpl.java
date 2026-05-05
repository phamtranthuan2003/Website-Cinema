package com.thuan.cinema.service.impl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.thuan.cinema.model.Movie;
import com.thuan.cinema.repository.MovieRepository;
import com.thuan.cinema.service.MovieService;

import lombok.RequiredArgsConstructor;

/**
 * Movie Service Implementation
 */
@Service
@RequiredArgsConstructor
public class MovieServiceImpl implements MovieService {

    private final MovieRepository movieRepository;

    @Override
    public List<Movie> getAllMovies() {
        return movieRepository.findAll();
    }

    @Override
    public Optional<Movie> getMovieById(Long id) {
        return movieRepository.findById(id);
    }

    @Override
    public Movie createMovie(Movie movie) {
        movie.setCreatedAt(LocalDateTime.now());
        movie.setUpdatedAt(LocalDateTime.now());
        return movieRepository.save(movie);
    }

    @Override
    public Movie updateMovie(Long id, Movie movie) {
        return movieRepository.findById(id)
                .map(existingMovie -> {
                    existingMovie.setTitle(movie.getTitle());
                    existingMovie.setDescription(movie.getDescription());
                    existingMovie.setGenre(movie.getGenre());
                    existingMovie.setDuration(movie.getDuration());
                    existingMovie.setLanguage(movie.getLanguage());
                    existingMovie.setDirector(movie.getDirector());
                    existingMovie.setPosterUrl(movie.getPosterUrl());
                    existingMovie.setRating(movie.getRating());
                    existingMovie.setReleaseDate(movie.getReleaseDate());
                    existingMovie.setUpdatedAt(LocalDateTime.now());
                    return movieRepository.save(existingMovie);
                })
                .orElseThrow(() -> new RuntimeException("Movie not found with id: " + id));
    }

    @Override
    public void deleteMovie(Long id) {
        movieRepository.deleteById(id);
    }

    @Override
    public List<Movie> searchByGenre(String genre) {
        return movieRepository.findByGenre(genre);
    }

    @Override
    public List<Movie> searchByTitle(String title) {
        return movieRepository.findByTitleContainingIgnoreCase(title);
    }

    /**
     * Get movies now showing
     */
    public List<Movie> getMoviesNow() {
        return movieRepository.findAll();
    }

    /**
     * Get movies coming soon
     */
    public List<Movie> getMoviesSoon() {
        return movieRepository.findAll();
    }

    /**
     * Get movies early screening
     */
    public List<Movie> getMoviesEarly() {
        return movieRepository.findAll();
    }
}
