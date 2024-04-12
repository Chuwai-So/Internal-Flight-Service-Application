package datarecords;

import java.util.ArrayList;

public class RouteTrips {

    ArrayList<Route> routes = new ArrayList<>();


    public RouteTrips(Route route) {

        routes.add(route);

    }

    public RouteTrips(RouteTrips routeTrips) {

        for (Route route : routeTrips.routes) {

            routes.add(route);

        }

    }

    public void addRoutes(Route route) {

        routes.add(route);

    }

    public int getSize() {

        return routes.size();

    }

    public Airport getLastDestination() {

        return routes.getLast().destination;

    }

    @Override
    public String toString() {
        return "RouteTrips{" +
                "routes=" + routes +
                '}';
    }
}
