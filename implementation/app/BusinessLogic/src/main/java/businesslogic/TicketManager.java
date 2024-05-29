package businesslogic;

import datarecords.*;

import java.util.List;

public class TicketManager {

    private final BusinessLogic businessLogic;

    public TicketManager(BusinessLogic businessLogic) {
        this.businessLogic = businessLogic;
    }

    public Ticket insert(Client passenger, Flight flight, String seat, boolean upgraded, List<Extra> extras, Booking booking) {
        Ticket ticket = new Ticket(passenger, flight, seat, upgraded, extras, booking);
        return businessLogic.getPersistence().getTicketService().insert(ticket);
    }
}
