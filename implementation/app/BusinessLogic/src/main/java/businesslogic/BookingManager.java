package businesslogic;

import datarecords.Booking;
import datarecords.Employee;

import java.util.ArrayList;

public class BookingManager {

    private final BusinessLogic businessLogic;

    private final ArrayList<Booking> bookingList = new ArrayList<>();

    public BookingManager(BusinessLogic businessLogic) {
        this.businessLogic = businessLogic;
    }

    public Booking insert(Booking booking) {
        try {
            Booking newBooking = businessLogic.getPersistence().getBookingService().insert(booking);
            bookingList.add(newBooking);
            return newBooking;
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        return null;
    }
}
