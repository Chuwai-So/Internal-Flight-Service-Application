package businesslogic;

import datarecords.*;

import java.lang.reflect.Array;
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

    public Booking saveBooking(ArrayList<Ticket> tickets, ArrayList<Flight> flights, Client customer) throws NoPassengersSelectedException {
        double price = calculatePrice(flights);
        double discount = 0;
        DiscountIndividual discountIndividual = new DiscountIndividual(discount);
        ZonedDateTime created = ZonedDateTime.now();
        Employee employee = businessLogic.getAuthenticationManager().employee();
        ArrayList<Client> passengers = new ArrayList<>();
        passengers.add(businessLogic.getClientManager().getById(1));
        passengers.add(businessLogic.getClientManager().getById(2));

        if (!passengers.isEmpty()) {
            Booking newBooking = new Booking(price, employee, tickets, flights, discountIndividual, passengers, customer, created);
            businessLogic.getPersistence().getBookingService().insert(newBooking);
            return newBooking;
        } else {
            throw new NoPassengersSelectedException("Select at least one passenger to save the booking!");
        }
    }

    public double calculatePrice(ArrayList<Flight> flights) {
        double totalDistance = 0;
        double pricePerKm = businessLogic.getFinanceManager().getLatestPPK().getFirst();
        for (Flight flight : flights) {
            if (flight.route != null) {
                totalDistance = totalDistance + flight.route.getDistance();
            }
        }
        System.out.println("Distance: " + totalDistance);
        System.out.println("Price per km " + pricePerKm);
        return totalDistance * pricePerKm;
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

