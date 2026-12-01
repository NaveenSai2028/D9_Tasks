package com.example.demo.Controller;

import java.util.ArrayList;
import java.util.List;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/movies")
public class MovieController {

    private List<Movie> movies = new ArrayList<>();

    public MovieController() {
        movies.add(new Movie(101, "Inception", "Christopher Nolan", "Sci-Fi", 8.8));
        movies.add(new Movie(102, "Vikram", "Lokesh Kanagaraj", "Action", 8.4));
        movies.add(new Movie(103, "Interstellar", "Christopher Nolan", "Sci-Fi", 8.7));
    }

    @GetMapping
    public List<Movie> getAllMovies() {
        return movies;
    }

    @GetMapping("/{id}")
    public Movie getMovieById(@PathVariable int id) {
        for (Movie m : movies) {
            if (m.getId() == id) {
                return m;
            }
        }
        return null;
    }

    @GetMapping("/search")
    public List<Movie> getMoviesByGenre(@RequestParam String genre) {
        List<Movie> result = new ArrayList<>();
        for (Movie m : movies) {
            if (m.getGenre().equalsIgnoreCase(genre)) {
                result.add(m);
            }
        }
        return result;
    }

    @PostMapping
    public String addMovie(@RequestBody Movie movie) {
        movies.add(movie);
        return "Movie added successfully: " + movie.getName();
    }

    @PutMapping("/{id}")
    public String updateMovie(@PathVariable int id, @RequestBody Movie updatedMovie) {
        for (Movie m : movies) {
            if (m.getId() == id) {
                m.setName(updatedMovie.getName());
                m.setDirector(updatedMovie.getDirector());
                m.setGenre(updatedMovie.getGenre());
                m.setRating(updatedMovie.getRating());
                return "Movie with ID " + id + " updated successfully";
            }
        }
        return "Movie with ID " + id + " not found";
    }

    @DeleteMapping("/{id}")
    public String deleteMovie(@PathVariable int id) {
        for (int i = 0; i < movies.size(); i++) {
            if (movies.get(i).getId() == id) {
                movies.remove(i);
                return "Movie with ID " + id + " deleted successfully";
            }
        }
        return "Movie with ID " + id + " not found";
    }
}