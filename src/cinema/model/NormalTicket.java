package cinema.model;

import java.math.BigDecimal;

public class NormalTicket extends Ticket{

    public NormalTicket(Screening screening, Seat seat, Client client) {
        super(screening, seat, client);
    }

    @Override
    public BigDecimal calculatePrice() {
        return getScreening().getPrice();
    }
}
