package datarecords;

import java.time.Duration;
import java.time.ZonedDateTime;

public class Flight {
    public Integer id;
    public final ZonedDateTime start;
    public final ZonedDateTime end;
    public final Route route;

    public final Aircraft aircraft;

    public RouteRaw routeraw;

    public final Duration duration;

    public Flight(ZonedDateTime start, ZonedDateTime end, Route route, Aircraft aircraft) {
        this.start = start;
        this.end = end;
        this.route = route;
        this.aircraft = aircraft;
        this.duration = Duration.between(start.toLocalDateTime(), end.toLocalDateTime());
    }

    public Flight(Integer id, ZonedDateTime start, ZonedDateTime end, Route route, Aircraft aircraft) {
        this.id = id;
        this.start = start;
        this.end = end;
        this.route = route;
        this.aircraft = aircraft;
        this.duration = Duration.between(start.toLocalDateTime(), end.toLocalDateTime());
    }

    public Flight(int id, ZonedDateTime start, ZonedDateTime end, RouteRaw route) {
        this.id = id;
        this.start = start;
        this.end = end;
        this.routeraw = route;
        this.route = null;
        this.duration = Duration.between(start.toLocalDateTime(), end.toLocalDateTime());
        this.aircraft = null;
    }



    @Override
    public String toString() {
        return "Flight{" + "id=" + id +
                " }";
    }

    public Route getRoute() {
        return this.route;
    }
}
