package businesslogic;

import datarecords.Employee;
import datarecords.EmployeeRole;
import datarecords.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import persistence.*;

import java.util.List;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.mockito.Mockito.*;

class AuthenticationManagerTest {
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
    FinanceManagerService financeManagerService;
    ExtraService extraService;
    BookingManager bookingManager;
    TicketManager ticketManager;
    FinanceManager financeManager;
    DashboardManager dashboardManager;

    Persistence persistence;
    BusinessLogic businessLogic;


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
    void login() {
        businessLogic.getAuthenticationManager().login(new User(1, "password"));

        verify(authenticationService).login(new User(1, "password"));
    }

    @Test
    void logout() {
        businessLogic.getAuthenticationManager().logout();

        verify(authenticationService).logout();
    }

    @Test
    void user() {
        doReturn(new User(1, "password")).when(authenticationService).user();

        User user = businessLogic.getAuthenticationManager().user();

        verify(authenticationService).user();
        assertThat(user.employee).isEqualTo(1);
        assertThat(user.password).isEqualTo("password");
    }

    @Test
    void employee() {
        assertThat(businessLogic.getAuthenticationManager().employee()).isNull();

        doReturn(new User(1, "password")).when(authenticationService).user();
        doReturn(new Employee(1, "John", "Doe", List.of(EmployeeRole.ADMIN))).when(employeeService).getById(1);

        Employee employee = businessLogic.getAuthenticationManager().employee();

        verify(authenticationService, times(2)).user();
        verify(employeeService).getById(1);
        assertThat(employee.id).isEqualTo(1);
        assertThat(employee.firstname).isEqualTo("John");
        assertThat(employee.lastname).isEqualTo("Doe");
        assertThat(employee.roles).isEqualTo(List.of(EmployeeRole.ADMIN));
    }

    @Test
    void loggedIn() {
        doReturn(null).when(authenticationService).user();
        assertThat(businessLogic.getAuthenticationManager().loggedIn()).isFalse();

        doReturn(new User(1, "password")).when(authenticationService).user();
        assertThat(businessLogic.getAuthenticationManager().loggedIn()).isTrue();

        verify(authenticationService, times(2)).user();
    }
}