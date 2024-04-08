package datarecords;

import java.util.List;

public class Trip {
    public final List<Flight> flights;

    public Trip(List<Flight> flights) {
        this.flights = flights;
    }


}
