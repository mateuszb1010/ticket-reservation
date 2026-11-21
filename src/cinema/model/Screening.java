package cinema.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

public class Screening {
    private Movie movie;
    private BigDecimal price;
    private Room room;
    private LocalDateTime startingDateTime;
    private Map<Seat, Boolean> seats = new HashMap<>();

    public Screening(Movie movie, BigDecimal price, Room room, LocalDateTime startingDateTime) {
        if (movie == null || price.compareTo(BigDecimal.ZERO) <= 0 || price.compareTo(BigDecimal.valueOf(100)) > 0 || room == null || startingDateTime == null
                || startingDateTime.isBefore(LocalDateTime.now())) {
            throw new IllegalArgumentException("Invalid data");
        }
        this.movie = movie;
        this.price = price;
        this.room = room;
        this.startingDateTime = startingDateTime;

        for (Seat seat : room.getSeats()) {
            this.seats.put(seat, false);
        }
    }

    public boolean isSeatTaken(Seat seat) {
        if (!this.seats.containsKey(seat)) {
            throw new IllegalArgumentException("Seat does not exist.");
        }
        return this.seats.get(seat);
    }

    public synchronized void reserveSeat(Seat seat) {
        //todo dodac walidację miejsca - czy w ogóle sala ma tyle rzędów/siedzeń w rzędzie
        if (isSeatTaken(seat)) {
            throw new IllegalStateException("Seat already taken");
        }
        this.seats.put(seat, true);
    }

    public BigDecimal getPrice() {
        return price;
    }

    public Movie getMovie() {
        return this.movie;
    }
}
