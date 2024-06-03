package businesslogic;

import persistence.Persistence;

class BusinessLogicImpl implements BusinessLogic {

    final Persistence persistence;
    final AuthenticationManager authenticationManager;
    final ClientManager clientManager;
    final EmployeeManager employeeManager;
    final RouteManager routeManager;
    final FlightManager flightManager;
    final AirportManager airportManager;
    final BookingManager bookingManager;
    final TicketManager ticketManager;
    final FinanceManager financeManager;

    BusinessLogicImpl(Persistence persistence) {
        this.persistence = persistence;
        this.authenticationManager = new AuthenticationManager(this);
        this.clientManager = new ClientManager(this);
        this.employeeManager = new EmployeeManager(this);
        this.routeManager = new RouteManager(this);
        this.flightManager = new FlightManager(this);
        this.airportManager = new AirportManager(this);
        this.bookingManager = new BookingManager(this);
        this.ticketManager = new TicketManager(this);
        this.financeManager = new FinanceManager(this);
    }

    BusinessLogicImpl(Persistence persistence, AuthenticationManager authenticationManager, ClientManager clientManager, EmployeeManager employeeManager, RouteManager routeManager, FlightManager flightManager, AirportManager airportManager, BookingManager bookingManager, TicketManager ticketManager, FinanceManager financeManager) {
        this.persistence = persistence;
        this.authenticationManager = authenticationManager;
        this.clientManager = clientManager;
        this.employeeManager = employeeManager;
        this.routeManager = routeManager;
        this.flightManager = flightManager;
        this.airportManager = airportManager;
        this.bookingManager = bookingManager;
        this.ticketManager = ticketManager;
        this.financeManager = financeManager;
    }

    @Override
    public Persistence getPersistence() {
        return persistence;
    }

    @Override
    public AuthenticationManager getAuthenticationManager() {
        return authenticationManager;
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

    @Override
    public BookingManager getBookingManager() {
        return bookingManager;
    }

    @Override
    public TicketManager getTicketManager() {
        return ticketManager;
    }

    public FinanceManager getFinanceManager() {
        return financeManager;
    }
}
