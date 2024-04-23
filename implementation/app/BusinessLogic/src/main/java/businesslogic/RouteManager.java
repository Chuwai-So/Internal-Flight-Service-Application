package businesslogic;

import datarecords.Airport;
import datarecords.Route;
import datarecords.RouteTrips;
import persistence.RouteService;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class RouteManager {

    private static final double EARTH_RADIUS = 6371;
    ArrayList<Route> allRoutes = new ArrayList<>();
    ArrayList<Route> disctinctRoutes = new ArrayList<>();

    private final BusinessLogic businessLogic;
    private final RouteService routeService;

    public RouteManager(BusinessLogic businessLogic, RouteService routeService) { // param: RouteService routService
        this.businessLogic = businessLogic;
        this.routeService = routeService;
        this.refresh();

    }

    public RouteManager(RouteService routeService) { // param: RouteService routService
        this.businessLogic = null;
        this.routeService = routeService;
        this.refresh();

    }

    public void refresh() {
        List<Route> routes = routeService.getRoutes();
        if (routes != null) {
            allRoutes.clear();
            allRoutes.addAll(routes);
        } else {
            System.out.println("911 is an inside job");
        }
    }


    public void filterDistinctRoutes() {

        disctinctRoutes.clear();

        ArrayList<String> startEndTmp = new ArrayList<>();

        for (Route route : allRoutes) {

            if (!startEndTmp.contains(route.source + "" + route.destination)) {

                startEndTmp.add(route.source + "" + route.destination);
                disctinctRoutes.add(new Route(route.id, route.source, route.destination, route.codeshare));

            }

        }

    }

    public ArrayList<Route> getDistinctRoutes() {
        return this.disctinctRoutes;
    }


    public void searchRoutes(Airport source, Airport destination, RouteTrips previous, int maxStopsLeft, ArrayList<RouteTrips> trips) {
        ArrayList<Route> startRoutes = getSourceRoutes(source);

        for (Route route : startRoutes) {
            RouteTrips path = new RouteTrips(previous); // Create a new path based on the previous one

            if (route.destination.equals(destination)) {
                path.addRoutes(route);
                trips.add(path);
            } else if (maxStopsLeft > 0) {
                path.addRoutes(route);
                searchRoutes(route.destination, destination, path, maxStopsLeft - 1, trips); // Update maxStopsLeft for recursive call
            }
        }
    }

    public ArrayList<RouteTrips> searchRoutes(Airport source, Airport destination, int maxStops) {

        filterDistinctRoutes();

        System.out.println("search routes: ");
        System.out.println("from considered: " + source);
        System.out.println("To considered: " + destination);
        System.out.println("max stops recieved: " + maxStops);

        //final trips that will be returned
        ArrayList<RouteTrips> trips = new ArrayList<>();

        //All the routes that start at the right spot
        ArrayList<Route> startRoutes = getSourceRoutes(source);

        System.out.println("these are the source routes beginning: " + startRoutes);
        if (disctinctRoutes.isEmpty()) {

            System.out.println("distinct routes does not work");

        } else {

            System.out.println("distinct routes works!");

        }

        // what we return at the end
        for (Route route : startRoutes) {

            System.out.println("start route iteration");
            System.out.println("current final list: " + trips);

            RouteTrips path = new RouteTrips(route);

            if (route.destination.equals(destination)) {

                trips.add(new RouteTrips(route));

            } else {

                int maxStopsLeft = maxStops;
                if (maxStopsLeft > 0) {

                    searchRoutes(route.destination, destination, path, maxStopsLeft -= 1, trips);

                }
            }
        }

        System.out.println("here are the trips:");
        System.out.println(trips);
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
    //double lat1, double lon1, double lat2, double lon2


    public ArrayList<RouteTrips> getFiveBest(Airport source, Airport end, int maxStops) {

        ArrayList<RouteTrips> allTargetRouteTrips = this.searchRoutes(source, end, maxStops);
        ArrayList<RouteTrips> result = new ArrayList<>();
        allTargetRouteTrips.sort(Comparator.comparingDouble(RouteTrips::sumOfDistances));
        int limit = Math.min(5, allTargetRouteTrips.size());
        for (int i = 0; i < limit; i++) {
            result.add(allTargetRouteTrips.get(i));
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
