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

    public Booking(Integer id, double price, DiscountIndividual discount, ZonedDateTime created) {
        this.id = id;
        this.price = price;
        this.discount = discount;
        this.created = created;

        // not needed
        this.employee = null;
        this.tickets = null;
        this.flights = null;
        this.customer = null;
        this.passengers = null;
    }


    public ZonedDateTime getCreated() {
        return created;
    }

    public Integer getId() {
        return id;
    }

    public List<Ticket> getTickets() {
        return tickets;
    }

    public Double getPrice() {
        return price;
    }

    public Integer getEmployeeId() {
        return employee.id;
    }

    public String getEmployeeFirstname() {
        return employee.firstname;
    }

    public String getEmployeeLastname() {
        return employee.lastname;
    }

    public String getCustomerFirstname() {
        return customer.firstname;
    }

    public String getCustomerLastname() {
        return customer.lastname;
    }

    public String getFullCustomerName() {
        return (customer.firstname + " " + customer.lastname);
    }

}
