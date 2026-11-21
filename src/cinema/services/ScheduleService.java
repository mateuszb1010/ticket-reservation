package cinema.services;

import cinema.model.Movie;
import cinema.model.Screening;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ScheduleService {
    private Map<Movie, List<Screening>> schedule = new HashMap<>();

    public void addScreening(Screening screening) {
        schedule.computeIfAbsent(screening.getMovie(), k -> new ArrayList<Screening>()).add(screening);
    }

    public void removeScreening(Screening screening) {
        List<Screening> screenings = schedule.get(screening.getMovie());
        if (screenings != null) {
            schedule.get(screening.getMovie()).remove(screening);
        }
    }

    public void updateScreening(Screening oldScreening, Screening newScreening) {
        removeScreening(oldScreening);
        addScreening(newScreening);
    }

    public List<Screening> getMovieScreening(Movie movie) {
        return schedule.getOrDefault(movie, List.of());
    }

    public List<Screening> getScreenings() {
        List<Screening> allScreenings = new ArrayList<>();
        for (Map.Entry<Movie, List<Screening>> entry : schedule.entrySet()) {
            allScreenings.addAll(entry.getValue());
        }
        return allScreenings;
    }
}
