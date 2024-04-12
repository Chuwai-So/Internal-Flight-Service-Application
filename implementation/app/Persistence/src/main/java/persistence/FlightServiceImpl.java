package persistence;

import datarecords.Flight;
import datarecords.Route;

import java.time.LocalDate;
import java.util.List;

public class FlightServiceImpl implements FlightService {
    @Override
    public List<Flight> getFlights() {
        return null;
    }

    @Override
    public List<Flight> getSpecificFlight(Route route, LocalDate date) {
        return null;
    }
}
