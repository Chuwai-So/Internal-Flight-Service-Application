package businesslogic;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import persistence.Persistence;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.mockito.Mockito.mock;

class BusinessLogicFactoryTest {
    Persistence persistence;
    AuthenticationManager authenticationManager;
    ClientManager clientManager;
    EmployeeManager employeeManager;
    RouteManager routeManager;
    FlightManager flightManager;
    AirportManager airportManager;
    BookingManager bookingManager;
    TicketManager ticketManager;
    FinanceManager financeManager;
    DashboardManager dashboardManager;

    @BeforeEach
    void setUp() {
        persistence = mock(Persistence.class);
        authenticationManager = mock(AuthenticationManager.class);
        clientManager = mock(ClientManager.class);
        employeeManager = mock(EmployeeManager.class);
        routeManager = mock(RouteManager.class);
        flightManager = mock(FlightManager.class);
        airportManager = mock(AirportManager.class);
        bookingManager = mock(BookingManager.class);
        ticketManager = mock(TicketManager.class);
        financeManager = mock(FinanceManager.class);
        dashboardManager = mock(DashboardManager.class);
    }

    @Test
    void getFakeImplementation() {
        BusinessLogic businessLogic = BusinessLogicFactory.getFakeImplementation(persistence, authenticationManager, clientManager, employeeManager, routeManager, flightManager, airportManager, dashboardManager, financeManager, bookingManager, ticketManager);
        assertThat(businessLogic).isNotNull();
        assertThat(businessLogic.getPersistence()).isSameAs(persistence);
        assertThat(businessLogic.getAuthenticationManager()).isSameAs(authenticationManager);
        assertThat(businessLogic.getClientManager()).isSameAs(clientManager);
        assertThat(businessLogic.getEmployeeManager()).isSameAs(employeeManager);
        assertThat(businessLogic.getRouteManager()).isSameAs(routeManager);
        assertThat(businessLogic.getFlightManager()).isSameAs(flightManager);
        assertThat(businessLogic.getAirportManager()).isSameAs(airportManager);
        assertThat(businessLogic.getDashboardManager()).isSameAs(dashboardManager);
        assertThat(businessLogic.getFinanceManager()).isSameAs(financeManager);
        assertThat(businessLogic.getBookingManager()).isSameAs(bookingManager);
        assertThat(businessLogic.getTicketManager()).isSameAs(ticketManager);
    }
}