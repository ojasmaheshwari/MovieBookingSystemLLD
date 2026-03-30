package service;

import model.Theater;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TheaterService {
    private final Map<String, Theater> theaters = new HashMap<>();

    public void addTheater(Theater theater) {
        theaters.put(theater.getId(), theater);
    }

    public Theater getTheater(String id) {
        return theaters.get(id);
    }

    public List<Theater> getAllTheaters() {
        return new ArrayList<>(theaters.values());
    }
}
