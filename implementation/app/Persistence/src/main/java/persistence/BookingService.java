package persistence;

import datarecords.Booking;

import java.time.ZonedDateTime;
import java.util.List;

public interface BookingService {

    List<Booking> getAll();
    
    Booking insert(Booking booking);

    void updateById(Booking booking);

    Booking getById(int id);

    void deleteById(int id);

    List<Booking> getByCustomer(String firstName, String lastName);

}
