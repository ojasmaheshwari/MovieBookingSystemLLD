package service;

import model.Movie;
import model.Show;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ShowService {
    private final Map<String, Show> shows = new HashMap<>();

    public void addShow(Show show) {
        shows.put(show.getId(), show);
    }

    public Show getShow(String id) {
        return shows.get(id);
    }

    public List<Show> getShowsForMovie(Movie movie) {
        return shows.values().stream()
                .filter(s -> s.getMovie().getId().equals(movie.getId()))
                .collect(Collectors.toList());
    }

    public List<Show> getAllShows() {
        return new ArrayList<>(shows.values());
    }
}
