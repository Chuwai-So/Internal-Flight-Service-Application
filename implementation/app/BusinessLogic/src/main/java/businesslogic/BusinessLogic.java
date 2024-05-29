package businesslogic;

import persistence.Persistence;

public interface BusinessLogic {
    Persistence getPersistence();

    AuthenticationManager getAuthenticationManager();

    ClientManager getClientManager();

    EmployeeManager getEmployeeManager();

    FlightManager getFlightManager();

    RouteManager getRouteManager();

    AirportManager getAirportManager();

    BookingManager getBookingManager();

    TicketManager getTicketManager();
    DashboardManager getDashboardManager();
    FinanceManager getFinanceManager();
}
