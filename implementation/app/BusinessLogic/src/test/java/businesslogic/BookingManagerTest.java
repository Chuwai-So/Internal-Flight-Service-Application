package businesslogic;

import datarecords.*;
import org.assertj.core.api.SoftAssertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import persistence.*;
import java.time.LocalDate;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.List;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class BookingManagerTest {

    BookingService bookingService;
    BookingManager bookingManager;

    Persistence persistence;
    BusinessLogic businessLogic;

    @BeforeEach
    void setUp() {
        businessLogic = mock(BusinessLogic.class);
        persistence = mock(Persistence.class);
        bookingService = mock(BookingService.class);

        when(businessLogic.getPersistence()).thenReturn(persistence);
        when(persistence.getBookingService()).thenReturn(bookingService);

        bookingManager = new BookingManager(businessLogic);
    }

    @Test
    void testInsert() {
        Employee employee = new Employee(1, "John", "Doe", List.of(EmployeeRole.AGENT));
        Client customer = new Client(1, "Customer", "Customer", LocalDate.of(2000,1,1));
        ArrayList<Ticket> tickets = new ArrayList<Ticket>();
        ArrayList<Flight> flights = new ArrayList<Flight>();
        DiscountIndividual discountIndividual = new DiscountIndividual(0);
        ArrayList<Client> passengers = new ArrayList<>();
        ZonedDateTime created = ZonedDateTime.now();

        Booking booking = new Booking(300, employee, tickets, flights, discountIndividual, passengers, customer, created);

        when(bookingService.insert(booking)).thenReturn(booking);

        Booking result = bookingService.insert(booking);

        SoftAssertions.assertSoftly(softly -> {
            softly.assertThat(result).isNotNull();
            softly.assertThat(bookingService.getAll().contains(result));
        });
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

}
