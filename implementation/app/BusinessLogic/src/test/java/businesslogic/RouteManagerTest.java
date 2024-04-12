package businesslogic;

import datarecords.Airport;
import datarecords.Route;
import datarecords.RouteTrips;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import persistence.RouteService;

import java.util.ArrayList;

import static org.mockito.Mockito.when;

public class RouteManagerTest {

    RouteManager manager;
    ArrayList<Route> routes = new ArrayList<>();

    Airport A, B, C, D, E, F;

    @Mock
    RouteService routeService;

    @BeforeEach
    public void init() {

        MockitoAnnotations.openMocks(this);
        manager = new RouteManager(routeService);
        when(routeService.getRoutes()).thenReturn(routes);

        A = new Airport("A");
        B = new Airport("B");
        C = new Airport("C");
        D = new Airport("D");
        E = new Airport("E");
        F = new Airport("F");

        Route routeAB = new Route(1, A, B);
        Route routeAF = new Route(2, A, F);
        Route routeAC = new Route(3, A, C);
        Route routeAD = new Route(4, A, D);

        Route routeBD = new Route(5, B, D);
        Route routeBC = new Route(6, B, C);

        Route routeDC = new Route(7, D, C);
        Route routeDB = new Route(8, D, B);

        Route routeCE = new Route(9, C, E);

        Route routeEF = new Route(10, E, F);


        routes.add(routeAB);
        routes.add(routeAF);
        routes.add(routeAC);
        routes.add(routeAD);

        routes.add(routeBD);
        routes.add(routeBC);

        routes.add(routeDC);
        routes.add(routeDB);

        routes.add(routeCE);

        routes.add(routeEF);

        manager.disctinctRoutes = routes;

    }

    @Test
    public void testCreateRoute() {

        //ACT
        ArrayList<RouteTrips> trips = manager.searchRoutes(A, F, 4);

        for (RouteTrips routeTrips : trips) {

            System.out.println(routeTrips);

        }

        System.out.println(trips.size());


    }

}
