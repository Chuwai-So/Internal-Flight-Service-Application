package persistence;

public interface Persistence {
    default DatabaseProvider getDatabaseProvider() {
        return null;
    }

    default AuthenticationService getAuthenticationService() {
        return null;
    }

    default ClientService getClientService() {
        return null;
    }

    default EmployeeService getEmployeeService() {
        return null;
    }

    default FlightService getFlightService() {
        return null;
    }

    default RouteService getRouteService() {
        return null;
    }

    default AirportService getAirportService() {
        return null;
    }

    default AirlineService getAirlineService() {
        return null;
    }

    default AircraftService getAircraftService() {
        return null;
    }

    default ExtraService getExtraService() {
        return null;
    }

    default TicketService getTicketService() {
        return null;
    }

    default BookingService getBookingService() {
        return null;
    }

    default FlightPriceService getFlightPriceService() {
        return null;
    }

    default FinanceManagerService getFinanceManagerService() {
        return null;
    }
}
