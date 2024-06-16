package businesslogic;

import datarecords.*;
import org.assertj.core.api.SoftAssertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import persistence.BookingService;
import persistence.EmployeeService;
import persistence.Persistence;
import persistence.PersistenceFactory;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;
import static org.junit.jupiter.api.Assertions.fail;
import static org.mockito.Mockito.*;

public class BookingManagerTest {

    BookingService bookingService;
    EmployeeService employeeService;
    BookingManager bookingManager;
    FinanceManager financeManager;
    Persistence persistence;
    BusinessLogic businessLogic;
    AuthenticationManager authenticationManager;

    //variables
    Airport A, B, D;
    Route route1, route2, route3;
    LocalDate date1, date2, date3;
    LocalTime clock1, clock2, clock3;
    Flight flight1, flight2, flight3;

    @BeforeEach
    void setUp() {
        businessLogic = mock(BusinessLogic.class);
        persistence = mock(Persistence.class);
        bookingService = mock(BookingService.class);
        employeeService = mock(EmployeeService.class);
        financeManager = mock(FinanceManager.class);
        authenticationManager = mock(AuthenticationManager.class);

        when(businessLogic.getPersistence()).thenReturn(persistence);
        when(persistence.getBookingService()).thenReturn(bookingService);
        when(businessLogic.getFinanceManager()).thenReturn(financeManager);
        when(businessLogic.getAuthenticationManager()).thenReturn(authenticationManager);
        when(persistence.getEmployeeService()).thenReturn(employeeService);
        persistence = PersistenceFactory.getFakeImplementation(null, null, null, employeeService, null, null, null, null, null, bookingService, null, null, null, null);

        bookingManager = new BookingManager(businessLogic);

        //variables
        A = new Airport("A", 34.0522, -118.2437); // Los Angeles coordinates
        B = new Airport("B", 40.7128, -74.0060);  // New York coordinates
        D = new Airport("D", 41.8781, -87.6298);  // Chicago coordinates

        route1 = new Route(1, A, B, null);
        route2 = new Route(2, A, D, null);
        route3 = new Route(3, D, B, null);

        date1 = LocalDate.of(2024, 4, 18);
        date2 = LocalDate.of(2024, 4, 19);
        date3 = LocalDate.of(2024, 4, 20);

        clock1 = LocalTime.of(0, 0, 0);
        clock2 = LocalTime.of(1, 0, 0);
        clock3 = LocalTime.of(2, 0, 0);

        flight1 = new Flight(1, ZonedDateTime.of(date1, clock1, ZoneId.systemDefault()), ZonedDateTime.of(date2, clock2, ZoneId.systemDefault()), route1, null);
        flight2 = new Flight(2, ZonedDateTime.of(date2, clock2, ZoneId.systemDefault()), ZonedDateTime.of(date3, clock3, ZoneId.systemDefault()), route2, null);
        flight3 = new Flight(3, ZonedDateTime.of(date3, clock3, ZoneId.systemDefault()), ZonedDateTime.of(date1, clock1, ZoneId.systemDefault()), route3, null);
    }

    @Test
    void testSaveBooking() throws PassengerAlreadyAddedException, NoPassengersSelectedException {
        Employee employee = new Employee(1, "John", "Doe", List.of(EmployeeRole.AGENT));
        Client customer = new Client(1, "Customer", "Customer", LocalDate.of(2000, 1, 1));
        ArrayList<Flight> flights = new ArrayList<Flight>();

        when(financeManager.getLatestPPK()).thenReturn(List.of(1.5, 10.0));
        when(authenticationManager.employee()).thenReturn(employee);

        Ticket passengerTicket = new Ticket(customer, false, List.of(new Extra(10, ExtraType.FOOD_VEGAN)));
        bookingManager.addPassengerToTrip(passengerTicket);
        ArrayList<Ticket> tripPassengers = new ArrayList<>();
        tripPassengers.add(passengerTicket);

        Booking result = bookingManager.saveBooking(flights, customer, 2.5);

        SoftAssertions.assertSoftly(softly -> {
            softly.assertThat(result).isNotNull();
            softly.assertThat(result.customer).isEqualTo(customer);
            softly.assertThat(result.passengers).contains(customer);
            softly.assertThat(result.employee).isEqualTo(employee);
            softly.assertThat(bookingManager.getTripPassengers()).isEqualTo(tripPassengers);
            verify(bookingService).insert(result);
        });
    }

    @Test
    void testSaveBookingThrowsPassengerAlreadyAddedException() throws PassengerAlreadyAddedException {
        Client customer = new Client(1, "Customer", "Customer", LocalDate.of(2000, 1, 1));
        bookingManager.addPassengerToTrip(new Ticket(customer, false, List.of(new Extra(10, ExtraType.FOOD_VEGAN))));

        assertThatCode(() -> bookingManager.addPassengerToTrip(new Ticket(customer, false, List.of(new Extra(10, ExtraType.FOOD_VEGAN)))))
                .isInstanceOf(PassengerAlreadyAddedException.class);
    }

    @Test
    void testSaveBookingThrowsNoPassengersSelectedException() {
        Employee employee = new Employee(1, "John", "Doe", List.of(EmployeeRole.AGENT));
        Client customer = new Client(1, "Customer", "Customer", LocalDate.of(2000, 1, 1));
        ArrayList<Flight> flights = new ArrayList<Flight>();

        when(financeManager.getLatestPPK()).thenReturn(List.of(1.5, 10.0));
        when(authenticationManager.employee()).thenReturn(employee);

        Flight flight = mock(Flight.class);
        Route route = mock(Route.class);
        when(route.getDistance()).thenReturn(100.0);
        when(flight.getRoute()).thenReturn(route);
        flights.add(flight);

        assertThatCode(() -> bookingManager.saveBooking(flights, customer, 0.0)).isInstanceOf(NoPassengersSelectedException.class);
    }

    @Test
    void testGetAll() {
        Employee employee = new Employee(1, "John", "Doe", List.of(EmployeeRole.AGENT));
        Client customer = new Client(1, "Customer", "Customer", LocalDate.of(2000, 1, 1));
        ArrayList<Ticket> tickets = new ArrayList<Ticket>();
        ArrayList<Flight> flights = new ArrayList<Flight>();
        DiscountIndividual discountIndividual = new DiscountIndividual(0);
        ArrayList<Client> passengers = new ArrayList<>();
        ZonedDateTime created = ZonedDateTime.now();

        Booking booking1 = new Booking(300, employee, tickets, flights, discountIndividual, passengers, customer, created);
        Booking booking2 = new Booking(300, employee, tickets, flights, discountIndividual, passengers, customer, created);

        List<Booking> bookings = List.of(booking1, booking2);

        when(bookingService.getAll()).thenReturn(bookings);

        List<Booking> result = bookingManager.getAll();

        SoftAssertions.assertSoftly(softly -> {
            softly.assertThat(result).isNotNull();
            softly.assertThat(result).containsExactlyInAnyOrderElementsOf(bookings);
        });
        when(bookingService.getAll()).thenThrow(new IllegalArgumentException());
        assertThat(bookingManager.getAll()).isNull();
    }

    @Test
    void testDeleteById() {
        assertThat(bookingManager.delete(1)).isTrue();
        when(bookingService.deleteById(anyInt())).thenThrow(new IllegalArgumentException("Error while deleting"));
        assertThat(bookingManager.delete(1)).isFalse();
    }

    @Test
    void testGetAndSetSelectedBooking() {
        assertThat(bookingManager.getSelectedBooking()).isNull();

        Employee employee = new Employee(1, "John", "Doe", List.of(EmployeeRole.AGENT));
        Client customer = new Client(1, "Customer", "Customer", LocalDate.of(2000, 1, 1));
        ArrayList<Ticket> tickets = new ArrayList<Ticket>();
        ArrayList<Flight> flights = new ArrayList<Flight>();
        DiscountIndividual discountIndividual = new DiscountIndividual(0);
        ArrayList<Client> passengers = new ArrayList<>();

        Booking booking1 = new Booking(300, employee, tickets, flights, discountIndividual, passengers, customer, null);

        bookingManager.setSelectedBooking(booking1);
        assertThat(bookingManager.getSelectedBooking()).isEqualTo(booking1);
    }

    @Test
    void testEditBooking() {
        when(bookingService.updateById(anyInt(), anyInt(), anyDouble(), anyDouble())).thenReturn(true);
        assertThat(bookingManager.editBooking(1, 1, 2.0, 22.2)).isTrue();
        when(bookingService.updateById(anyInt(), anyInt(), anyDouble(), anyDouble())).thenReturn(false);
        assertThat(bookingManager.editBooking(1, 1, 2.0, 22.2)).isFalse();
    }

    @Test
    void testValidateDiscount() {
        //assertThat(bookingManager.validateDiscount("00.2304")).isInstanceOf(IllegalArgumentException.class);
        //assertThrows(IllegalArgumentException.class, bookingManager.validateDiscount("00.1234"), "Please follow this format: \"00.00\"")
        try {
            bookingManager.validateDiscount("00.1234");
            fail("The discount should not be valid");
        } catch (IllegalArgumentException e) {
            assertThat(e.getMessage()).isEqualTo("Please follow this format: \"00.00\"");
        }
        try {
            bookingManager.validateDiscount("ew,bd");
            fail("The discount should not be valid");
        } catch (IllegalArgumentException e) {
            assertThat(e.getMessage()).isEqualTo("Please enter only numbers and one point (\"00.00\")");
        }
        try {
            assertThat(bookingManager.validateDiscount("12.13")).isTrue();
        } catch (IllegalArgumentException e) {
            fail("The discount should be valid.");
        }
        try {
            bookingManager.validateDiscount("25.01");
            fail("The discount should not be valid");
        } catch (IllegalArgumentException e) {
            assertThat(e.getMessage()).isEqualTo("The discount should not exceed 25.00%");
        }
        try {
            bookingManager.validateDiscount("00.");
            fail("The discount should not be valid");
        } catch (IllegalArgumentException e) {
            assertThat(e.getMessage()).isEqualTo("Check your discount again");
        }
    }

    @Test
    void testGetEmployeeName() throws EmployeeNotFoundException {
        List<Employee> employeeList = new ArrayList<>();

        employeeList.add(new Employee(1, "A", "B", List.of(EmployeeRole.AGENT)));
        employeeList.add(new Employee(2, "C", "D", List.of(EmployeeRole.AGENT)));

        when(businessLogic.getPersistence().getEmployeeService().getAll()).thenReturn(employeeList);

        bookingManager.clear();

        assertThat(bookingManager.getEmployeeName(1)).isEqualTo(employeeList.getFirst().firstname + " " + employeeList.getFirst().lastname);

        assertThatCode(() -> bookingManager.getEmployeeName(3)).isInstanceOf(EmployeeNotFoundException.class);

        bookingManager.clear();

        when(businessLogic.getPersistence().getEmployeeService().getAll()).thenReturn(List.of());

        assertThatCode(() -> bookingManager.getEmployeeName(1)).isInstanceOf(EmployeeNotFoundException.class);
    }

    @Test
    void testValidateEmployeeId() {
        try {
            assertThat(bookingManager.validateEmployeeId("1")).isTrue();
        } catch (IllegalArgumentException e) {
            fail("Input should be valid");
        }
        try {
            bookingManager.validateEmployeeId("A");
            fail("Input should not be valid");
        } catch (IllegalArgumentException e) {
            assertThat(e.getMessage()).isEqualTo("Please enter only digits");
        }
    }

    @Test
    void testPriceCalculation() throws PassengerAlreadyAddedException {
        ArrayList<Flight> flights = new ArrayList<>();

        flights.add(flight1);
        flights.add(flight2);
        flights.add(flight3);

        when(financeManager.getLatestPPK()).thenReturn(List.of(1.5, 10.0));

        Client customer = new Client(1, "Customer", "Customer", LocalDate.of(2000, 1, 1));
        bookingManager.addPassengerToTrip(new Ticket(customer, false, List.of(new Extra(10, ExtraType.FOOD_VEGAN))));

        double distance1 = route1.getDistance();
        double distance2 = route2.getDistance();
        double distance3 = route3.getDistance();

        double expectedPrice = Math.round((distance1 * 1.5 + distance2 * 1.5 + distance3 * 1.5) * 100.00) / 100.00 + 10;
        double priceCalc = bookingManager.calculatePrice(flights, 0, null, null);

        assertThat(priceCalc).isEqualTo(expectedPrice);
    }

    @Test
    void testConvertionToDecimal() {
        assertThat(bookingManager.convertToTwoDecimal(2.2222)).isEqualTo(2.22);
        assertThat(bookingManager.convertToTwoDecimal(8.88888)).isEqualTo(8.88);
    }

    @Test
    void testCalculateNewPrice() {

        Employee employee = new Employee(1, "John", "Doe", List.of(EmployeeRole.AGENT));
        Client customer = new Client(1, "Customer", "Customer", LocalDate.of(2000, 1, 1));
        ArrayList<Ticket> tickets = new ArrayList<Ticket>();
        ArrayList<Flight> flights = new ArrayList<Flight>();
        DiscountIndividual discountIndividual = new DiscountIndividual(0);
        ArrayList<Client> passengers = new ArrayList<>();

        Booking booking1 = new Booking(300, employee, tickets, flights, discountIndividual, passengers, customer, null);

        assertThat(bookingManager.calculateNewPrice(booking1, 10.0)).isEqualTo("270.0");
    }

    @Test
    void testSaveBookingWithIllegalDiscountValue() {
        Employee employee = new Employee(1, "John", "Doe", List.of(EmployeeRole.AGENT));
        Client customer = new Client(1, "Customer", "Customer", LocalDate.of(2000, 1, 1));
        ArrayList<Flight> flights = new ArrayList<Flight>();

        when(financeManager.getLatestPPK()).thenReturn(List.of(1.5, 10.0));
        when(authenticationManager.employee()).thenReturn(employee);

        SoftAssertions.assertSoftly(softly -> {
            softly.assertThatCode(() -> bookingManager.saveBooking(flights, customer, -30))
                    .isInstanceOf(IllegalArgumentException.class).hasMessage("Invalid discount input!");
            softly.assertThatCode(() -> bookingManager.saveBooking(flights, customer, Double.valueOf("ff")))
                    .isInstanceOf(IllegalArgumentException.class);
        });

    }

    @Test
    void testSaveBookingWithTimedGlobalDiscount() throws NoPassengersSelectedException, PassengerAlreadyAddedException {
        Employee employee = new Employee(1, "John", "Doe", List.of(EmployeeRole.AGENT));
        Client customer = new Client(1, "Customer", "Customer", LocalDate.of(2000, 1, 1));
        ArrayList<Flight> flights = new ArrayList<Flight>();
        ArrayList<DiscountTimed> discountTimedList = new ArrayList<>();
        ArrayList<DiscountGlobal> discountGlobalList = new ArrayList<>();

        DiscountTimed discountTimed = new DiscountTimed(5, 5, DiscountTimedTimeframe.BEFORE, 1);
        DiscountGlobal discountGlobal = new DiscountGlobal(5, LocalDate.of(2024, 1, 1), LocalDate.of(2025, 1, 1), 1);
        discountTimedList.add(discountTimed);
        discountGlobalList.add(discountGlobal);

        when(financeManager.getLatestPPK()).thenReturn(List.of(1.5, 10.0));
        when(authenticationManager.employee()).thenReturn(employee);
        when(businessLogic.getFinanceManager().getCurrentTimedDiscounts()).thenReturn(discountTimedList);
        when(businessLogic.getFinanceManager().getCurrentGlobalDiscounts()).thenReturn(discountGlobalList);

        bookingManager.addPassengerToTrip(new Ticket(customer, false, List.of(new Extra(10, ExtraType.FOOD_VEGAN))));

        Booking result = bookingManager.saveBooking(flights, customer, 0);

        double expected = 10 * (1 - discountTimed.delta / 100) * (1 - discountGlobal.percentage / 100);
        assertThat(result.getPrice()).isEqualTo(Math.round(expected * 100.00) / 100.00);
    }

    @Test
    void testGetSelectedExtras() {
        List<Extra> extras = bookingManager.getSelectedExtras(false, false, false, true, false);
        assertThat(extras.getFirst().getType()).isEqualTo(ExtraType.LEGROOM);
    }

    @Test
    void testGetPassengersAsString() throws PassengerAlreadyAddedException {
        Employee employee = new Employee(1, "John", "Doe", List.of(EmployeeRole.AGENT));
        Client customer = new Client(1, "John", "Customer", LocalDate.of(2000, 1, 1));
        Client passenger = new Client(2, "Alex", "Passenger", LocalDate.of(2000, 1, 1));

        ArrayList<Flight> flights = new ArrayList<Flight>();

        when(financeManager.getLatestPPK()).thenReturn(List.of(1.5, 10.0));
        when(authenticationManager.employee()).thenReturn(employee);

        Ticket passengerTicket = new Ticket(customer, false, List.of(new Extra(10, ExtraType.FOOD_VEGAN)));
        Ticket passengerAlexTicket = new Ticket(passenger, false, List.of(new Extra(10, ExtraType.FOOD_VEGAN)));

        bookingManager.addPassengerToTrip(passengerTicket);
        bookingManager.addPassengerToTrip(passengerAlexTicket);

        assertThat(bookingManager.getTripPassengersAsString()).isEqualTo("John Customer, Alex Passenger");

    }

    @Test
    void testGetterSetterFlightPlan() {
        FlightPlan flightPlan = new FlightPlan(flight1);
        bookingManager.setSelectedFLightPlan(flightPlan);

        FlightPlan retrievedFlightPlan = bookingManager.getSelectedFLightPlan();

        assertThat(retrievedFlightPlan).isEqualTo(flightPlan);
    }

    @Test
    void testSaveBookingWithIllegalDiscount() throws NoPassengersSelectedException, PassengerAlreadyAddedException {
        Employee employee = new Employee(1, "John", "Doe", List.of(EmployeeRole.AGENT));
        Client customer = new Client(1, "Customer", "Customer", LocalDate.of(2000, 1, 1));
        ArrayList<Flight> flights = new ArrayList<Flight>();

        when(financeManager.getLatestPPK()).thenReturn(List.of(1.5, 10.0));
        when(authenticationManager.employee()).thenReturn(employee);

        bookingManager.addPassengerToTrip(new Ticket(customer, false, List.of(new Extra(10, ExtraType.FOOD_VEGAN))));

        assertThatCode(() -> bookingManager.saveBooking(flights, customer, 120)).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void testClearPassenger() throws PassengerAlreadyAddedException {
        Employee employee = new Employee(1, "John", "Doe", List.of(EmployeeRole.AGENT));
        Client customer = new Client(1, "Customer", "Customer", LocalDate.of(2000, 1, 1));
        ArrayList<Flight> flights = new ArrayList<Flight>();

        when(financeManager.getLatestPPK()).thenReturn(List.of(1.5, 10.0));
        when(authenticationManager.employee()).thenReturn(employee);

        bookingManager.addPassengerToTrip(new Ticket(customer, false, List.of(new Extra(10, ExtraType.FOOD_VEGAN))));
        bookingManager.clearPassengers();

        assertThat(bookingManager.getTripPassengers()).isEmpty();
    }
    
}