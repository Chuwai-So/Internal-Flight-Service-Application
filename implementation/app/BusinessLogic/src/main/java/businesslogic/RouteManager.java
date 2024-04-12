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

    public ArrayList<RouteTrips> searchRoutes(Airport source, Airport destination) {

        return searchRoutes(source, destination, 2);

    }

    // from to maxStops
    public ArrayList<RouteTrips> searchRoutes(Airport source, Airport destination, int maxStops) {


        //All the routes that start at the right spot
        ArrayList<Route> startRoutes = getSourceRoutes(source);

        // what we return at the end
        ArrayList<RouteTrips> trips = new ArrayList<>();


        for (int i = 0; i <= maxStops; i++) {


            // magic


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

}
