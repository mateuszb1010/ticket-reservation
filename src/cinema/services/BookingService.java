package cinema.services;

import cinema.model.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class BookingService {
    private List<Ticket> ticketsSold = Collections.synchronizedList(new ArrayList<>());

    public Ticket bookTicket(Client client, Screening screening, Seat seat, TicketType ticketType) {
        if (client == null || screening == null || seat == null || ticketType == null) {
            throw new IllegalArgumentException("Invalid data");
        }
        Ticket ticket = switch (ticketType) {
            case REGULAR -> new NormalTicket(screening, seat, client);
            case DISCOUNTED -> new DiscountedTicket(screening, seat, client);
            case VIP -> new VipTicket(screening, seat, client);

        };
        screening.reserveSeat(seat);
        ticketsSold.add(ticket);
        return ticket;
    }

    public List<Ticket> getTicketsSold() {
        return List.copyOf(this.ticketsSold);
    }
}
