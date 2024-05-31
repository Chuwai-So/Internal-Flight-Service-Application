package persistence;

import datarecords.Booking;

import java.util.List;

public interface BookingService {

    List<Booking> getAll();

    Booking insert(Booking booking);

    boolean updateById(Integer bookingId, Integer employeeId, Double discount, Double price);

    Booking getById(int id);

    void deleteById(int id);

    List<Booking> getByCustomer(String firstName, String lastName);

}
