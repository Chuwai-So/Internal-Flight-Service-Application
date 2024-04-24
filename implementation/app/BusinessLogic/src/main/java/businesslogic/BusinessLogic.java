package businesslogic;

public interface BusinessLogic {

    ClientManager getClientManager();

    EmployeeManager getEmployeeManager();

    FlightManager getFlightManager();

    RouteManager getRouteManager();

    AirportManager getAirportManager();
}
