package persistence;

class PersistenceImpl implements Persistence {
    private final ClientService clientService = new ClientServiceImpl();
    private final EmployeeService employeeService = new EmployeeServiceImpl();
    private final AirlineService airlineService = new AirlineServiceImpl();
    private final FlightService flightService = new FlightServiceImpl();
    private final RouteService routeService = new RouteServiceImpl();


    @Override
    public ClientService getClientService() {
        return clientService;
    }

    @Override
    public EmployeeService getEmployeeService() {
        return employeeService;
    }
}
