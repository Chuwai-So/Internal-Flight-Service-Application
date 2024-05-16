package businesslogic;

import datarecords.Employee;
import datarecords.EmployeeRole;
import org.assertj.core.util.Lists;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import persistence.*;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

class EmployeeManagerTest {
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

    Persistence persistence;
    BusinessLogic businessLogic;

    static List<Employee> sampleEmployees = Lists.newArrayList(List.of(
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

        persistence = PersistenceFactory.getFakeImplementation(databaseProvider, authenticationService, clientService, employeeService, airportService, airlineService, aircraftService, flightService, routeService, bookingService);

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
    }

    @Test
    void insert() {
        doReturn(sampleEmployees).when(employeeService).getAll();
        businessLogic.getEmployeeManager().refresh();
        assertThat(businessLogic.getEmployeeManager().employees()).isEqualTo(sampleEmployees);

        Employee employee = new Employee(null, "Max", "Doe", List.of(EmployeeRole.AGENT));
        Employee employeeInserted = new Employee(0, "Max", "Doe", List.of(EmployeeRole.AGENT));

        doReturn(employeeInserted).when(employeeService).insert(employee, "password");
        businessLogic.getEmployeeManager().insert(employee, "password");
        verify(employeeService, times(1)).insert(employee, "password");

        assertThat(businessLogic.getEmployeeManager().employees().size()).isEqualTo(5);
        assertThat(businessLogic.getEmployeeManager().employees().contains(employeeInserted)).isTrue();
    }

    @Test
    void update() {
        doReturn(sampleEmployees).when(employeeService).getAll();
        businessLogic.getEmployeeManager().refresh();
        assertThat(businessLogic.getEmployeeManager().employees()).isEqualTo(sampleEmployees);

        Employee employee = new Employee(2, "Jane", "Doe", List.of(EmployeeRole.SALES, EmployeeRole.ADMIN));

        businessLogic.getEmployeeManager().update(employee, "password");
        verify(employeeService, times(1)).updateById(employee, "password");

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