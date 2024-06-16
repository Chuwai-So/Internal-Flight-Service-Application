package businesslogic;

import datarecords.Airport;
import datarecords.RoutePlan;
import datarecords.RouteRaw;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.within;


public class RoutePlanTest {
    Airport LHR, JFK;
    RouteRaw route;

    RoutePlan trip;

    @BeforeEach
    public void init() {
        LHR = new Airport("LHR", 51.47, -0.46);
        JFK = new Airport("JFK", 40.64, -73.78);
        route = new RouteRaw(LHR, JFK);
        trip = new RoutePlan(route);
    }

    @Test
    public void testDistance() {
        assertThat(trip.sumOfDistances()).isCloseTo(5539, within(1.0));
    }
}




