package datarecords;

import java.time.ZonedDateTime;
import java.util.List;

public class Booking {
    public Integer id;
    public final double price;
    public final Employee employee;
    public final DiscountIndividual discount;
    public final List<Ticket> tickets;
    public final List<Flight> flights;
    public final List<Client> passengers;
    public final Client customer;
    public final ZonedDateTime created;

    public Booking(double price, Employee employee, List<Ticket> tickets, List<Flight> flights, DiscountIndividual discount, List<Client> passengers, Client customer, ZonedDateTime created) {
        this.price = price;
        this.employee = employee;
        this.discount = discount;
        this.tickets = tickets;
        this.flights = flights;
        this.passengers = passengers;
        this.customer = customer;
        this.created = created;
    }

    public Booking(Integer id, double price, Employee employee, List<Ticket> tickets, List<Flight> flights, DiscountIndividual discount, List<Client> passengers, Client customer, ZonedDateTime created) {
        this.id = id;
        this.price = price;
        this.employee = employee;
        this.discount = discount;
        this.tickets = tickets;
        this.flights = flights;
        this.passengers = passengers;
        this.customer = customer;
        this.created = created;
    }

    public Integer getId() {
        return id;
    }

    public Double getPrice() {
        return price;
    }

    public String getCustomerFirstname() {
        return customer.firstname;
    }

    public String getCustomerLastname() {
        return customer.lastname;
    }

    public String getEmployeeFirstname() {
        return employee.firstname;
    }

    public String getEmployeeLastname() {
        return employee.lastname;
    }

    public Integer getEmployeeId() {
        return employee.id;
    }

    public String getFullCustomerName() {
        return (customer.firstname + " " + customer.lastname);
    }
}
