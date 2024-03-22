package datarecords;

import java.util.List;

public class Booking extends Trip {
    public final int number;
    public final double price;
    public final Employee employee;
    public final DiscountIndividual discount;
    public final List<Ticket> tickets;
    public final List<Client> passengers;
    public final Client customer;

    public Booking(int number, double price, Employee employee, List<Flight> flights, DiscountIndividual discount, List<Ticket> tickets, List<Client> passengers, Client customer) {
        super(flights);
        this.number = number;
        this.price = price;
        this.employee = employee;
        this.discount = discount;
        this.tickets = tickets;
        this.passengers = passengers;
        this.customer = customer;
    }
}
