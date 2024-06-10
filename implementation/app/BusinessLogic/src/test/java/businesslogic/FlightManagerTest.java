package businesslogic;

import datarecords.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import persistence.FlightService;
import persistence.Persistence;
import persistence.RouteService;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.when;


public class FlightManagerTest {

    FlightManager flightManager;
    List<Flight> flights = new ArrayList<>();
    Airport A, B, C, D, E;
    RouteRaw AB, AD, DB, AC, CE, EB;
    RoutePlan trip1, trip2;
    @Mock
    FlightService flightService;
    @Mock
    RouteService routeService;
    @Mock
    BusinessLogic businessLogic;
    @Mock
    Persistence persistence;
    RouteManager routeManager;
    ArrayList<RouteRaw> routeList;

    FlightPlan plan;

    @BeforeEach
    public void setup() {
        MockitoAnnotations.openMocks(this);

        when(businessLogic.getPersistence()).thenReturn(persistence);
        when(persistence.getRouteService()).thenReturn(routeService);
        when(persistence.getFlightService()).thenReturn(flightService);

        when(businessLogic.getPersistence().getFlightService()).thenReturn(flightService);
        when(businessLogic.getPersistence().getRouteService()).thenReturn(routeService);
        flightManager = new FlightManager(businessLogic);
        routeManager = new RouteManager(businessLogic);

        A = new Airport("A");
        B = new Airport("B");
        C = new Airport("C");
        D = new Airport("D");
        E = new Airport("E");

        AB = new RouteRaw(A, B);
        AD = new RouteRaw(A, D);
        DB = new RouteRaw(D, B);
        AC = new RouteRaw(A, C);
        CE = new RouteRaw(C, E);
        EB = new RouteRaw(E, B);

        routeList = new ArrayList<>();
        routeList.add(AB);
        routeList.add(AD);
        routeList.add(DB);

        ArrayList<RoutePlan> tripList = new ArrayList<>();
        tripList.add(trip1);
        tripList.add(trip2);

        LocalDate date18 = LocalDate.of(2024, 4, 18);
        LocalDate date19 = LocalDate.of(2024, 4, 19);
        LocalDate date20 = LocalDate.of(2024, 4, 20);
        LocalDate date21 = LocalDate.of(2024, 4, 21);

        LocalTime clock0 = LocalTime.of(0, 0, 0);
        LocalTime clock2 = LocalTime.of(2, 0, 0);
        LocalTime clock4 = LocalTime.of(4, 0, 0);
        LocalTime clock5 = LocalTime.of(5, 0, 0);
        LocalTime clock6 = LocalTime.of(6, 0, 0);
        LocalTime clock7 = LocalTime.of(7, 0, 0);
        LocalTime clock12 = LocalTime.of(12, 0, 0);
        LocalTime clock13 = LocalTime.of(13, 0, 0);
        LocalTime clock14 = LocalTime.of(14, 0, 0);
        LocalTime clock20 = LocalTime.of(20, 0, 0);
        LocalTime clock21 = LocalTime.of(21, 0, 0);


        Flight flight1 = new Flight(1, ZonedDateTime.of(date19, clock6, ZoneId.systemDefault()), ZonedDateTime.of(date19, clock20, ZoneId.systemDefault()), AB);
        flights.add(flight1);
        Flight flight2 = new Flight(2, ZonedDateTime.of(date19, clock12, ZoneId.systemDefault()), ZonedDateTime.of(date20, clock2, ZoneId.systemDefault()), AB);
        flights.add(flight2);
        Flight flight3 = new Flight(3, ZonedDateTime.of(date18, clock6, ZoneId.systemDefault()), ZonedDateTime.of(date19, clock20, ZoneId.systemDefault()), AD);
        flights.add(flight3);
        Flight flight4 = new Flight(4, ZonedDateTime.of(date20, clock6, ZoneId.systemDefault()), ZonedDateTime.of(date20, clock20, ZoneId.systemDefault()), AD);
        flights.add(flight4);
        Flight flight5 = new Flight(5, ZonedDateTime.of(date19, clock7, ZoneId.systemDefault()), ZonedDateTime.of(date19, clock13, ZoneId.systemDefault()), AD);
        flights.add(flight5);
        Flight flight6 = new Flight(6, ZonedDateTime.of(date19, clock14, ZoneId.systemDefault()), ZonedDateTime.of(date19, clock20, ZoneId.systemDefault()), AD);
        flights.add(flight6);
        Flight flight7 = new Flight(7, ZonedDateTime.of(date21, clock6, ZoneId.systemDefault()), ZonedDateTime.of(date19, clock20, ZoneId.systemDefault()), DB);
        flights.add(flight7);
        Flight flight8 = new Flight(8, ZonedDateTime.of(date19, clock21, ZoneId.systemDefault()), ZonedDateTime.of(date20, clock5, ZoneId.systemDefault()), DB);
        flights.add(flight8);

        doReturn(routeManager).when(businessLogic).getRouteManager();
        doReturn(routeList).when(routeService).getRoutesRaw();
        List<Flight> abList = new ArrayList<>();
        abList.add(flight1);
        abList.add(flight2);
        doReturn(abList).when(flightService).getSpecificFlight(AB, ZonedDateTime.of(date19, clock0, ZoneId.systemDefault()), ZonedDateTime.of(date20, clock0, ZoneId.systemDefault()));
        List<Flight> adList = new ArrayList<>();
        adList.add(flight5);
        adList.add(flight6);
        doReturn(adList).when(flightService).getSpecificFlight(AD, ZonedDateTime.of(date19, clock0, ZoneId.systemDefault()), ZonedDateTime.of(date20, clock0, ZoneId.systemDefault()));
        List<Flight> dbList = new ArrayList<>();
        dbList.add(flight8);
        doReturn(dbList).when(flightService).getSpecificFlight(DB, ZonedDateTime.of(date19, clock14, ZoneId.systemDefault()), ZonedDateTime.of(date19, clock21, ZoneId.systemDefault()));
        doReturn(dbList).when(flightService).getSpecificFlight(DB, ZonedDateTime.of(date19, clock21, ZoneId.systemDefault()), ZonedDateTime.of(date20, clock4, ZoneId.systemDefault()));

        doReturn(routeList).when(routeService).getRoutes();
        plan = new FlightPlan(flight1);
        plan.add(flight8);
    }

    @Test
    public void testSearchFlight() throws FlightNotFoundException {

        LocalDate date = LocalDate.of(2024, 4, 19);

        ArrayList<FlightPlan> result = flightManager.getBestFlightPlans(A, B, 2, date, 1, 8);
        for (FlightPlan flightPlan : result) {

            System.out.println(flightPlan);

        }
        assertThat(result.size()).isEqualTo(4);


    }

    @Test
    void testGetDuration() {
        System.out.println(plan.getDuration());
    }


}
