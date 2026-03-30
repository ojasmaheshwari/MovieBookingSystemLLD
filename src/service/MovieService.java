package service;

import model.Movie;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MovieService {
    private final Map<String, Movie> movies = new HashMap<>();

    public void addMovie(Movie movie) {
        movies.put(movie.getId(), movie);
    }

    public Movie getMovie(String id) {
        return movies.get(id);
    }

    public List<Movie> getAllMovies() {
        return new ArrayList<>(movies.values());
    }
}
