package cinema.model;

import java.util.ArrayList;
import java.util.List;

public class Room {
    private final int number;
    private final List<Seat> seats = new ArrayList<>();

    public Room(int number, int rows, int seatsPerRow) {

        if (number < 0 || rows <= 0 || seatsPerRow <= 0) {
            throw new IllegalArgumentException("Invalid data");
        }
        this.number = number;
        for (int i = 1; i <= rows; i++) {
            for (int j = 1; j <= seatsPerRow; j++) {
                this.seats.add(new Seat(i, j));
            }
        }
    }

    public List<Seat> getSeats() {
        return List.copyOf(this.seats);
    }
}
