package cinema.model;

import java.math.BigDecimal;

public abstract class Ticket {
    private Screening screening;
    private Seat seat;
    private Client client;

    public Ticket(Screening screening, Seat seat, Client client) {
        if(screening == null || seat == null || client == null) {
            throw new IllegalArgumentException("Invalid data");
        }
        this.screening = screening;
        this.seat = seat;
        this.client = client;
    }
    public abstract BigDecimal calculatePrice();

    public Screening getScreening() {
        return this.screening;
    }

    public Seat getSeat() {
        return this.seat;
    }

    public Client getClient() {
        return this.client;
    }
}
