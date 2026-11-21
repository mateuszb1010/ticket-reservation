package cinema.model;

import java.math.BigDecimal;

public class DiscountedTicket extends Ticket {

    public DiscountedTicket(Screening screening, Seat seat, Client client) {
        super(screening, seat, client);
    }

    @Override
    public BigDecimal calculatePrice() {
        return getScreening().getPrice().multiply(new BigDecimal("0.75"));
    }
}
