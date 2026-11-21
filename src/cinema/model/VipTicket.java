package cinema.model;

import java.math.BigDecimal;

public class VipTicket extends Ticket {

    public VipTicket(Screening screening, Seat seat, Client client) {
        super(screening, seat, client);
    }

    @Override
    public BigDecimal calculatePrice() {
        return getScreening().getPrice().add(new BigDecimal("15.0"));
    }
}
