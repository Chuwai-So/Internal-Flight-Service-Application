package persistence;

import datarecords.Flight;
import datarecords.Route;

import java.time.LocalDate;
import java.util.List;

public interface FlightService {
    public List<Flight> getFlights();

    public List<Flight> getSpecificFlight(Route route, LocalDate date);
}
