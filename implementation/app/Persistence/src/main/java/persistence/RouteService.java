package persistence;

import datarecords.Route;
import datarecords.RouteRaw;

import java.util.List;

public interface RouteService {
    List<Route> getRoutes();

    List<RouteRaw> getRoutesRaw();

    Route getById(int id);


}
