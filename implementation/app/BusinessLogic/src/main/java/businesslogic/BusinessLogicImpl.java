package businesslogic;

import persistence.Persistence;

class BusinessLogicImpl implements BusinessLogic {

    final Persistence persistence;
    final ClientManager clientManager;
    final EmployeeManager employeeManager;
    final RouteManager routeManager;
    final FlightManager flightManager;
    final AirportManager airportManager;

    BusinessLogicImpl(Persistence persistence) {
        this.persistence = persistence;
        this.clientManager = new ClientManager(persistence.getClientService());
        this.employeeManager = new EmployeeManager(persistence.getEmployeeService());
        this.routeManager = new RouteManager(this, persistence.getRouteService());
        this.flightManager = new FlightManager(this, persistence.getFlightService());
        this.airportManager = new AirportManager(this, persistence.getAirportService());
    }

    BusinessLogicImpl(Persistence persistence, ClientManager clientManager, EmployeeManager employeeManager, RouteManager routeManager, FlightManager flightManager, AirportManager airportManager) {
        this.persistence = persistence;
        this.clientManager = clientManager;
        this.employeeManager = employeeManager;
        this.routeManager = routeManager;
        this.flightManager = flightManager;
        this.airportManager = airportManager;
    }

    @Override
    public ClientManager getClientManager() {
        return clientManager;
    }

    @Override
    public EmployeeManager getEmployeeManager() {
        return employeeManager;
    }

    @Override
    public RouteManager getRouteManager() {
        return routeManager;
    }

    public FlightManager getFlightManager() {
        return flightManager;
    }

    public AirportManager getAirportManager() {

        return airportManager;

    }
}
