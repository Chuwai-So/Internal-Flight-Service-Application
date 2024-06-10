package businesslogic;

import datarecords.Airport;
import datarecords.Route;
import datarecords.RoutePlan;
import datarecords.RouteRaw;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import persistence.Persistence;
import persistence.RouteService;

import java.util.ArrayList;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

public class RouteManagerTest {

    RouteManager manager;
    ArrayList<RouteRaw> routes = new ArrayList<>();

    Airport A, B, C, D, E, F;

    @Mock
    Persistence persistence;
    @Mock
    RouteService routeService;
    @Mock
    BusinessLogic businessLogic;

    @BeforeEach
    public void init() {

        MockitoAnnotations.openMocks(this);
        //manager = new RouteManager(routeService);
        // when(routeService.getRoutes()).thenReturn(routes);
        when(businessLogic.getPersistence()).thenReturn(persistence);
        when(persistence.getRouteService()).thenReturn(routeService);

        A = new Airport("A");
        B = new Airport("B");
        C = new Airport("C");
        D = new Airport("D");
        E = new Airport("E");
        F = new Airport("F");

        RouteRaw routeAB = new RouteRaw( A, B);
        RouteRaw routeAF = new RouteRaw( A, F);
        RouteRaw routeAC = new RouteRaw( A, C);
        RouteRaw routeAD = new RouteRaw(A, D);

        RouteRaw routeBD = new RouteRaw( B, D);
        RouteRaw routeBC = new RouteRaw(B, C);

        RouteRaw routeDC = new RouteRaw(D, C);
        RouteRaw routeDB = new RouteRaw(D, B);

        RouteRaw routeCE = new RouteRaw(C, E);

        RouteRaw routeEF = new RouteRaw(E, F);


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

        when(routeService.getRoutesRaw()).thenReturn(routes);
        manager = new RouteManager(businessLogic);
    }

    @Test
    public void testSearchRoute() {
        ArrayList<RoutePlan> trips = manager.searchRoutes(A, F, 4);
        assertThat(trips.size()).isEqualTo(6);
    }

    @Test
    public void testGetFiveBest() {
        ArrayList<RoutePlan> result = manager.getFiveBest(A, F, 3);
        assertThat(result).hasSize(4);
        assertThat(result.get(0).getFirstRoute().source).isEqualTo(A);
        assertThat(result.get(0).getLastDestination()).isEqualTo(F);
    }




//    @Test
//    public void testSearchRoute() {
//        ArrayList<RouteRaw> routes2 = new ArrayList<>();
//        A = new Airport("A");
//        B = new Airport("B");
//        C = new Airport("C");
//        D = new Airport("D");
//        RouteRaw route1 = new RouteRaw(A, B);
//        RouteRaw route2 = new RouteRaw( A, D);
//        RouteRaw route3 = new RouteRaw(D, B);
//
//        routes2.add(route1);
//        routes2.add(route2);
//        routes2.add(route3);
//
//        when(routeService.getRoutesRaw()).thenReturn(routes2);
//
//        RouteManager manager2 = new RouteManager(b);
//
//        ArrayList<RoutePlan> trips = manager2.searchRoutes(A, B, 1);
//
//        for (RoutePlan routePlan : trips) {
//
//            System.out.println(routePlan);
//
//        }
//
//    }

}
