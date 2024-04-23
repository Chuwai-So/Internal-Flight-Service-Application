package persistence;

import datarecords.Flight;
import datarecords.Route;

import java.time.ZonedDateTime;
import java.util.List;

public interface FlightService {

    public List<Flight> getSpecificFlight(Route route, ZonedDateTime fromStart, ZonedDateTime toStart) throws PersistenceDatabaseException;
}
