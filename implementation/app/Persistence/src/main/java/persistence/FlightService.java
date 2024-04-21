package persistence;

import datarecords.Aircraft;
import datarecords.Flight;
import datarecords.Route;

import java.time.ZonedDateTime;
import java.util.List;

public interface FlightService {

    public List<Flight> getSpecificFlight(Route route, ZonedDateTime start, ZonedDateTime latestEnd, List<Aircraft> aircrafts) throws PersistenceDatabaseException;
}
