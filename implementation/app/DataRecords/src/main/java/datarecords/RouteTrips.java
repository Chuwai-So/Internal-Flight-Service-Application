package datarecords;

import java.util.ArrayList;
import java.util.stream.Stream;

public class RouteTrips {

    ArrayList<RouteRaw> routes = new ArrayList<>();


    public RouteTrips(RouteRaw route) {

        routes.add(route);

    }

    public RouteTrips(RouteTrips routeTrips) {

        for (RouteRaw route : routeTrips.routes) {

            routes.add(route);

        }

    }

    public RouteRaw get(int index) {
        return routes.get(index);
    }

    public void addRoutes(RouteRaw route) {

        routes.add(route);

    }

    public static double getDistance(Airport source, Airport destination) {
        final int R = 6371;
        double latDistance = Math.toRadians(destination.latitude - source.latitude);
        double lonDistance = Math.toRadians(destination.longitude - source.longitude);
        double a = Math.sin(latDistance / 2) * Math.sin(latDistance / 2)
                + Math.cos(Math.toRadians(source.latitude)) * Math.cos(Math.toRadians(destination.latitude))
                * Math.sin(lonDistance / 2) * Math.sin(lonDistance / 2);
        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
        double distance = R * c; // Distance in kilometers
        return distance;
    }

    public double calculateDistance(RouteRaw route) {
        return getDistance(route.source, route.destination);
    }

    public double sumOfDistances() {
        return routes.stream()
                .mapToDouble(this::calculateDistance)
                .sum();
    }

    // Stream method to stream through all routes
    public Stream<RouteRaw> stream() {
        return routes.stream();
    }

    public int getSize() {

        return routes.size();

    }

    public Airport getLastDestination() {

        return routes.getLast().destination;

    }

    public RouteRaw getFirstRoute() {

        return routes.get(0);

    }

    public ArrayList<RouteRaw> getRoutes() {

        return routes;

    }

    public void removeFirst() {

        routes.remove(0);
    }

    @Override
    public String toString() {
        return "RouteTrips{" +
                "routes=" + routes +
                '}';
    }
}
