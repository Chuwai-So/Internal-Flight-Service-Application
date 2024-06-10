package persistence;

class PersistenceImpl implements Persistence {
    private final DatabaseProvider databaseProvider;
    private final AuthenticationService authenticationService;
    private final ClientService clientService;
    private final EmployeeService employeeService;
    private final AirportService airportService;
    private final AirlineService airlineService;
    private final AircraftService aircraftService;
    private final FlightService flightService;
    private final RouteService routeService;
    private final BookingService bookingService;
    private final TicketService ticketService;
    private final FlightPriceService flightPriceService;
    private final ExtraService extraService;
    private final FinanceManagerService financeManagerService;

    public PersistenceImpl(DatabaseProvider databaseProvider) {
        this.databaseProvider = databaseProvider;
        this.authenticationService = new AuthenticationServiceImpl(this);
        this.clientService = new ClientServiceImpl(this);
        this.employeeService = new EmployeeServiceImpl(this);
        this.airportService = new AirportServiceImpl(this);
        this.airlineService = new AirlineServiceImpl(this);
        this.aircraftService = new AircraftServiceImpl(this);
        this.flightService = new FlightServiceImpl(this);
        this.routeService = new RouteServiceImpl(this);
        this.bookingService = new BookingServiceImpl(this);
        this.ticketService = new TicketServiceImpl(this);
        this.flightPriceService = new FlightPriceServiceImpl(this);
        this.extraService = new ExtraServiceImpl(this);
        this.financeManagerService = new FinanceManagerServiceImpl(this);
    }

    public PersistenceImpl(DatabaseProvider databaseProvider, AuthenticationService authenticationService, ClientService clientService, EmployeeService employeeService, AirportService airportService, AirlineService airlineService, AircraftService aircraftService, FlightService flightService, RouteService routeService, BookingService bookingService, TicketService ticketService, FlightPriceService flightPriceService, ExtraService extraService, FinanceManagerService financeManagerService) {
        this.databaseProvider = databaseProvider;
        this.authenticationService = authenticationService;
        this.clientService = clientService;
        this.employeeService = employeeService;
        this.airportService = airportService;
        this.airlineService = airlineService;
        this.aircraftService = aircraftService;
        this.flightService = flightService;
        this.routeService = routeService;
        this.bookingService = bookingService;
        this.ticketService = ticketService;
        this.flightPriceService = flightPriceService;
        this.extraService = extraService;
        this.financeManagerService = financeManagerService;
    }

    @Override
    public DatabaseProvider getDatabaseProvider() {
        return databaseProvider;
    }

    @Override
    public AuthenticationService getAuthenticationService() {
        return authenticationService;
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

    @Override
    public BookingService getBookingService() {
        return bookingService;
    }

    @Override
    public TicketService getTicketService() {
        return ticketService;
    }

    @Override
    public FlightPriceService getFlightPriceService() {
        return flightPriceService;
    }

    @Override
    public ExtraService getExtraService() {
        return extraService;
    }

    @Override
    public FinanceManagerService getFinanceManagerService() {
        return financeManagerService;
    }

}
