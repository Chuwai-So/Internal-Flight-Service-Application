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

import static org.assertj.core.api.Assertions.assertThat;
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
        // when(routeService.getRoutes()).thenReturn(routes);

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
        when(routeService.getRoutes()).thenReturn(routes);

        //ACT
        ArrayList<RouteTrips> trips = manager.searchRoutes(A, F, 4);

        for (RouteTrips routeTrips : trips) {

            System.out.println(routeTrips);

        }

        System.out.println(trips.size());


    }

    @Test
    public void testDistinctRoutes() {
        ArrayList<Route> routes2 = new ArrayList<>();
        A = new Airport("A");
        B = new Airport("B");
        C = new Airport("C");
        D = new Airport("D");
        Route route1 = new Route(1, A, B);
        Route route2 = new Route(2, A, B);
        Route route3 = new Route(3, A, B);
        Route route4 = new Route(1, A, C);
        Route route5 = new Route(1, A, C);
        Route route6 = new Route(1, B, C);
        routes2.add(route1);
        routes2.add(route2);
        routes2.add(route3);
        routes2.add(route4);
        routes2.add(route5);
        routes2.add(route6);
        when(routeService.getRoutes()).thenReturn(routes2);
        RouteManager manager2 = new RouteManager(routeService);
        manager2.filterDistinctRoutes();

        for (Route routes : manager2.disctinctRoutes) {

            System.out.println(routes);

        }

        assertThat(manager2.getDistinctRoutes().size()).isEqualTo(3);
    }

    @Test
    public void testSearchRoute() {
        ArrayList<Route> routes2 = new ArrayList<>();
        A = new Airport("A");
        B = new Airport("B");
        C = new Airport("C");
        D = new Airport("D");
        Route route1 = new Route(1, A, B);
        Route route2 = new Route(2, A, D);
        Route route3 = new Route(3, D, B);

        routes2.add(route1);
        routes2.add(route2);
        routes2.add(route3);

        when(routeService.getRoutes()).thenReturn(routes2);

        RouteManager manager2 = new RouteManager(routeService);
        manager2.disctinctRoutes = routes2;

        ArrayList<RouteTrips> trips = manager2.searchRoutes(A, B, 1);

        for (RouteTrips routeTrips : trips) {

            System.out.println(routeTrips);

        }

    }

}
