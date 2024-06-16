package businesslogic;

import datarecords.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import persistence.*;

import java.time.LocalDate;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.List;

import static org.mockito.Mockito.*;

class TicketManagerTest {

    BusinessLogic businessLogic;
    ClientService clientService;
    EmployeeService employeeService;
    AirportService airportService;
    TicketService ticketService;
    Persistence persistence;

    @BeforeEach
    void setUp() {
        clientService = mock(ClientService.class);
        employeeService = mock(EmployeeService.class);
        airportService = mock(AirportService.class);
        ticketService = mock(TicketService.class);
        persistence = PersistenceFactory.getFakeImplementation(null, null, clientService, employeeService, airportService, null, null, null, null, null, ticketService, null, null, null);
        businessLogic = BusinessLogicFactory.getImplementation(persistence);
    }


    @Test
    void insert() {
        Airport source = new Airport("LAX", "Los Angeles International Airport", "United States", "Los Angeles", 33.94250107, -118.4079971);
        Airport destination = new Airport("SYD", "Sydney Kingsford Smith International Airport", "Australia", "Sydney", -33.94609833, 151.177002);
        Airline airline = new Airline("AA", "American Airlines", "AAL", "AMERICAN", "United States");
        Route route = new Route(1969, source, destination, airline);
        Aircraft aircraft = new Aircraft("A320", "A320", "Airbus A320");
        Flight flight = new Flight(1234, ZonedDateTime.from(LocalDate.now().atStartOfDay(ZoneId.systemDefault())), ZonedDateTime.from(LocalDate.now().plusDays(1).atStartOfDay(ZoneId.systemDefault())), route, aircraft);
        Client passenger = new Client("1", "1", LocalDate.now());
        List<Extra> extras = List.of(new Extra(20.0, ExtraType.FOOD_NORMAL));
        Booking booking = new Booking(1234, 20.0, new DiscountIndividual(10.0), ZonedDateTime.from(LocalDate.now().atStartOfDay(ZoneId.systemDefault())));

        businessLogic.getTicketManager().insert(passenger, flight, "1", false, extras, booking);
        verify(ticketService, times(1)).insert(any(Ticket.class));
    }
}