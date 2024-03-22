package datarecords;

import java.time.LocalDate;

public class Flight {
    public final String number;
    public final String gate;
    public final int length;
    public final LocalDate start;
    public final LocalDate end;
    public final Airport departure;
    public final Airport arrival;

    public Flight(String number, String gate, int length, LocalDate start, LocalDate end, Airport departure, Airport arrival) {
        this.number = number;
        this.gate = gate;
        this.length = length;
        this.start = start;
        this.end = end;
        this.departure = departure;
        this.arrival = arrival;
    }
}
