package businesslogic;

import datarecords.Booking;

import java.util.ArrayList;
import java.util.List;

public class BookingManager {

    private final BusinessLogic businessLogic;

    private final ArrayList<Booking> bookingList = new ArrayList<>();
    private Booking selectedBooking;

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

    public void delete(int id) {
        try {
            businessLogic.getPersistence().getBookingService().deleteById(id);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    public List<Booking> getAll() {
        try {
            return businessLogic.getPersistence().getBookingService().getAll();
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            return null;
        }
    }

    public Booking searchById(int id) {
        try {
            return businessLogic.getPersistence().getBookingService().getById(id);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            return null;
        }
    }

    public List<Booking> searchByCustomer(String firstname, String lastname) {
        try {
            return businessLogic.getPersistence().getBookingService().getByCustomer(firstname, lastname);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            return null;
        }
    }

    public void setSelectedBooking(Booking booking) {
        this.selectedBooking = booking;
    }
}
