package persistence;

import datarecords.Booking;

import java.time.ZonedDateTime;
import java.util.List;

public interface BookingService {

    List<Booking> getAll();

    List<Booking> getAllInTimeframe(ZonedDateTime start, ZonedDateTime end);

    Booking insert(Booking booking);

    boolean updateById(Integer bookingId, Integer employeeId, Double discount, Double price);

    Booking getById(int id);

    boolean deleteById(int id);

    List<Booking> getByCustomer(String firstName, String lastName);

}
