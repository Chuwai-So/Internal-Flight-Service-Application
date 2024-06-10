package persistence;

import datarecords.Airline;
import datarecords.Airport;
import datarecords.Flight;
import datarecords.Route;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.time.ZonedDateTime;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class FlightServiceImplTest {
    static Persistence persistence;

    @BeforeAll
    static void setUp() {
        persistence = PersistenceFactory.getImplementation();
    }

    @Test
    void getSpecificFlight() {
        Airport source = new Airport("LAX", "Los Angeles International Airport", "United States", "Los Angeles",33.94250107, -118.4079971);
        Airport destination = new Airport("SYD", "Sydney Kingsford Smith International Airport", "Australia","Sydney", -33.94609833, 151.177002);
        Airline airline = new Airline("AA", "American Airlines", "AAL", "AMERICAN", "United States");

        Route route = new Route(1969, source, destination, airline);

        ZonedDateTime start = ZonedDateTime.parse("2024-06-03T00:00:00Z");
        ZonedDateTime end = ZonedDateTime.parse("2024-06-05T00:00:00Z");

        List<Flight> flights = persistence.getFlightService().getSpecificFlight(route, start, end);

        assertThat(flights.size()).isEqualTo(7);
        assertThat(flights.getFirst().id).isEqualTo(294613);
    }
}
