package businesslogic;

import datarecords.*;

import java.text.DecimalFormat;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static datarecords.ExtraType.*;

public class BookingManager {

    private final BusinessLogic businessLogic;

    private final ArrayList<Booking> bookingList = new ArrayList<>();
    private Booking selectedBooking;
    private List<Employee> allEmployee = new ArrayList<>();
    private final List<Ticket> tripPassengerList = new ArrayList<>();

    public BookingManager(BusinessLogic businessLogic) {
        this.businessLogic = businessLogic;
    }


    public Booking saveBooking(ArrayList<Flight> flights, Client customer, double discount) throws NoPassengersSelectedException {
        ZonedDateTime created = ZonedDateTime.now();
        DiscountIndividual discountIndividual;
        Employee employee = businessLogic.getAuthenticationManager().employee();
        List<Client> passengers = getTripPassengersClient();
        ArrayList<Ticket> tickets = null;

        if (checkDiscountFormat(discount)) {
            discountIndividual = new DiscountIndividual(discount);
        } else {
            throw new IllegalArgumentException("Invalid discount input!");
        }

        List<DiscountTimed> currentTimedDiscounts = businessLogic.getFinanceManager().getCurrentTimedDiscounts();
        List<DiscountGlobal> currentGlobalDiscounts = businessLogic.getFinanceManager().getCurrentGlobalDiscounts();

        double price = calculatePrice(flights, discount, currentTimedDiscounts, currentGlobalDiscounts);

        if (!passengers.isEmpty()) {
            Booking newBooking = new Booking(price, employee, tickets, flights, discountIndividual, passengers, customer, created);
            bookingList.add(newBooking);
            businessLogic.getPersistence().getBookingService().insert(newBooking);
            return newBooking;
        } else {
            throw new NoPassengersSelectedException("Select at least one passenger to save the booking!");
        }
    }

    public double calculatePrice(ArrayList<Flight> flights, double discount, List<DiscountTimed> timedDiscounts, List<DiscountGlobal> globalDiscounts) {
        double totalDistance = 0;
        double pricePerKm = businessLogic.getFinanceManager().getLatestPPK().getFirst();
        double amountOfPassengers = tripPassengerList.size();
        double totalExtraPrice = 0;

        for (Flight flight : flights) {
            if (flight.route != null) {
                totalDistance = totalDistance + flight.route.getDistance();
            }
        }

        for (Ticket ticket : tripPassengerList) {
            List<Extra> selectedExtras = ticket.getExtras();
            for (Extra extra : selectedExtras) {
                totalExtraPrice += extra.price;
            }
        }

        double totalPrice = (totalDistance * pricePerKm * amountOfPassengers) + totalExtraPrice;

        // individual discount
        if (discount != 0) {
            totalPrice = totalPrice * (1 - discount / 100);
        }

        if (timedDiscounts != null && globalDiscounts != null) {
            for (DiscountTimed timedDiscount : timedDiscounts) {
                totalPrice = totalPrice * (1 - timedDiscount.delta / 100);
            }
            for (DiscountGlobal globalDiscount : globalDiscounts) {
                totalPrice = totalPrice * (1 - globalDiscount.percentage / 100);
            }
        }

        totalPrice = Math.round(totalPrice * 100.00) / 100.00; // round
        return totalPrice;
    }

    public boolean checkDiscountFormat(double input) {
        String inputString = String.valueOf(input);
        String regex = "^\\d+(\\.\\d{1,2})?$";
        if (inputString.matches(regex)) {
            return true;
        } else {
            throw new IllegalArgumentException("Invalid discount input!");
        }
    }

    public List<Extra> getSelectedExtras(boolean vegan, boolean vegetarian, boolean normalFood, boolean legroom, boolean luggage) {
        List<Extra> extras = new ArrayList<>();
        if (vegan) extras.add(new Extra(20, FOOD_VEGAN));
        if (vegetarian) extras.add(new Extra(20, FOOD_VEGETARIAN));
        if (normalFood) extras.add(new Extra(20, FOOD_NORMAL));
        if (legroom) extras.add(new Extra(20, LEGROOM));
        if (luggage) extras.add(new Extra(20, LUGGAGE));
        return extras;
    }

    public void addPassengerToTrip(Ticket ticket) throws PassengerAlreadyAddedException {
        if (!tripPassengerList.stream().anyMatch(t -> t.getPassengerID() == ticket.getPassengerID())) {
            tripPassengerList.add(ticket);
        } else {
            throw new PassengerAlreadyAddedException("This passenger is already added to the trip!");
        }
    }

    public void removePassengerFromTrip(Ticket ticket) {
        tripPassengerList.remove(ticket);
    }

    public List<Ticket> getTripPassengers() {
        return new ArrayList<>(tripPassengerList);
    }

    public List<Client> getTripPassengersClient() {
        List<Client> clients = new ArrayList<>();
        tripPassengerList.forEach(client -> clients.add(client.passenger));
        return clients;
    }

    public String getTripPassengersAsString() {
        StringBuilder passengers = new StringBuilder();
        for (int i = 0; i < tripPassengerList.size(); i++) {
            Client passenger = tripPassengerList.get(i).passenger;
            passengers.append(passenger.firstname).append(" ").append(passenger.lastname);
            if (i < tripPassengerList.size() - 1) {
                passengers.append(", ");
            }
        }
        return passengers.toString();
    }

    public void clearPassengers() {
        tripPassengerList.clear();
    }

    public boolean delete(int id) {
        try {
            businessLogic.getPersistence().getBookingService().deleteById(id);
            return true;
        } catch (IllegalArgumentException e) {
            return false;
            //System.out.println(e.getMessage());
        }
    }

    public List<Booking> getAll() {
        try {
            return businessLogic.getPersistence().getBookingService().getAll();
        } catch (IllegalArgumentException e) {
            return null;
        }
    }

    public Booking getSelectedBooking() {
        return selectedBooking;
    }

    public void setSelectedBooking(Booking booking) {
        this.selectedBooking = booking;

    }

    public boolean editBooking(int bookingId, int employeeId, double discount, double price) {
        return businessLogic.getPersistence().getBookingService().updateById(bookingId, employeeId, discount, price);
    }

    public boolean validateDiscount(String discount) {
        discount = discount.replaceAll(" ", "");
        String discountTemp = discount.replace(".", "");
        if (discount.length() > 5) {
            throw new IllegalArgumentException("Please follow this format: \"00.00\"");
        } else if (!discountTemp.matches("^[0-9]+$")) {
            throw new IllegalArgumentException("Please enter only numbers and one point (\"00.00\")");
        } else if (discount.matches("^([0-1]?)[0-9](\\.[0-9]+)?|2[0-4](\\.[0-9][0-9]?)?|25(\\.00?)?$")) {
            return true;
        } else if (discount.matches("^[0-9]?2[6-9](\\.[0-9]+)?|[0-9]?[3-9][0-9](\\.[0-9]+)?|[3-9][0-9]\\.[0-9][0-9]|25\\.[0-9]?[1-9]+0?|[1-9][0-9]{2,3}(\\.[0-9]+)?|[1-9][0-9][0-9][0-9]|002[6-9]|[0-9][0-9][3-9][0-9]$")) {
            throw new IllegalArgumentException("The discount should not exceed 25.00%");
        }
        throw new IllegalArgumentException("Check your discount again");
    }

    public void clear() {
        allEmployee = null;
    }

    public String getEmployeeName(int employeeId) throws EmployeeNotFoundException {
        if (allEmployee == null) {
            allEmployee = businessLogic.getPersistence().getEmployeeService().getAll();
        }

        Optional<Employee> newEmployee = allEmployee.stream().filter(employee -> employee.id == employeeId).findFirst();
        if (newEmployee.isEmpty()) {
            throw new EmployeeNotFoundException("Employee not found");
        } else {
            return newEmployee.get().firstname + " " + newEmployee.get().lastname;
        }
    }

    public boolean validateEmployeeId(String employeeId) {
        if (employeeId.matches("^[0-9]+$")) {
            return true;
        } else {
            throw new IllegalArgumentException("Please enter only digits");
        }
    }

    public List<Extra> getSelectedExtras(boolean vegan, boolean vegetarian, boolean normalFood, boolean legroom, boolean luggage) {
        List<Extra> extras = new ArrayList<>();
        if (vegan) extras.add(new Extra(20, FOOD_VEGAN));
        if (vegetarian) extras.add(new Extra(20, FOOD_VEGETARIAN));
        if (normalFood) extras.add(new Extra(20, FOOD_NORMAL));
        if (legroom) extras.add(new Extra(20, LEGROOM));
        if (luggage) extras.add(new Extra(20, LUGGAGE));
        return extras;
    }

    public void addPassengerToTrip(Ticket ticket) throws PassengerAlreadyAddedException {
        if (!tripPassengerList.stream().anyMatch(t -> t.getPassengerID() == ticket.getPassengerID())) {
            tripPassengerList.add(ticket);
        } else {
            throw new PassengerAlreadyAddedException("This passenger is already added to the trip!");
        }
    }

    public void removePassengerFromTrip(Ticket ticket) {
        tripPassengerList.remove(ticket);
    }

    public List<Ticket> getTripPassengers() {
        return new ArrayList<>(tripPassengerList);
    }

    public List<Client> getTripPassengersClient() {
        List<Client> clients = new ArrayList<>();
        tripPassengerList.forEach(client -> clients.add(client.passenger));
        return clients;
    }

    public String getTripPassengersAsString() {
        StringBuilder passengers = new StringBuilder();
        for (int i = 0; i < tripPassengerList.size(); i++) {
            Client passenger = tripPassengerList.get(i).passenger;
            passengers.append(passenger.firstname).append(" ").append(passenger.lastname);
            if (i < tripPassengerList.size() - 1) {
                passengers.append(", ");
            }
        }
        return passengers.toString();
    }

    public void clearPassengers() {
        tripPassengerList.clear();
    }
}

