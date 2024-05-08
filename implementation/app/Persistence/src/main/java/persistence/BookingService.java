package persistence;

import datarecords.Booking;
import datarecords.Client;

import java.util.List;

public interface BookingService {

    List<Booking> getAll();

    Booking insert(Booking booking);

    void updateById(Booking booking);

    Booking getById(int id);
}
