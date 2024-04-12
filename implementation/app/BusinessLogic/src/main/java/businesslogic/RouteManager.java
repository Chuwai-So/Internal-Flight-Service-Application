package businesslogic;

import datarecords.Airport;
import datarecords.Route;
import datarecords.RouteTrips;

import java.util.ArrayList;

public class RouteManager {

    ArrayList<Route> allRoutes;
    ArrayList<Route> disctinctRoutes;

    // private final RoutService routService;

    public RouteManager() { // param: RouteService routService

        // this.routService = routeService;
        this.refresh();

    }

    public void refresh() {

        // allRoutes.clear();
        // allRoutes.addAll(routeService.getAll());

    }

//    public void filterDistinctRoutes() {
//
//        ArrayList<String> startEndTmp = new ArrayList<>();
//
//        for (Route route : allRoutes) {
//
//            if (!route.codeshare) {
//
//                disctinctRoutes.add(new Route(route.id, route.source, route.destination, route.codeshare, route.equipments));
//
//            } else {
//
//                if (!startEndTmp.contains(route.source + "" + route.destination))
//
//                    startEndTmp.add(route.source + "" + route.destination);
//                disctinctRoutes.add(new Route(route.id, route.source, route.destination, route.codeshare, route.equipments));
//
//            }
//
//        }
//
//    }

    /*
    // from to maxStops
    public ArrayList<RouteTrips> searchRoutes(Airport source, Airport destination, int maxStops) {

        //All the routes that start at the right spot
        ArrayList<Route> startRoutes = getSourceRoutes(source);

        // what we return at the end
        ArrayList<RouteTrips> trips = new ArrayList<>();

        ArrayList<RouteTrips> path = new ArrayList<>();

        for (int i = 0; i <= maxStops; i++) {
            // magic

            for (Route route : startRoutes) {

                if (route.destination == destination) {

                    trips.add(new RouteTrips());

                }
            }
        }


        return trips;

    }
     */

    ArrayList<RouteTrips> trips = new ArrayList<>();

    public void searchRoutes(Airport source, Airport destination, RouteTrips previous, int maxStopsLeft) {
        ArrayList<Route> startRoutes = getSourceRoutes(source);

        for (Route route : startRoutes) {
            RouteTrips path = new RouteTrips(previous); // Create a new path based on the previous one

            if (route.destination.equals(destination)) {
                path.addRoutes(route);
                trips.add(path);
            } else if (maxStopsLeft > 0) {
                path.addRoutes(route);
                searchRoutes(route.destination, destination, path, maxStopsLeft - 1); // Update maxStopsLeft for recursive call
            }
        }
    }

    public ArrayList<RouteTrips> searchRoutes(Airport source, Airport destination, int maxStops) {

        trips.clear();

        //All the routes that start at the right spot
        ArrayList<Route> startRoutes = getSourceRoutes(source);

        // what we return at the end
        for (Route route : startRoutes) {

            RouteTrips path = new RouteTrips(route);

            if (route.destination.equals(destination)) {

                trips.add(new RouteTrips(route));

            } else {

                int maxStopsLeft = maxStops;
                if (maxStopsLeft > 0) {

                    searchRoutes(route.destination, destination, path, maxStopsLeft -= 1);

                }
            }
        }

        return trips;

    }

    public ArrayList<Route> getSourceRoutes(Airport source) {

        ArrayList<Route> result = new ArrayList<>();

        for (Route route : disctinctRoutes) {

            if (route.source.equals(source)) {

                result.add(route);

            }
        }

        return result;

    }

    /*

    Alex seine Idee :D

    public ArrayList<Airport> alexMethode(ArrayList<Airport> source, int maxLength) {
        //1. get all neighbouring airports
        if (source.size() > maxLength) {
            return null;
        }

        ArrayList<Airport> result = new ArrayList<>();

        for (Route route : disctinctRoutes) {

            if (route.source.equals(source)) {
                //add filtering for layover time
                result.add(route);
            }
        }

        //sort routes by distance here
        for (Route route : result) {
            Airport porty = route.destination;
            ArrayList<Airport> modifiedList = source;
            modifiedList.add(porty);

            ArrayList<Airport> methodCallResult = alexMethode(modifiedList, maxLength);

            if (methodCallResult != null) {
                return methodCallResult;
            }
        }

        return null;
    }

     */

}
