package businesslogic;

import datarecords.*;
import org.assertj.core.api.SoftAssertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import persistence.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;
import static org.mockito.Mockito.*;

public class BookingManagerTest {

    BookingService bookingService;
    BookingManager bookingManager;
    FinanceManager financeManager;
    Persistence persistence;
    BusinessLogic businessLogic;
    AuthenticationManager authenticationManager;

    //variables
    Airport A,B,D;
    Route route1, route2, route3;
    LocalDate date1, date2, date3;
    LocalTime clock1, clock2, clock3;
    Flight flight1, flight2, flight3;

    @BeforeEach
    void setUp() {
        businessLogic = mock(BusinessLogic.class);
        persistence = mock(Persistence.class);
        bookingService = mock(BookingService.class);
        financeManager = mock(FinanceManager.class);
        authenticationManager = mock(AuthenticationManager.class);

        when(businessLogic.getPersistence()).thenReturn(persistence);
        when(persistence.getBookingService()).thenReturn(bookingService);
        when(businessLogic.getFinanceManager()).thenReturn(financeManager);
        when(businessLogic.getAuthenticationManager()).thenReturn(authenticationManager);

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
        Client customer = new Client(1, "Customer", "Customer", LocalDate.of(2000,1,1));
        ArrayList<Flight> flights = new ArrayList<Flight>();

        when(financeManager.getLatestPPK()).thenReturn(List.of(1.5, 10.0));
        when(authenticationManager.employee()).thenReturn(employee);

        bookingManager.addPassengerToTrip(new Ticket(customer, false, List.of(new Extra(10, ExtraType.FOOD_VEGAN))));

        Booking result = bookingManager.saveBooking(flights, customer, 0.0);

        SoftAssertions.assertSoftly(softly -> {
            softly.assertThat(result).isNotNull();
            softly.assertThat(result.customer).isEqualTo(customer);
            softly.assertThat(result.passengers).contains(customer);
            softly.assertThat(result.employee).isEqualTo(employee);
            verify(bookingService).insert(result);
        });
    }

    @Test
    void testSaveBookingThrowsPassengerAlreadyAddedException() throws PassengerAlreadyAddedException {
        Client customer = new Client(1, "Customer", "Customer", LocalDate.of(2000,1,1));
        bookingManager.addPassengerToTrip(new Ticket(customer, false, List.of(new Extra(10, ExtraType.FOOD_VEGAN))));

        assertThatCode(() -> bookingManager.addPassengerToTrip(new Ticket(customer, false, List.of(new Extra(10, ExtraType.FOOD_VEGAN)))))
                .isInstanceOf(PassengerAlreadyAddedException.class);
    }

    @Test
    void testSaveBookingThrowsNoPassengersSelectedException() {
        Employee employee = new Employee(1, "John", "Doe", List.of(EmployeeRole.AGENT));
        Client customer = new Client(1, "Customer", "Customer", LocalDate.of(2000,1,1));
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
        Client customer = new Client(1, "Customer", "Customer", LocalDate.of(2000,1,1));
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
    }

    @Test
    void testPriceCalculation() throws PassengerAlreadyAddedException {
        ArrayList<Flight> flights = new ArrayList<>();

        flights.add(flight1);
        flights.add(flight2);
        flights.add(flight3);

        when(financeManager.getLatestPPK()).thenReturn(List.of(1.5, 10.0));

        Client customer = new Client(1, "Customer", "Customer", LocalDate.of(2000,1,1));
        bookingManager.addPassengerToTrip(new Ticket(customer, false, List.of(new Extra(10, ExtraType.FOOD_VEGAN))));

        double distance1 = route1.getDistance();
        double distance2 = route2.getDistance();
        double distance3 = route3.getDistance();

        double expectedPrice = Math.round((distance1 * 1.5 + distance2 * 1.5 + distance3 * 1.5) * 100.00) / 100.00 + 10;
        double priceCalc = bookingManager.calculatePrice(flights, 0, null, null);

        assertThat(priceCalc).isEqualTo(expectedPrice);
    }

}
