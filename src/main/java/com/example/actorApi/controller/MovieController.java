package com.example.actorApi.controller;

import com.example.actorApi.entity.Movie;
import com.example.actorApi.service.MovieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/movies")
public class MovieController {
    private final MovieService movieService;

    @Autowired
    public MovieController(MovieService movieService) {
        this.movieService = movieService;
    }

    @GetMapping
    public List<Movie> getAll() {
        List<Movie> movieList = movieService.findAll();
        return movieList.stream().map(
                movie -> {
                    movie.setActors(movie.getActors());
                    return movie;
                }).toList();
    }

    @GetMapping("/{id}")
    public Movie findById(@PathVariable Long id) {
        Movie movie = movieService.findById(id);
        movie.setActors(movie.getActors());
        return movie;
    }

    @PostMapping
    public Movie save(@Validated @RequestBody Movie movie) {
        movie.setId(null);
        movie.setActors(null);
        return movieService.save(movie);
    }

    @PutMapping("/{id}")
    public Movie update(@RequestBody Movie movie, @PathVariable Long id) {
        Movie movieFind = movieService.findById(id);
        movie.setActors(movieFind.getActors());
        movie.setId(id);
        movieService.save(movie);
        return movie;
    }
}

