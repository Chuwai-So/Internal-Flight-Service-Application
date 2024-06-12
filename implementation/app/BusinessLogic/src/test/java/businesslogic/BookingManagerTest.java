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
import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyDouble;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class BookingManagerTest {

    BookingService bookingService;
    EmployeeService employeeService;
    BookingManager bookingManager;

    Persistence persistence;
    BusinessLogic businessLogic;

    @BeforeEach
    void setUp() {
        businessLogic = mock(BusinessLogic.class);
        persistence = mock(Persistence.class);
        bookingService = mock(BookingService.class);
        employeeService = mock(EmployeeService.class);

        when(businessLogic.getPersistence()).thenReturn(persistence);
        when(persistence.getBookingService()).thenReturn(bookingService);
        when(persistence.getEmployeeService()).thenReturn(employeeService);
        persistence = PersistenceFactory.getFakeImplementation(null, null, null, employeeService, null, null, null, null, null, bookingService, null, null, null);
        bookingManager = new BookingManager(businessLogic);
    }

    @Test
    void testInsert() {
        Employee employee = new Employee(1, "John", "Doe", List.of(EmployeeRole.AGENT));
        Client customer = new Client(1, "Customer", "Customer", LocalDate.of(2000, 1, 1));
        ArrayList<Ticket> tickets = new ArrayList<Ticket>();
        ArrayList<Flight> flights = new ArrayList<Flight>();
        DiscountIndividual discountIndividual = new DiscountIndividual(0);
        ArrayList<Client> passengers = new ArrayList<>();

        Booking booking = new Booking(300.0, employee, tickets, flights, discountIndividual, passengers, customer, null);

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
        Client customer = new Client(1, "Customer", "Customer", LocalDate.of(2000, 1, 1));
        ArrayList<Ticket> tickets = new ArrayList<Ticket>();
        ArrayList<Flight> flights = new ArrayList<Flight>();
        DiscountIndividual discountIndividual = new DiscountIndividual(0);
        ArrayList<Client> passengers = new ArrayList<>();

        Booking booking1 = new Booking(300, employee, tickets, flights, discountIndividual, passengers, customer, null);
        Booking booking2 = new Booking(300, employee, tickets, flights, discountIndividual, passengers, customer, null);

        List<Booking> bookings = List.of(booking1, booking2);

        when(bookingService.getAll()).thenReturn(bookings);

        List<Booking> result = bookingManager.getAll();

        SoftAssertions.assertSoftly(softly -> {
            softly.assertThat(result).isNotNull();
            softly.assertThat(result).containsExactlyInAnyOrderElementsOf(bookings);
        });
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
    void testStoreAllEmployees() {
        List<Employee> employeeList = new ArrayList<>();

        employeeList.add(new Employee(1, "E", "A", List.of(EmployeeRole.AGENT)));
        employeeList.add(new Employee(2, "B", "B", List.of(EmployeeRole.AGENT)));
        when(businessLogic.getPersistence().getEmployeeService().getAll()).thenReturn(employeeList);
        bookingManager.storeAllEmployees();
        //fail("'allEmployee' is a private field :*");
        assertThat(bookingManager.allEmployee).containsExactlyInAnyOrder(employeeList);

    }

    @Test
    void testGetEmployeeName() {
        List<Employee> employeeList = new ArrayList<>();

        employeeList.add(new Employee(1, "A", "B", List.of(EmployeeRole.AGENT)));
        employeeList.add(new Employee(2, "C", "D", List.of(EmployeeRole.AGENT)));
        when(businessLogic.getPersistence().getEmployeeService().getAll()).thenReturn(employeeList);
        bookingManager.storeAllEmployees();

        try {
            assertThat(bookingManager.getEmployeeName(1)).isEqualTo(employeeList.get(0).firstname + " " + employeeList.get(0).lastname);
        } catch (EmployeeNotFoundException e) {
            fail("Employee exists, but not found");
        }

        assertThatCode(() -> bookingManager.getEmployeeName(3)).isInstanceOf(EmployeeNotFoundException.class);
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
}