package businesslogic;

import persistence.Persistence;

public interface BusinessLogicFactory {

    static BusinessLogic getImplementation(Persistence persistence) {
        return new BusinessLogicImpl(persistence);
    }

    static BusinessLogic getFakeImplementation(Persistence persistence, ClientManager clientManager, EmployeeManager employeeManager, RouteManager routeManager, FlightManager flightManager, AirportManager airportManager) {
        return new BusinessLogicImpl(persistence, clientManager, employeeManager, routeManager, flightManager, airportManager);
    }

}
