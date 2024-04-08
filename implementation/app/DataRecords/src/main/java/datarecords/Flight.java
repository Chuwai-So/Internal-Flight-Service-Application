package datarecords;

import java.time.LocalDate;

public class Flight {
    public Integer id;
    public final String gate;
    public final int length;
    public final LocalDate start;
    public final LocalDate end;
    public final Route route;

    public Flight(String gate, int length, LocalDate start, LocalDate end, Route route) {
        this.gate = gate;
        this.length = length;
        this.start = start;
        this.end = end;
        this.route = route;
    }

    public Flight(Integer id, String gate, int length, LocalDate start, LocalDate end, Route route) {
        this.id = id;
        this.gate = gate;
        this.length = length;
        this.start = start;
        this.end = end;
        this.route = route;
    }
}
