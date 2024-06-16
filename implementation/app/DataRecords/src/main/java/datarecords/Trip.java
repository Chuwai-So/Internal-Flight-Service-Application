package datarecords;

import java.time.Duration;
import java.util.List;

public class Trip {
    public final List<Flight> flights;

    public final Integer id;
    public final Double totalTripPrice;
    public final Duration totalTripDuration;

    public Trip(Integer id, Double totalTripPrice, Duration totalTripDuration, List<Flight> flights) {
        this.id = id;
        this.flights = flights;
        this.totalTripPrice = totalTripPrice;
        this.totalTripDuration = totalTripDuration;
    }

    public List<Flight> getFlights() {
        return flights;
    }

    public Integer getId() {
        return id;
    }

    public Double getTotalTripPrice() {
        return totalTripPrice;
    }

    public Duration getTotalTripDuration() {
        return totalTripDuration;
    }
}
