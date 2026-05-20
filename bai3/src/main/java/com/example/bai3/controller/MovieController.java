package com.example.bai3.controller;

import com.example.bai3.model.entity.Movie;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/movies")
public class MovieController {

    private List<Movie> movies = new ArrayList<>();

    public MovieController() {
        movies.add(new Movie("M001", "Interstellar", "Sci-Fi"));
        movies.add(new Movie("M002", "Inception", "Sci-Fi"));
        movies.add(new Movie("M003", "Titanic", "Romance"));
    }

    @GetMapping("/{movieId}")
    public Movie getMovieById(@PathVariable String movieId) {

        for (Movie movie : movies) {
            if (movie.getMovieId().equals(movieId)) {
                return movie;
            }
        }

        return null;
    }

    @GetMapping
    public List<Movie> getMoviesByGenre(@RequestParam String genre) {

        List<Movie> result = new ArrayList<>();

        for (Movie movie : movies) {
            if (movie.getGenre().equalsIgnoreCase(genre)) {
                result.add(movie);
            }
        }

        return result;
    }
}