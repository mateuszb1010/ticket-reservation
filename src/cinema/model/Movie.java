package cinema.model;

import java.util.Objects;

public class Movie {
    private String title;
    private int durationInMins;

    public Movie(String title, int durationInMins) {
        if (title == null || title.isBlank() || durationInMins <= 15) {
            throw new IllegalArgumentException("Title must not be empty / duration must be greater than 0");
        }
        this.title = title;
        this.durationInMins = durationInMins;
    }

    public String getTitle() {
        return this.title;
    }

    public int getDurationInMins() {
        return this.durationInMins;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Movie movie = (Movie) o;
        return durationInMins == movie.durationInMins && Objects.equals(title, movie.title);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, durationInMins);
    }
}
