package com.thuan.cinema.config;

import java.time.LocalDateTime;
import java.util.Arrays;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.thuan.cinema.model.Movie;
import com.thuan.cinema.repository.MovieRepository;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initDatabase(MovieRepository movieRepository) {
        return args -> {
            if (movieRepository.count() == 0) {
                Movie movie1 = new Movie();
                movie1.setTitle("Lật Mặt 7: Một Điều Ước");
                movie1.setGenre("Gia đình, Tâm lý");
                movie1.setDuration(138);
                movie1.setLanguage("Tiếng Việt");
                movie1.setDirector("Lý Hải");
                movie1.setRating(9.2);
                movie1.setPosterUrl("https://p-vn.vnecdn.net/2024/04/23/lat-mat-7-1-1713843469.jpg");
                movie1.setCreatedAt(LocalDateTime.now());
                movie1.setUpdatedAt(LocalDateTime.now());

                Movie movie2 = new Movie();
                movie2.setTitle("Dune: Part Two");
                movie2.setGenre("Hành động, Khoa học viễn tưởng");
                movie2.setDuration(166);
                movie2.setLanguage("Tiếng Anh");
                movie2.setDirector("Denis Villeneuve");
                movie2.setRating(9.5);
                movie2.setPosterUrl("https://m.media-amazon.com/images/M/MV5BN2QyZGU4ZDctOWMzMy00NTc5LThlOGQtODhmNDI1NmY5YzQyXkEyXkFqcGdeQXVyMTUzMTg2ODkz._V1_.jpg");
                movie2.setCreatedAt(LocalDateTime.now());
                movie2.setUpdatedAt(LocalDateTime.now());

                Movie movie3 = new Movie();
                movie3.setTitle("Kung Fu Panda 4");
                movie3.setGenre("Hoạt hình, Hài hước");
                movie3.setDuration(94);
                movie3.setLanguage("Tiếng Anh");
                movie3.setDirector("Mike Mitchell");
                movie3.setRating(8.8);
                movie3.setPosterUrl("https://m.media-amazon.com/images/M/MV5BZDY0YzI0OTctYjVhYy00MTVhLWE0NTgtYzhmYmJlZTI4YmQ2XkEyXkFqcGdeQXVyMTkxNjUyNQ@@._V1_.jpg");
                movie3.setCreatedAt(LocalDateTime.now());
                movie3.setUpdatedAt(LocalDateTime.now());

                movieRepository.saveAll(Arrays.asList(movie1, movie2, movie3));
                System.out.println(">> Database Seeded with sample movies!");
            }
        };
    }
}
