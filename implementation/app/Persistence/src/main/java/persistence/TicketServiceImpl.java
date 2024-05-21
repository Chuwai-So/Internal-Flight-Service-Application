package persistence;

import datarecords.Client;
import datarecords.Extra;
import datarecords.Flight;
import datarecords.Ticket;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TicketServiceImpl implements TicketService {

    private final Persistence persistence;

    TicketServiceImpl(Persistence persistence) {
        this.persistence = persistence;
    }

    @Override
    public List<Ticket> getAll() {
        return null;
    }

    @Override
    public Ticket insert(Ticket ticket) {
        Connection connection = persistence.getDatabaseProvider().getConnection();
        String ticketQuery = "INSERT INTO ais.tickets (seat, upgraded, passenger, booking, flight) VALUES (?, ?, ?, ?, ?)";

        try {
            PreparedStatement bookingStatement = connection.prepareStatement(ticketQuery);
            bookingStatement.setString(1, ticket.seat);
            bookingStatement.setBoolean(2, ticket.upgraded);
            bookingStatement.setDouble(3, ticket.passenger.id);
            bookingStatement.setInt(4, ticket.booking.id);
            bookingStatement.setInt(5, ticket.flight.id);
            bookingStatement.executeUpdate();
        } catch (SQLException e) {
            throw PersistenceDatabaseQueryException.queryError(ticketQuery);
        }

        ticket.id = getLast();

        return getById(ticket.id);
    }

    private Integer getLast() {
        return null;
    }

    @Override
    public void updateById(Ticket ticket) {

    }

    @Override
    public Ticket getById(int id) {
        System.out.println("I am heree");
        return null;
    }

    @Override
    public List<Ticket> getByBookingId(int id) { //if method is used, remember the Booking within the Datarecord.Ticket is not initialized
        Connection connection = persistence.getDatabaseProvider().getConnection();
        String ticketsQuery = "SELECT id, seat, upgraded, passenger, booking, flight FROM ais.tickets WHERE booking = ? ORDER BY id";
        try {
            PreparedStatement ticketsStatement = connection.prepareStatement(ticketsQuery);
            ticketsStatement.setInt(1, id);
            ResultSet ticketsResultSet = ticketsStatement.executeQuery();
            List<Ticket> tickets = new ArrayList<>();

            while (ticketsResultSet.next()) {
                int ticketId = ticketsResultSet.getInt(1);
                String seat = ticketsResultSet.getString(2);
                boolean upgraded = ticketsResultSet.getBoolean(3);
                Client passenger = persistence.getClientService().getById(ticketsResultSet.getInt(4));
                Flight flight = persistence.getFlightService().getById(ticketsResultSet.getInt(6));
                List<Extra> extras = persistence.getExtraService().getExtraByTicketId(ticketId);

                tickets.add(new Ticket(ticketId, passenger, flight, seat, upgraded, extras));
            }
            return tickets;
        } catch (SQLException e) {
            throw PersistenceDatabaseQueryException.queryError(ticketsQuery);
        }
    }
}
