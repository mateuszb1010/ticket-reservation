package cinema.services;

import cinema.model.Movie;
import cinema.model.Ticket;

import java.math.BigDecimal;
import java.util.Map;
import java.util.stream.Collectors;

public class ReportService {

    public BigDecimal calculateTotalSale(BookingService bookingService) {
        BigDecimal total = BigDecimal.ZERO;
        for (Ticket ticket : bookingService.getTicketsSold()) {
            total = total.add(ticket.calculatePrice());
        }
        return total;
    }

    public Map<Movie, Long> ticketsSoldByMovies(BookingService bookingService) {
        return bookingService.getTicketsSold().stream()
                .collect(Collectors.groupingBy(t -> t.getScreening().getMovie(), Collectors.counting()));
    }
}
