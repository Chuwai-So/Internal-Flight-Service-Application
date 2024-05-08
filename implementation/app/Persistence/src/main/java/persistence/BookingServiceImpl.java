package persistence;

import datarecords.*;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class BookingServiceImpl implements BookingService {

    private final Persistence persistence;

    BookingServiceImpl(Persistence persistence) {
        this.persistence = persistence;
    }

    @Override
    public List<Booking> getAll() {
        Connection connection = persistence.getDatabaseProvider().getConnection();
        return null;
    }

    @Override
    public Booking insert(Booking booking) {
        Connection connection = persistence.getDatabaseProvider().getConnection();
        String insertBookingQuery = "INSERT INTO ais.bookings (price, employee, discount, customer) VALUES (?, ?, ?, ?)";

        try {
            PreparedStatement bookingStatement = connection.prepareStatement(insertBookingQuery);
            bookingStatement.setDouble(1, booking.price);
            bookingStatement.setInt(2, booking.employee.id);
            bookingStatement.setDouble(3, booking.discount.percentage);
            bookingStatement.setInt(4, booking.customer.id);
            bookingStatement.executeUpdate();
        } catch (SQLException e) {
            throw PersistenceDatabaseQueryException.queryError(insertBookingQuery);
        }

        booking.id = getLast();

        return getById(booking.id);
    }

    @Override
    public void updateById(Booking booking) {

    }

    @Override
    public Booking getById(int id) {
        Connection connection = persistence.getDatabaseProvider().getConnection();
        return new Booking(id, null, null, null, null, null, null);
    }

    private Integer getLast() throws PersistenceDatabaseException {
        Connection connection = persistence.getDatabaseProvider().getConnection();

        int id;

        String getLastBookingQuery = "SELECT id FROM ais.booking ORDER BY id DESC LIMIT 1";
        try {
            PreparedStatement bookingStatement = connection.prepareStatement(getLastBookingQuery);
            ResultSet bookingResult = bookingStatement.executeQuery();

            if (bookingResult.next()) {
                id = bookingResult.getInt(1);
            } else {
                throw PersistenceDatabaseQueryException.resultError(getLastBookingQuery);
            }
        } catch (SQLException e) {
            throw PersistenceDatabaseQueryException.queryError(getLastBookingQuery);
        }

        return id;
    }
}
