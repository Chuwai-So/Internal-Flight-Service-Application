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
        return null;
    }

    @Override
    public void updateById(Ticket ticket) {

    }

    @Override
    public Ticket getById(int id) {
        return null;
    }

    @Override
    public List<Ticket> getByBookingId(int id) {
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
                //int booking = ticketsResultSet.getInt(5);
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
