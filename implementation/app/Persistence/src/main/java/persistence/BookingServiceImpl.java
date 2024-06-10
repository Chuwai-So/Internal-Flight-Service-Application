package persistence;

import datarecords.*;

import java.sql.*;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class BookingServiceImpl implements BookingService {

    private final Persistence persistence;

    BookingServiceImpl(Persistence persistence) {
        this.persistence = persistence;
    }

    @Override
    public List<Booking> getAll() {
        Connection connection = persistence.getDatabaseProvider().getConnection();
        List<Booking> bookings = new ArrayList<>();

        String bookingsQuery = "SELECT id, price, employee, discount, customer, created FROM ais.bookings ORDER BY id";
        try {
            Statement bookingsStatement = connection.createStatement();
            ResultSet bookingsResultSet = bookingsStatement.executeQuery(bookingsQuery);

            // System.out.println("got executed");

            while (bookingsResultSet.next()) {
                Integer bookingId = bookingsResultSet.getInt(1);
                Double price = bookingsResultSet.getDouble(2);
                Employee employee = persistence.getEmployeeService().getById(bookingsResultSet.getInt(3));
                DiscountIndividual discount = new DiscountIndividual(bookingsResultSet.getDouble(4));
                Client customer = persistence.getClientService().getById(bookingsResultSet.getInt(5));
                List<Ticket> tickets = persistence.getTicketService().getByBookingId(bookingId);

                List<Flight> flights = new ArrayList<>();
                List<Client> passengers = new ArrayList<>();

                for (Ticket ticket : tickets) {
                    flights.add(ticket.flight);
                    passengers.add(ticket.passenger);
                }
                ZonedDateTime created = ZonedDateTime.parse(bookingsResultSet.getString(6).replace(" ", "T"));

                bookings.add(new Booking(bookingId, price, employee, tickets, flights, discount, passengers, customer, created));
                for (Ticket ticket : tickets) {
                    ticket.addBooking(bookings.getLast());
                }
            }
        } catch (SQLException e) {
            throw PersistenceDatabaseQueryException.queryError(bookingsQuery, e.getMessage());
        }

        return bookings;

    }


    @Override
    public List<Booking> getAllInTimeframe(ZonedDateTime start, ZonedDateTime end) {

        Timestamp startTimestamp = Timestamp.from(start.toInstant());
        Timestamp endTimestamp = Timestamp.from(end.toInstant());


        Connection connection = persistence.getDatabaseProvider().getConnection();
        List<Booking> bookings = new ArrayList<>();


        String bookingsQuery = "SELECT id, price, employee, discount, customer, created FROM ais.bookings WHERE created >= ? AND created <= ? ORDER BY id";

        try (PreparedStatement bookingsStatement = connection.prepareStatement(bookingsQuery)) {
            bookingsStatement.setTimestamp(1, startTimestamp);
            bookingsStatement.setTimestamp(2, endTimestamp);

            ResultSet bookingsResultSet = bookingsStatement.executeQuery();

            while (bookingsResultSet.next()) {
                Integer bookingId = bookingsResultSet.getInt("id");
                Double price = bookingsResultSet.getDouble("price");
                Employee employee = persistence.getEmployeeService().getById(bookingsResultSet.getInt("employee"));
                DiscountIndividual discount = new DiscountIndividual(bookingsResultSet.getDouble("discount"));
                Client customer = persistence.getClientService().getById(bookingsResultSet.getInt("customer"));
                List<Ticket> tickets = persistence.getTicketService().getByBookingId(bookingId);

                List<Flight> flights = new ArrayList<>();
                List<Client> passengers = new ArrayList<>();

                for (Ticket ticket : tickets) {
                    flights.add(ticket.flight);
                    passengers.add(ticket.passenger);
                }

                ZonedDateTime created = bookingsResultSet.getTimestamp("created").toInstant().atZone(start.getZone());

                Booking booking = new Booking(bookingId, price, employee, tickets, flights, discount, passengers, customer, created);
                bookings.add(booking);

                for (Ticket ticket : tickets) {
                    ticket.addBooking(booking);
                }
            }
        } catch (SQLException e) {
            throw PersistenceDatabaseQueryException.queryError(bookingsQuery, e.getMessage());
        }

        return bookings;
    }


    @Override
    public Booking insert(Booking booking) {
        Connection connection = persistence.getDatabaseProvider().getConnection();
        String insertBookingQuery = "INSERT INTO ais.bookings (price, employee, discount, customer, created) VALUES (?, ?, ?, ? ,?)";
        try {

            System.out.println("Inserting booking with values: ");
            System.out.println("Price: " + booking.price);
            System.out.println("Employee ID: " + booking.employee.id);
            System.out.println("Discount: " + booking.discount.percentage);
            System.out.println("Customer ID: " + booking.customer.id);

            System.out.println("Last ID: " + getLast());

            PreparedStatement bookingStatement = connection.prepareStatement(insertBookingQuery);
            bookingStatement.setDouble(1, booking.price);
            bookingStatement.setInt(2, booking.employee.id);
            bookingStatement.setDouble(3, booking.discount.percentage);
            bookingStatement.setInt(4, booking.customer.id);

            ZonedDateTime now = ZonedDateTime.now();
            Timestamp timestamp = Timestamp.from(now.toInstant());
            bookingStatement.setTimestamp(5, timestamp);

            bookingStatement.executeUpdate();
        } catch (SQLException e) {
            throw PersistenceDatabaseQueryException.queryError(insertBookingQuery, e.getMessage());
        }

        booking.id = getLast();
        return getById(booking.id);
    }

    @Override
    public void updateById(Booking booking) {
        if (booking == null) {
            throw new IllegalArgumentException("Arguments missing");
        }

        if (booking.id == null) {
            throw new IllegalArgumentException("No ID provided");
        }

        Connection connection = persistence.getDatabaseProvider().getConnection();

        String bookingQuery = "UPDATE ais.bookings SET price = ?, employee = ?, discount = ?, customer = ? WHERE id = ?";
        try {
            PreparedStatement bookingStatement = connection.prepareStatement(bookingQuery);
            bookingStatement.setDouble(1, booking.price);
            bookingStatement.setInt(2, booking.employee.id);
            bookingStatement.setDouble(3, booking.discount.percentage);
            bookingStatement.setInt(4, booking.customer.id);
            bookingStatement.setInt(5, booking.id);


            if (bookingStatement.executeUpdate() != 1) {
                throw PersistenceDatabaseQueryException.resultError(bookingQuery);
            }
        } catch (SQLException e) {
            throw PersistenceDatabaseQueryException.queryError(bookingQuery, e.getMessage());
        }
    }

    @Override
    public Booking getById(int id) {
        Connection connection = persistence.getDatabaseProvider().getConnection();
        return new Booking(id, null, null, null, null, null, null, null);
    }

    @Override
    public void deleteById(int id) {

        Connection connection = persistence.getDatabaseProvider().getConnection();

        String bookingQuery = "DELETE FROM ais.bookings WHERE id = ?";
        try {
            PreparedStatement bookingStatement = connection.prepareStatement(bookingQuery);
            bookingStatement.setInt(1, id);

            if (bookingStatement.executeUpdate() != 1) {
                throw PersistenceDatabaseQueryException.resultError(bookingQuery);
            }
        } catch (SQLException e) {
            throw PersistenceDatabaseQueryException.queryError(bookingQuery, e.getMessage());
        }
    }

    @Override
    public List<Booking> getByCustomer(String firstName, String lastName) {
        Connection connection = persistence.getDatabaseProvider().getConnection();
        List<Booking> bookings = new ArrayList<>();

        String bookingsQuery = "SELECT b.id, price, employee, discount, customer, created, c.id, firstname, lastname, birthdate FROM ais.bookings b JOIN ais.clients c ON b.customer = c.id WHERE firstname ILIKE ? AND lastname ILIKE ? ORDER BY lastname;";
        try {
            PreparedStatement bookingsStatement = connection.prepareStatement(bookingsQuery);
            bookingsStatement.setString(1, firstName);
            bookingsStatement.setString(2, lastName);
            ResultSet bookingsResultSet = bookingsStatement.executeQuery();

            while (bookingsResultSet.next()) {
                Integer bookingId = bookingsResultSet.getInt(1);
                Double price = bookingsResultSet.getDouble(2);
                Employee employee = (Employee) bookingsResultSet.getObject(3);
                DiscountIndividual discount = (DiscountIndividual) bookingsResultSet.getObject(4);
                Client customer = new Client(bookingsResultSet.getInt(7), bookingsResultSet.getString(8), bookingsResultSet.getString(9), new java.sql.Date(bookingsResultSet.getDate(10).getTime()).toLocalDate());
                List<Ticket> tickets = persistence.getTicketService().getByBookingId(bookingId);

                List<Flight> flights = new ArrayList<>();
                List<Client> passengers = new ArrayList<>();

                for (Ticket ticket : tickets) {
                    flights.add(ticket.flight);
                    passengers.add(ticket.passenger);
                }
                ZonedDateTime created = ZonedDateTime.parse(bookingsResultSet.getString(6).replace(" ", "T"));

                bookings.add(new Booking(bookingId, price, employee, tickets, flights, discount, passengers, customer, created));
                for (Ticket ticket : tickets) {
                    ticket.addBooking(bookings.getLast());
                }
            }
        } catch (SQLException e) {
            throw PersistenceDatabaseQueryException.queryError(bookingsQuery, e.getMessage());
        }

        return bookings;

    }

    private Integer getLast() throws PersistenceDatabaseException {
        Connection connection = persistence.getDatabaseProvider().getConnection();

        int id;

        String getLastBookingQuery = "SELECT id FROM ais.bookings ORDER BY id DESC LIMIT 1";
        try {
            PreparedStatement bookingStatement = connection.prepareStatement(getLastBookingQuery);
            ResultSet bookingResult = bookingStatement.executeQuery();

            if (bookingResult.next()) {
                id = bookingResult.getInt(1);
            } else {
                throw PersistenceDatabaseQueryException.resultError(getLastBookingQuery);
            }
        } catch (SQLException e) {
            throw PersistenceDatabaseQueryException.queryError(getLastBookingQuery, e.getMessage());
        }

        return id;
    }
}
