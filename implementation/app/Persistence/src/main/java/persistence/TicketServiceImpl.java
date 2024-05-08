package persistence;

import datarecords.Ticket;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;

public class TicketServiceImpl implements TicketService{

    private final Persistence persistence;

    public TicketServiceImpl(Persistence persistence) {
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
        return null;
    }
}
