package businesslogic;

import datarecords.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import persistence.*;

import javax.management.relation.Role;
import javax.management.relation.RoleList;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.mockito.Mockito.*;

class DashboardManagerTest {
    AircraftService aircraftService;
    AirlineService airlineService;
    AirportService airportService;
    AuthenticationService authenticationService;
    BookingService bookingService;
    ClientService clientService;
    DatabaseProvider databaseProvider;
    EmployeeService employeeService;
    FlightService flightService;
    RouteService routeService;

    TicketService ticketService;
    FlightPriceService flightPriceService;
    ExtraService extraService;

    Persistence persistence;
    BusinessLogic businessLogic;

    ArrayList<Booking> bookingArrayList;


    @BeforeEach
    void setUp() {
        aircraftService = mock(AircraftService.class);
        airlineService = mock(AirlineService.class);
        airportService = mock(AirportService.class);
        authenticationService = mock(AuthenticationService.class);
        bookingService = mock(BookingService.class);
        clientService = mock(ClientService.class);
        databaseProvider = mock(DatabaseProvider.class);
        employeeService = mock(EmployeeService.class);
        flightService = mock(FlightService.class);
        routeService = mock(RouteService.class);
        ticketService = mock(TicketService.class);
        flightPriceService = mock(FlightPriceService.class);
        extraService = mock(ExtraService.class);

        persistence = PersistenceFactory.getFakeImplementation(databaseProvider, authenticationService, clientService, employeeService, airportService, airlineService, aircraftService, flightService, routeService, bookingService, ticketService, flightPriceService, extraService);

        businessLogic = BusinessLogicFactory.getImplementation(persistence);


        //Create BookingsList for mock
        ArrayList<Booking> bookings = new ArrayList<>();

        //Create Employee
        ArrayList<EmployeeRole> rolesOfMusk = new ArrayList<>();
        rolesOfMusk.add(EmployeeRole.MANAGER);
        rolesOfMusk.add(EmployeeRole.AGENT);
        rolesOfMusk.add(EmployeeRole.ADMIN);
        rolesOfMusk.add(EmployeeRole.SALES);
        Employee employee = new Employee(1, "Elon", "Musk", rolesOfMusk);

        //Create some things for creation of
        ArrayList<Flight> flights = new ArrayList<>();
        Airport airportStart = new Airport("a", "b", "c", "d", 10, 10);
        Airport airportEnd = new Airport("d", "c", "b", "a", 100, 100);
        Airline airline = new Airline("a", "b", "c", "d", "e");
        Route route = new Route(1, airportStart, airportEnd, airline);
        Aircraft aircraft = new Aircraft("a", "b", "c");
        Flight flight = new Flight(1, ZonedDateTime.now().minusDays(1), ZonedDateTime.now().plusDays(1), route, aircraft);
        DiscountIndividual discount = new DiscountIndividual(10.0);
        ArrayList<Client> passangers = new ArrayList<>();
        ArrayList<Extra> extras = new ArrayList<>();
        Extra extra = new Extra(10, ExtraType.LEGROOM);
        extras.add(extra);


        //Create different Bookings with different Clients
        Client customer1 = new Client("My", "Client1", LocalDate.of(2000, 5, 10));
        Client passanger1 = new Client("My", "Passanger1", LocalDate.of(2000, 5, 10));
        passangers.add(passanger1);

        Client customer2 = new Client("My", "Client2", LocalDate.of(2000, 5, 10));
        Client passanger2 = new Client("My", "Passanger2", LocalDate.of(2000, 5, 10));
        passangers.add(passanger2);

        Client customer3 = new Client("My", "Client3", LocalDate.of(2000, 5, 10));
        Client passanger3 = new Client("My", "Passanger3", LocalDate.of(2000, 5, 10));
        passangers.add(passanger3);

        ZonedDateTime created1 = ZonedDateTime.parse("2000-10-10T10:10:10.000000010+02:00[Europe/Berlin]");
        ZonedDateTime created2 = ZonedDateTime.parse("2010-10-10T10:10:10.000000010+02:00[Europe/Berlin]");
        ZonedDateTime created3 = ZonedDateTime.parse("2020-10-10T10:10:10.000000010+02:00[Europe/Berlin]");

        ArrayList<Ticket> tickets = new ArrayList<>();


        // Create / Add Bookings
        Booking booking1 = new Booking(1, 1.0, employee, tickets, flights, discount, passangers, customer1, created1);
        Booking booking2 = new Booking(2, 2.0, employee, tickets, flights, discount, passangers, customer2, created2);
        Booking booking3 = new Booking(3, 3.0, employee, tickets, flights, discount, passangers, customer3, created3);
        bookings.add(booking1);
        bookings.add(booking2);
        bookings.add(booking3);

        bookingArrayList = bookings;

    }

    @ParameterizedTest
    @CsvSource({
            "1, 1990-10-10T10:10:10.000000010+02:00[Europe/Berlin], 2005-10-10T10:10:10.000000010+02:00[Europe/Berlin]",
            "2, 2005-10-10T10:10:10.000000010+02:00[Europe/Berlin], 2025-10-10T10:10:10.000000010+02:00[Europe/Berlin]",
            "3, 1990-10-10T10:10:10.000000010+02:00[Europe/Berlin], 2030-10-10T10:10:10.000000010+02:00[Europe/Berlin]"
    })
    void getBookingsInTimeframeTest(String expectedResult, String startDate, String endDate) {

        ZonedDateTime start = convertStringToZonedDateTime(startDate);
        ZonedDateTime end = convertStringToZonedDateTime(endDate);

        when(businessLogic.getPersistence().getBookingService().getAll()).thenReturn(bookingArrayList);

        List<Booking> bookingsInTimeframe = businessLogic.getDashboardManager().getBookingsInTimeframe(start, end);
        assertThat(bookingsInTimeframe.size()).isEqualTo(Integer.valueOf(expectedResult));
    }

    @ParameterizedTest
    @CsvSource({
            "1, 1990-10-10T10:10:10.000000010+02:00[Europe/Berlin], 2005-10-10T10:10:10.000000010+02:00[Europe/Berlin]",
            "2, 2005-10-10T10:10:10.000000010+02:00[Europe/Berlin], 2015-10-10T10:10:10.000000010+02:00[Europe/Berlin]",
            "3, 2015-10-10T10:10:10.000000010+02:00[Europe/Berlin], 2025-10-10T10:10:10.000000010+02:00[Europe/Berlin]"
    })
    void getExactBookingInTimeframeTest(String expectedResult, String startDate, String endDate) {

        ZonedDateTime start = convertStringToZonedDateTime(startDate);
        ZonedDateTime end = convertStringToZonedDateTime(endDate);

        when(businessLogic.getPersistence().getBookingService().getAll()).thenReturn(bookingArrayList);

        List<Booking> bookingsInTimeframe = businessLogic.getDashboardManager().getBookingsInTimeframe(start, end);
        assertThat(bookingsInTimeframe.getFirst().getId()).isEqualTo(bookingArrayList.get(Integer.valueOf(expectedResult)- 1).getId());
    }

    public static ZonedDateTime convertStringToZonedDateTime(String source) {
        if (source == null || source.isEmpty()) {
            throw new IllegalArgumentException("Source string is null or empty");
        }
        try {
            return ZonedDateTime.parse(source);
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("Failed to convert String to ZonedDateTime", e);
        }
    }


}
