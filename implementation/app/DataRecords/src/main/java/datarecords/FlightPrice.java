package datarecords;

import java.time.LocalDate;

public class FlightPrice {
    public final int id;
    public final double price_per_km;
    public final LocalDate from;
    public final LocalDate until;
    public final Employee employee;

    public FlightPrice(int id, double price_per_km, LocalDate from, LocalDate until, Employee employee) {
        this.id = id;
        this.price_per_km = price_per_km;
        this.from = from;
        this.until = until;
        this.employee = employee;
    }
}
