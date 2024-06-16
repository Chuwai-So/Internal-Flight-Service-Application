package businesslogic;

import datarecords.Employee;
import datarecords.EmployeeRole;
import org.assertj.core.util.Lists;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import persistence.*;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;
import static org.mockito.Mockito.*;

class EmployeeManagerTest {
    AircraftService aircraftService;
    AirlineService airlineService;
    AirportService airportService;
    AuthenticationService authenticationService;
    FinanceManagerService financeManagerService;
    BookingService bookingService;
    ClientService clientService;
    DatabaseProvider databaseProvider;
    EmployeeService employeeService;
    FlightService flightService;
    RouteService routeService;
    TicketService ticketService;
    FlightPriceService flightPriceService;
    ExtraService extraService;
    BookingManager bookingManager;
    TicketManager ticketManager;
    FinanceManager financeManager;
    DashboardManager dashboardManager;

    Persistence persistence;
    BusinessLogic businessLogic;

    List<Employee> sampleEmployees = Lists.newArrayList(List.of(
            new Employee(1, "John", "Doe", List.of(EmployeeRole.AGENT)),
            new Employee(2, "Jane", "Doe", List.of(EmployeeRole.SALES)),
            new Employee(3, "John", "Smith", List.of(EmployeeRole.MANAGER)),
            new Employee(4, "Jane", "Smith", List.of(EmployeeRole.ADMIN))
    ));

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
        bookingManager = mock(BookingManager.class);
        ticketManager = mock(TicketManager.class);
        financeManager = mock(FinanceManager.class);
        dashboardManager = mock(DashboardManager.class);
        financeManagerService = mock(FinanceManagerService.class);

        persistence = PersistenceFactory.getFakeImplementation(databaseProvider, authenticationService, clientService, employeeService, airportService, airlineService, aircraftService, flightService, routeService, bookingService, ticketService, flightPriceService, extraService, financeManagerService);

        businessLogic = BusinessLogicFactory.getImplementation(persistence);
    }

    @Test
    void refresh() {
        verify(employeeService, times(1)).getAll();
        businessLogic.getEmployeeManager().refresh();
        verify(employeeService, times(2)).getAll();
    }

    @Test
    void employees() {
        doReturn(Lists.newArrayList(List.of())).when(employeeService).getAll();
        businessLogic.getEmployeeManager().refresh();
        assertThat(businessLogic.getEmployeeManager().employees()).isEqualTo(Lists.newArrayList(List.of()));

        doReturn(sampleEmployees).when(employeeService).getAll();
        businessLogic.getEmployeeManager().refresh();
        assertThat(businessLogic.getEmployeeManager().employees()).isEqualTo(sampleEmployees);
    }

    @Test
    void filter() {
        doReturn(sampleEmployees).when(employeeService).getAll();
        businessLogic.getEmployeeManager().refresh();
        assertThat(businessLogic.getEmployeeManager().employees()).isEqualTo(sampleEmployees);
        assertThat(businessLogic.getEmployeeManager().filter("John")).isEqualTo(List.of(sampleEmployees.get(0), sampleEmployees.get(2)));
        assertThat(businessLogic.getEmployeeManager().filter("Doe")).isEqualTo(List.of(sampleEmployees.get(0), sampleEmployees.get(1)));
        assertThat(businessLogic.getEmployeeManager().filter("3")).isEqualTo(List.of(sampleEmployees.get(2)));
    }

    @Test
    void insert() {
        doReturn(sampleEmployees).when(employeeService).getAll();
        businessLogic.getEmployeeManager().refresh();
        assertThat(businessLogic.getEmployeeManager().employees()).isEqualTo(sampleEmployees);

        Employee employee = new Employee(null, "Max", "Doe", List.of(EmployeeRole.AGENT));
        Employee employeeInserted = new Employee(0, "Max", "Doe", List.of(EmployeeRole.AGENT));

        doReturn(employeeInserted).when(employeeService).insert(employee, "passw0rd");
        businessLogic.getEmployeeManager().insert(employee, "passw0rd");
        verify(employeeService, times(1)).insert(employee, "passw0rd");

        assertThat(businessLogic.getEmployeeManager().employees().size()).isEqualTo(5);
        assertThat(businessLogic.getEmployeeManager().employees().contains(employeeInserted)).isTrue();
    }

    @Test
    void insertValidation() {
        assertThatCode(() -> businessLogic.getEmployeeManager().insert(null, "123456abc")).isInstanceOf(IllegalArgumentException.class);
        assertThatCode(() -> businessLogic.getEmployeeManager().insert(new Employee(null, null, "Doe", List.of(EmployeeRole.AGENT)), "123456abc")).isInstanceOf(IllegalArgumentException.class);
        assertThatCode(() -> businessLogic.getEmployeeManager().insert(new Employee(null, "?", "Doe", List.of(EmployeeRole.AGENT)), "123456abc")).isInstanceOf(IllegalArgumentException.class);
        assertThatCode(() -> businessLogic.getEmployeeManager().insert(new Employee(null, "", "Doe", List.of(EmployeeRole.AGENT)), "123456abc")).isInstanceOf(IllegalArgumentException.class);
        assertThatCode(() -> businessLogic.getEmployeeManager().insert(new Employee(null, "John", null, List.of(EmployeeRole.AGENT)), "123456abc")).isInstanceOf(IllegalArgumentException.class);
        assertThatCode(() -> businessLogic.getEmployeeManager().insert(new Employee(null, "John", "?", List.of(EmployeeRole.AGENT)), "123456abc")).isInstanceOf(IllegalArgumentException.class);
        assertThatCode(() -> businessLogic.getEmployeeManager().insert(new Employee(null, "John", "", List.of(EmployeeRole.AGENT)), "123456abc")).isInstanceOf(IllegalArgumentException.class);
        assertThatCode(() -> businessLogic.getEmployeeManager().insert(new Employee(null, "John", "Doe", null), "123456abc")).isInstanceOf(IllegalArgumentException.class);
        assertThatCode(() -> businessLogic.getEmployeeManager().insert(new Employee(null, "John", "Doe", List.of()), "123456abc")).isInstanceOf(IllegalArgumentException.class);
        assertThatCode(() -> businessLogic.getEmployeeManager().insert(new Employee(null, "John", "Doe", List.of(EmployeeRole.AGENT)), null)).isInstanceOf(IllegalArgumentException.class);
        assertThatCode(() -> businessLogic.getEmployeeManager().insert(new Employee(null, "John", "Doe", List.of(EmployeeRole.AGENT)), "")).isInstanceOf(IllegalArgumentException.class);
        assertThatCode(() -> businessLogic.getEmployeeManager().insert(new Employee(null, "John", "Doe", List.of(EmployeeRole.AGENT)), "123456")).isInstanceOf(IllegalArgumentException.class);
        assertThatCode(() -> businessLogic.getEmployeeManager().insert(new Employee(null, "John", "Doe", List.of(EmployeeRole.AGENT)), "123456789")).isInstanceOf(IllegalArgumentException.class);
        assertThatCode(() -> businessLogic.getEmployeeManager().insert(new Employee(null, "John", "Doe", List.of(EmployeeRole.AGENT)), "123456abc")).doesNotThrowAnyException();
    }

    @Test
    void updateValidation() {
        assertThatCode(() -> businessLogic.getEmployeeManager().update(null, "123456abc")).isInstanceOf(IllegalArgumentException.class);
        assertThatCode(() -> businessLogic.getEmployeeManager().update(new Employee(null, "John", "Doe", List.of(EmployeeRole.AGENT)), "123456abc")).isInstanceOf(IllegalArgumentException.class);
        assertThatCode(() -> businessLogic.getEmployeeManager().update(new Employee(1, null, "Doe", List.of(EmployeeRole.AGENT)), "123456abc")).isInstanceOf(IllegalArgumentException.class);
        assertThatCode(() -> businessLogic.getEmployeeManager().update(new Employee(1, "?", "Doe", List.of(EmployeeRole.AGENT)), "123456abc")).isInstanceOf(IllegalArgumentException.class);
        assertThatCode(() -> businessLogic.getEmployeeManager().update(new Employee(1, "", "Doe", List.of(EmployeeRole.AGENT)), "123456abc")).isInstanceOf(IllegalArgumentException.class);
        assertThatCode(() -> businessLogic.getEmployeeManager().update(new Employee(1, "John", null, List.of(EmployeeRole.AGENT)), "123456abc")).isInstanceOf(IllegalArgumentException.class);
        assertThatCode(() -> businessLogic.getEmployeeManager().update(new Employee(1, "John", "?", List.of(EmployeeRole.AGENT)), "123456abc")).isInstanceOf(IllegalArgumentException.class);
        assertThatCode(() -> businessLogic.getEmployeeManager().update(new Employee(1, "John", "", List.of(EmployeeRole.AGENT)), "123456abc")).isInstanceOf(IllegalArgumentException.class);
        assertThatCode(() -> businessLogic.getEmployeeManager().update(new Employee(1, "John", "Doe", null), "123456abc")).isInstanceOf(IllegalArgumentException.class);
        assertThatCode(() -> businessLogic.getEmployeeManager().update(new Employee(1, "John", "Doe", List.of()), "123456abc")).isInstanceOf(IllegalArgumentException.class);
        assertThatCode(() -> businessLogic.getEmployeeManager().update(new Employee(1, "John", "Doe", List.of(EmployeeRole.AGENT)), null)).doesNotThrowAnyException();
        assertThatCode(() -> businessLogic.getEmployeeManager().update(new Employee(1, "John", "Doe", List.of(EmployeeRole.AGENT)), "")).doesNotThrowAnyException();
        assertThatCode(() -> businessLogic.getEmployeeManager().update(new Employee(1, "John", "Doe", List.of(EmployeeRole.AGENT)), "123456")).isInstanceOf(IllegalArgumentException.class);
        assertThatCode(() -> businessLogic.getEmployeeManager().update(new Employee(1, "John", "Doe", List.of(EmployeeRole.AGENT)), "123456789")).isInstanceOf(IllegalArgumentException.class);
        assertThatCode(() -> businessLogic.getEmployeeManager().update(new Employee(1, "John", "Doe", List.of(EmployeeRole.AGENT)), "123456abc")).doesNotThrowAnyException();
    }

    @Test
    void update() {
        doReturn(sampleEmployees).when(employeeService).getAll();
        businessLogic.getEmployeeManager().refresh();
        assertThat(businessLogic.getEmployeeManager().employees()).isEqualTo(sampleEmployees);

        Employee employee = new Employee(2, "Jane", "Doe", List.of(EmployeeRole.SALES, EmployeeRole.ADMIN));

        businessLogic.getEmployeeManager().update(employee, "passw0rd");
        verify(employeeService, times(1)).updateById(employee, "passw0rd");

        assertThat(businessLogic.getEmployeeManager().employees().size()).isEqualTo(4);
        assertThat(businessLogic.getEmployeeManager().employees().contains(employee)).isTrue();
    }

    @Test
    void delete() {
        doReturn(sampleEmployees).when(employeeService).getAll();
        businessLogic.getEmployeeManager().refresh();
        assertThat(businessLogic.getEmployeeManager().employees()).isEqualTo(sampleEmployees);

        Employee employee = sampleEmployees.get(1);

        businessLogic.getEmployeeManager().delete(employee.id);
        verify(employeeService, times(1)).deleteById(employee.id);

        assertThat(businessLogic.getEmployeeManager().employees().size()).isEqualTo(3);
        assertThat(businessLogic.getEmployeeManager().employees().contains(employee)).isFalse();
    }
}