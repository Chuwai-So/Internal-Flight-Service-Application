package persistence;

import datarecords.Booking;
import datarecords.Ticket;

import java.util.List;

public interface TicketService {

    List<Ticket> getAll();

    Ticket insert(Ticket ticket);

    void updateById(Ticket ticket);

    Ticket getById(int id);
}
