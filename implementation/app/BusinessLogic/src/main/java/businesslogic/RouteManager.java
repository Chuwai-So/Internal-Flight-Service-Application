package businesslogic;

import datarecords.Route;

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

    public void filterDistinctRoutes() {

        ArrayList<String> startEndTmp = new ArrayList<>();

        for (Route route : allRoutes) {

            if (!route.codeshare) {
                
                disctinctRoutes.add(new Route(route.id, route.source, route.destination, route.codeshare, route.equipments));

            } else {

                if (!startEndTmp.contains(route.source + "" + route.destination))

                    startEndTmp.add(route.source + "" + route.destination);
                disctinctRoutes.add(new Route(route.id, route.source, route.destination, route.codeshare, route.equipments));

            }

        }

    }


}
