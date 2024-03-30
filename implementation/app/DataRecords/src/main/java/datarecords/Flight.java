package datarecords;

import java.time.LocalDate;

public class Flight {
    public Integer id;
    public final String gate;
    public final int length;
    public final LocalDate start;
    public final LocalDate end;
    public final Airport departure;
    public final Airport arrival;

    public Flight(String gate, int length, LocalDate start, LocalDate end, Airport departure, Airport arrival) {
        this.gate = gate;
        this.length = length;
        this.start = start;
        this.end = end;
        this.departure = departure;
        this.arrival = arrival;
    }

    public Flight(Integer id, String gate, int length, LocalDate start, LocalDate end, Airport departure, Airport arrival) {
        this.id = id;
        this.gate = gate;
        this.length = length;
        this.start = start;
        this.end = end;
        this.departure = departure;
        this.arrival = arrival;
    }
}
