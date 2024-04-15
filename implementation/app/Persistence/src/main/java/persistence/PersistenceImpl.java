package persistence;

class PersistenceImpl implements Persistence {
    private final ClientService clientService = new ClientServiceImpl();
    private final EmployeeService employeeService = new EmployeeServiceImpl();
    private final AirportService airportService = new AirportServiceImpl();
    private final AirlineService airlineService = new AirlineServiceImpl();
    private final AircraftService aircraftService = new AircraftServiceImpl();
    private final FlightService flightService = new FlightServiceImpl(this);
    private final RouteService routeService = new RouteServiceImpl();


    @Override
    public ClientService getClientService() {
        return clientService;
    }

    @Override
    public EmployeeService getEmployeeService() {
        return employeeService;
    }

    @Override
    public FlightService getFlightService() {
        return flightService;
    }

    @Override
    public RouteService getRouteService() {
        return routeService;
    }

    @Override
    public AirportService getAirportService() {
        return airportService;
    }

    @Override
    public AirlineService getAirlineService() {
        return airlineService;
    }

    @Override
    public AircraftService getAircraftService() {
        return aircraftService;
    }
}
