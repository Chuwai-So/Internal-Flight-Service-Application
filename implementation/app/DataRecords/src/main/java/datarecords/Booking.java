package datarecords;

import java.util.List;

public class Booking extends Trip {
    public Integer id;
    public final double price;
    public final Employee employee;
    public final DiscountIndividual discount;
    public final List<Ticket> tickets;
    public final List<Client> passengers;
    public final Client customer;

    public Booking(double price, Employee employee, List<Flight> flights, DiscountIndividual discount, List<Ticket> tickets, List<Client> passengers, Client customer) {
        super(flights);
        this.price = price;
        this.employee = employee;
        this.discount = discount;
        this.tickets = tickets;
        this.passengers = passengers;
        this.customer = customer;
    }

    public Booking(Integer id, double price, Employee employee, List<Flight> flights, DiscountIndividual discount, List<Ticket> tickets, List<Client> passengers, Client customer) {
        super(flights);
        this.id = id;
        this.price = price;
        this.employee = employee;
        this.discount = discount;
        this.tickets = tickets;
        this.passengers = passengers;
        this.customer = customer;
    }
}
