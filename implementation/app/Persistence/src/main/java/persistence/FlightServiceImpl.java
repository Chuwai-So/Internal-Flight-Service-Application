package persistence;

import datarecords.Route;

import java.util.ArrayList;

public class FlightServiceImpl implements FlightService{

    @Override
    public ArrayList<Route> getRoutes() {
        "SELECT * FROM Routes";

    }
}
