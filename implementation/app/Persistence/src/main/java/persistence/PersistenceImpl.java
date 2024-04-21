package persistence;

class PersistenceImpl implements Persistence {
    private final DatabaseProvider databaseProvider = new DatabaseProviderImpl();

    private final ClientService clientService = new ClientServiceImpl(this);
    private final EmployeeService employeeService = new EmployeeServiceImpl(this);
    private final AirportService airportService = new AirportServiceImpl(this);
    private final AirlineService airlineService = new AirlineServiceImpl(this);
    private final AircraftService aircraftService = new AircraftServiceImpl(this);
    private final FlightService flightService = new FlightServiceImpl(this);
    private final RouteService routeService = new RouteServiceImpl(this);

    @Override
    public DatabaseProvider getDatabaseProvider() {
        return databaseProvider;
    }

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
