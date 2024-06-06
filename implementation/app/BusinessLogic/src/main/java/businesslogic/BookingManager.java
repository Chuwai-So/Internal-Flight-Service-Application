package businesslogic;

import datarecords.*;

import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class BookingManager {

    private final BusinessLogic businessLogic;

    private final ArrayList<Booking> bookingList = new ArrayList<>();
    private Booking selectedBooking;
    private List<Employee> allEmployee = new ArrayList<>();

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
        throw new IllegalArgumentException("Check your discount again.");
    }

    public void storeAllEmployees() {
        allEmployee = null;
        allEmployee = businessLogic.getPersistence().getEmployeeService().getAll();
        //    if (allEmployee == null){
        //        throw new Exception();
        //    }
    }

    public String getEmployeeName(int employeeId) throws EmployeeNotFoundException {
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
            throw new IllegalArgumentException("Please enter only digits.");
        }
    }
}
