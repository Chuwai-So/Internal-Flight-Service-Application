package businesslogic;

import persistence.Persistence;

public interface BusinessLogicFactory {

    static BusinessLogic getImplementation(Persistence persistence) {
        return new BusinessLogicImpl(persistence);
    }

    static BusinessLogic getFakeImplementation(Persistence persistence, AuthenticationManager authenticationManager, ClientManager clientManager, EmployeeManager employeeManager, RouteManager routeManager, FlightManager flightManager, AirportManager airportManager, BookingManager bookingManager, TicketManager ticketManager, FinanceManager financeManager) {
        return new BusinessLogicImpl(persistence, authenticationManager, clientManager, employeeManager, routeManager, flightManager, airportManager, bookingManager, ticketManager, financeManager);
    }
}
