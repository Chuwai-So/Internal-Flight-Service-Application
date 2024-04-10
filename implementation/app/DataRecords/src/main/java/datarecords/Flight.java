package datarecords;

import java.time.LocalDate;

public class Flight {
    public Integer id;
    public final LocalDate start;
    public final LocalDate end;
    public final Route route;
    public final Aircraft aircraft;

    public Flight(LocalDate start, LocalDate end, Route route, Aircraft aircraft) {
        this.start = start;
        this.end = end;
        this.route = route;
        this.aircraft = aircraft;
    }

    public Flight(Integer id, LocalDate start, LocalDate end, Route route, Aircraft aircraft) {
        this.id = id;
        this.start = start;
        this.end = end;
        this.route = route;
        this.aircraft = aircraft;
    }
}
