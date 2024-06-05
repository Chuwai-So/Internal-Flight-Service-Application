package businesslogic;

import datarecords.*;

import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.List;

public class BookingManager {

    private final BusinessLogic businessLogic;

    private final ArrayList<Booking> bookingList = new ArrayList<>();
    private Booking selectedBooking;


    public BookingManager(BusinessLogic businessLogic) {
        this.businessLogic = businessLogic;
    }

    public Booking saveBooking(ArrayList<Ticket> tickets, ArrayList<Flight> flights, Client customer) {
        double price = 300;
        double discount = 0;
        DiscountIndividual discountIndividual = new DiscountIndividual(discount);
        ZonedDateTime created = ZonedDateTime.now();
        Employee employee = businessLogic.getAuthenticationManager().employee();
        ArrayList<Client> passengers = null;

        Booking newBooking = new Booking(price, employee, tickets, flights, discountIndividual, passengers, customer, created);
        businessLogic.getPersistence().getBookingService().insert(newBooking);
        return newBooking;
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

    public Booking getSelectedBooking() {
        if (selectedBooking == null) {
            throw new Error(); //TODO
        }
        return selectedBooking;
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

    public boolean editBooking(int bookingId, int employeeId, double discount, double price) {
        return businessLogic.getPersistence().getBookingService().updateById(bookingId, employeeId, discount, price);
    }

    public boolean validateDiscount(String discount) {

        return discount.matches("^(([0-1])([0-9]).([0-9])%)|((2)([0-5]).(0)%)$");
    }
}
