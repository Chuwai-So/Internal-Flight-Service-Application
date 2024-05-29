package businesslogic;

import datarecords.Ticket;
import persistence.Persistence;

public interface BusinessLogicFactory {

    static BusinessLogic getImplementation(Persistence persistence) {
        return new BusinessLogicImpl(persistence);
    }

    static BusinessLogic getFakeImplementation(Persistence persistence, AuthenticationManager authenticationManager, ClientManager clientManager, EmployeeManager employeeManager, RouteManager routeManager, FlightManager flightManager, AirportManager airportManager, DashboardManager dashboardManager, FinanceManager financeManager, BookingManager bookingManager, TicketManager ticketManager) {
        return new BusinessLogicImpl(persistence, authenticationManager, clientManager, employeeManager, routeManager, flightManager, airportManager, dashboardManager, financeManager, bookingManager, ticketManager);
    }
}
