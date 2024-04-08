package businesslogic;

import datarecords.Route;

import java.util.ArrayList;

public class RouteManager {

    ArrayList<Route> allRoutes = new ArrayList<>();
    ArrayList<Route> disctinctRoutes = new ArrayList<>();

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


    }


}
