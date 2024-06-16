package businesslogic;

import datarecords.Airport;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import persistence.*;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

class AirportManagerTest {
    BusinessLogic businessLogic;
    ClientService clientService;
    EmployeeService employeeService;
    AirportService airportService;
    Persistence persistence;

    List<Airport> airports = List.of(
            new Airport("LAX", "Los Angeles International Airport", "United States", "Los Angeles", 33.94250107, -118.4079971),
            new Airport("SYD", "Sydney Kingsford Smith International Airport", "Australia", "Sydney", -33.94609833, 151.177002)
    );

    @BeforeEach
    void setUp() {
        clientService = mock(ClientService.class);
        employeeService = mock(EmployeeService.class);
        airportService = mock(AirportService.class);
        persistence = PersistenceFactory.getFakeImplementation(null, null, clientService, employeeService, airportService, null, null, null, null, null, null, null, null, null);
        businessLogic = BusinessLogicFactory.getImplementation(persistence);
    }

    @Test
    void getAllAirportNames() {
        when(airportService.getAirports()).thenReturn(airports);

        businessLogic.getAirportManager().refresh();
        assertThat(businessLogic.getAirportManager().getAllAirportNames()).containsExactlyInAnyOrderElementsOf(airports.stream().map(airport -> airport.name).toList());

        verify(airportService, times(2)).getAirports();
    }
}