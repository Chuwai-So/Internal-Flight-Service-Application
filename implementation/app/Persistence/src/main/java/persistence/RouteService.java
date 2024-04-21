package persistence;

import datarecords.Airline;
import datarecords.Airport;
import datarecords.Route;

import java.util.List;

public interface RouteService {
    List<Route> getRoutes(List<Airport> airports, List<Airline> airlines);
}
