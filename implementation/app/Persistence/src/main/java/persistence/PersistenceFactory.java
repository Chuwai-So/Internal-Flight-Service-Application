package persistence;

public interface PersistenceFactory {
    static Persistence getImplementation() {
        DatabaseProvider databaseProvider = new DatabaseProviderImpl();
        databaseProvider.establishConnectionUnauthenticated();
        return new PersistenceImpl(databaseProvider);
    }

    static Persistence getFakeImplementation(DatabaseProvider databaseProvider, AuthenticationService authenticationService, ClientService clientService, EmployeeService employeeService, AirportService airportService, AirlineService airlineService, AircraftService aircraftService, FlightService flightService, RouteService routeService, BookingService bookingService, TicketService ticketService, FlightPriceService flightPriceService, ExtraService extraService, FinanceManagerService financeManagerService) {
        return new PersistenceImpl(databaseProvider, authenticationService, clientService, employeeService, airportService, airlineService, aircraftService, flightService, routeService, bookingService, ticketService, flightPriceService, extraService, financeManagerService);
    }
}
