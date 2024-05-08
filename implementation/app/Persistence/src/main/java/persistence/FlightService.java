package persistence;

import datarecords.Flight;
import datarecords.Route;
import datarecords.RouteRaw;

import java.time.ZonedDateTime;
import java.util.List;

public interface FlightService {

    public List<Flight> getSpecificFlight(Route route, ZonedDateTime fromStart, ZonedDateTime toStart) throws PersistenceDatabaseException;

    public List<Flight> getSpecificFlight(RouteRaw route, ZonedDateTime fromStart, ZonedDateTime toStart) throws PersistenceDatabaseException;

    public Flight getById(int id);
}
