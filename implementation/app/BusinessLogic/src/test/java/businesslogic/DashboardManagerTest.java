package businesslogic;

import datarecords.*;
import org.assertj.core.api.SoftAssertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import persistence.*;

import java.time.LocalDate;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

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
    FinanceManagerService financeManagerService;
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
        financeManagerService = mock(FinanceManagerService.class);

        persistence = PersistenceFactory.getFakeImplementation(databaseProvider, authenticationService, clientService, employeeService, airportService, airlineService, aircraftService, flightService, routeService, bookingService, ticketService, flightPriceService, extraService, financeManagerService);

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
        //initialize route
        Airport airportStart = new Airport("a", "b", "c", "d", 10, 10);
        Airport airportEnd = new Airport("d", "c", "b", "a", 100, 100);
        Airline airline = new Airline("a", "b", "c", "d", "e");
        Route route = new Route(1, airportStart, airportEnd, airline);
        //initialize flight
        Aircraft aircraft = new Aircraft("a", "b", "c");
        Flight flight = new Flight(1, ZonedDateTime.now().minusDays(1), ZonedDateTime.now().plusDays(1), route, aircraft);

        //initialize customers and passangers with their chosen extras
        DiscountIndividual discount = new DiscountIndividual(10.0);
        ArrayList<Client> passangers = new ArrayList<>();
        ArrayList<Extra> extras1 = new ArrayList<>();
        Extra extra = new Extra(10, ExtraType.LEGROOM);
        extras1.add(extra);
        ArrayList<Extra> extras2 = new ArrayList<>();
        Extra extra2 = new Extra(10, ExtraType.LUGGAGE);
        extras2.add(extra2);


        //Create different Bookings
        Client customer1 = new Client("My", "Client1", LocalDate.of(2000, 5, 10));
        Client passanger1 = new Client("My", "Passanger1", LocalDate.of(2000, 5, 10));
        passangers.add(passanger1);


        ZonedDateTime created1 = ZonedDateTime.parse("2000-10-10T10:10:10.000000010+02:00[Europe/Berlin]");
        ZonedDateTime created2 = ZonedDateTime.parse("2010-10-10T10:10:10.000000010+02:00[Europe/Berlin]");
        ZonedDateTime created3 = ZonedDateTime.parse("2020-10-10T10:10:10.000000010+02:00[Europe/Berlin]");

        //Creating tickets
        ArrayList<Ticket> tickets = new ArrayList<>();
        ArrayList<Ticket> tickets2 = new ArrayList<>();
        Ticket ticket1 = new Ticket(passanger1, flight, "20C", false, extras1, new Booking(1, 1, null, null, null, null, null, null, null));
        Ticket ticket2 = new Ticket(passanger1, flight, "20C", false, extras2, new Booking(2, 1, null, null, null, null, null, null, null));
        tickets.add(ticket1);
        tickets2.add(ticket2);

        // Create / Add Bookings
        Booking booking1 = new Booking(1, 1.0, employee, tickets, flights, discount, passangers, customer1, created1);
        Booking booking2 = new Booking(2, 2.0, employee, tickets2, flights, discount, passangers, customer1, created2);
        Booking booking3 = new Booking(3, 3.0, employee, tickets, flights, discount, passangers, customer1, created3);
        Booking booking4 = new Booking(4, 4.0, employee, tickets, flights, discount, passangers, customer1, created3);
        bookings.add(booking1);
        bookings.add(booking2);
        bookings.add(booking3);
        bookings.add(booking4);

        bookingArrayList = bookings;

    }

    @Order(1)
    @ParameterizedTest
    @CsvSource({
            "1, 1990-10-10T10:10:10.000000010+02:00[Europe/Berlin], 2005-10-10T10:10:10.000000010+02:00[Europe/Berlin]",
            "2, 2015-10-10T10:10:10.000000010+02:00[Europe/Berlin], 2025-10-10T10:10:10.000000010+02:00[Europe/Berlin]",
            "3, 2005-10-10T10:10:10.000000010+02:00[Europe/Berlin], 2030-10-10T10:10:10.000000010+02:00[Europe/Berlin]",
            "4, 1990-10-10T10:10:10.000000010+02:00[Europe/Berlin], 2030-10-10T10:10:10.000000010+02:00[Europe/Berlin]"
    })
    void testGetBookingsInTimeframe(String expectedResult, String startDate, String endDate) {

        ZonedDateTime start = convertStringToZonedDateTime(startDate);
        ZonedDateTime end = convertStringToZonedDateTime(endDate);

        when(businessLogic.getPersistence().getBookingService().getAllInTimeframe(start, end)).thenReturn(bookingArrayList);

        List<Booking> bookingsInTimeframe = businessLogic.getDashboardManager().getBookingsInTimeframe(start, end);
        assertThat(bookingsInTimeframe.size()).isEqualTo(Integer.valueOf(expectedResult));
    }

    @Order(2)
    @Test
    void testGetBookingsInTimeframeEmptyParameters() {

        ZonedDateTime start = null;
        ZonedDateTime end = null;

        when(businessLogic.getPersistence().getBookingService().getAllInTimeframe(start, end)).thenReturn(bookingArrayList);

        assertThatThrownBy(() -> businessLogic.getDashboardManager().getBookingsInTimeframe(start, end)).isInstanceOf(IllegalArgumentException.class);
    }

    @Order(3)
    @ParameterizedTest
    @CsvSource({
            "1, 1990-10-10T10:10:10.000000010+02:00[Europe/Berlin], 2005-10-10T10:10:10.000000010+02:00[Europe/Berlin]",
            "2, 2005-10-10T10:10:10.000000010+02:00[Europe/Berlin], 2015-10-10T10:10:10.000000010+02:00[Europe/Berlin]",
            "3, 2015-10-10T10:10:10.000000010+02:00[Europe/Berlin], 2025-10-10T10:10:10.000000010+02:00[Europe/Berlin]",
    })
    void testGetExactBookingInTimeframe(String expectedResult, String startDate, String endDate) {

        //setup and training
        ZonedDateTime start = convertStringToZonedDateTime(startDate);
        ZonedDateTime end = convertStringToZonedDateTime(endDate);
        when(businessLogic.getPersistence().getBookingService().getAllInTimeframe(start, end)).thenReturn(bookingArrayList);

        List<Booking> bookingsInTimeframe = businessLogic.getDashboardManager().getBookingsInTimeframe(start, end);
        System.out.println(bookingsInTimeframe);
        assertThat(bookingsInTimeframe.getFirst().id).isEqualTo(bookingArrayList.get(Integer.valueOf(expectedResult) - 1).getId());
    }

    @Order(4)
    @ParameterizedTest
    @CsvSource({
            "2040-10-10T10:10:10.000000010+02:00[Europe/Berlin], 2050-10-10T10:10:10.000000010+02:00[Europe/Berlin]",
    })
    void testGetExactBookingInTimeframeNoBookings(String startDate, String endDate) {

        //setup and training
        ZonedDateTime start = convertStringToZonedDateTime(startDate);
        ZonedDateTime end = convertStringToZonedDateTime(endDate);
        when(businessLogic.getPersistence().getBookingService().getAllInTimeframe(start, end)).thenReturn(bookingArrayList);

        List<Booking> bookingsInTimeframe = businessLogic.getDashboardManager().getBookingsInTimeframe(start, end);
        assertThat(bookingsInTimeframe).isEqualTo(Collections.EMPTY_LIST);
    }

    @Order(5)
    @Test
    void testGetAllBookingStatisticsPrice() {
        when(businessLogic.getPersistence().getBookingService().getAll()).thenReturn(bookingArrayList);
        double salesVolume = businessLogic.getDashboardManager().getAllBookingsSalesVolume();

        assertThat(salesVolume).isEqualTo(10.0);
    }

    @Order(6)
    @Test
    void getAllBookingStatisticsCount() {
        when(businessLogic.getPersistence().getBookingService().getAll()).thenReturn(bookingArrayList);
        Integer count = businessLogic.getDashboardManager().getAllBookingsCount();

        assertThat(count).isEqualTo(4);
    }

    @Order(7)
    @ParameterizedTest
    @CsvSource({
            "2000-10-10T10:10:10.000000010+02:00[Europe/Berlin], 1",
            "2010-10-10T10:10:10.000000010+02:00[Europe/Berlin], 1",
            "2020-10-10T10:10:10.000000010+02:00[Europe/Berlin], 2",
            "2030-10-10T10:10:10.000000010+02:00[Europe/Berlin], 0"
    })
    void testdpgCountPerDay(String date, String expected) {
        ZonedDateTime day = convertStringToZonedDateTime(date);
        Integer count = businessLogic.getDashboardManager().dpgBookingCountPerDay(bookingArrayList, day);

        assertThat(count).isEqualTo(Integer.valueOf(expected));
    }

    @Order(8)
    @ParameterizedTest
    @CsvSource({
            "2000-10-10T10:10:10.000000010+02:00[Europe/Berlin], 1, 1",
            "2010-10-10T10:10:10.000000010+02:00[Europe/Berlin], 2, 1",
            "2020-10-10T10:10:10.000000010+02:00[Europe/Berlin], 0.07 , 100",
            "2020-10-10T10:10:10.000000010+02:00[Europe/Berlin], 0.007 , 1000"
    })
    void testdpgVolumePerDay(String date, String expected, String divider) {
        ZonedDateTime day = convertStringToZonedDateTime(date);
        double salesVolume = businessLogic.getDashboardManager().dpgSalesVolumePerDay(bookingArrayList, day, Double.parseDouble(divider));

        assertThat(salesVolume).isEqualTo(Double.valueOf(expected));
    }


    @Order(9)
    @ParameterizedTest
    @CsvSource({
            "2000-10-10T10:10:10.000000010+02:00[Europe/Berlin], 2000-10-11T10:10:10.000000010+02:00[Europe/Berlin], 2",
            "2010-10-10T10:10:10.000000010+02:00[Europe/Berlin], 2010-10-12T10:10:10.000000010+02:00[Europe/Berlin], 3",
            "2010-10-10T10:10:10.000000010+02:00[Europe/Berlin], 2010-10-10T10:10:10.000000010+02:00[Europe/Berlin], 1"

    })
    void testGetDaysInBetweenBoundaries(String start, String end, String expectedCount) {
        ZonedDateTime startDay = convertStringToZonedDateTime(start);
        ZonedDateTime endDay = convertStringToZonedDateTime(end);

        List<ZonedDateTime> days = businessLogic.getDashboardManager().getDaysInBetweenBoundaries(startDay, endDay);

        assertThat(days.size()).isEqualTo(Integer.parseInt(expectedCount)).isNotNull();
    }


    @Order(10)
    @Test
    void testFormatZonedDateTime() {
        ZonedDateTime date = ZonedDateTime.of(2005, 10, 10, 10, 10, 10, 10, ZoneId.systemDefault());
        String formattedDate = businessLogic.getDashboardManager().formatZonedDateTime(date);
        assertThat(formattedDate).isEqualTo("2005-10-10");
    }

    @Order(11)
    @ParameterizedTest
    @CsvSource({
            "LEGROOM, 3",
            "FOOD_NORMAL, 0",
            "LUGGAGE, 1"
    })
    void testGetExtraCount(String searchFor, String expectedCount) {
        Integer count;
        if (searchFor.equalsIgnoreCase(ExtraType.LEGROOM.toString())) {
            count = businessLogic.getDashboardManager().getExtraCount(bookingArrayList, ExtraType.LEGROOM);
        } else if (searchFor.equalsIgnoreCase(ExtraType.LUGGAGE.toString())) {
            count = businessLogic.getDashboardManager().getExtraCount(bookingArrayList, ExtraType.LUGGAGE);
        } else if (searchFor.equalsIgnoreCase(ExtraType.FOOD_NORMAL.toString())) {
            count = businessLogic.getDashboardManager().getExtraCount(bookingArrayList, ExtraType.FOOD_NORMAL);
        } else {
            count = 0;
        }

        assertThat(count).isEqualTo(Integer.parseInt(expectedCount));

    }

    @Order(12)
    @ParameterizedTest
    @CsvSource({
            "2005-10-10, 2005-10-12, 2005-10-10T00:00+02:00, 2005-10-12T00:00+02:00",
            "2005-10-12, 2005-10-10, 2005-10-10T00:00+02:00, 2005-10-12T00:00+02:00",
            "2005-10-10, 2005-10-10, 2005-10-10T00:00+02:00, 2005-10-11T00:00+02:00"

    })
    void testDateConverter(String localDateStart, String localDateEnd, String zonedDateStart, String zonedDateEnd) {

        String zonedStart = zonedDateStart + "[" + ZoneId.systemDefault() + "]";
        String zonedEnd = zonedDateEnd + "[" + ZoneId.systemDefault() + "]";


        LocalDate start = LocalDate.parse(localDateStart);
        LocalDate end = LocalDate.parse(localDateEnd);
        List<ZonedDateTime> dates = businessLogic.getDashboardManager().dateConverter(start, end);

        SoftAssertions.assertSoftly(softly -> {
            softly.assertThat(dates.getFirst().toString()).isEqualTo(zonedStart);
            softly.assertThat(dates.getLast().toString()).isEqualTo(zonedEnd);
        });

        System.out.println(ZoneId.systemDefault());
    }


    public ZonedDateTime convertStringToZonedDateTime(String source) {
        if (source == null || source.isEmpty()) {
            throw new IllegalArgumentException("Source string is null or empty");
        }
        try {
            ZonedDateTime date = ZonedDateTime.parse(source);

            if (date.getZone().equals(ZoneId.systemDefault())) {
                return date;
            } else {
                return date.withZoneSameInstant(ZoneId.systemDefault());
            }

        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("Failed to convert String to ZonedDateTime", e);
        }
    }


}
