package businesslogic;

import persistence.Persistence;

class BusinessLogicImpl implements BusinessLogic {

    final Persistence persistence;
    final ClientManager clientManager;
    final EmployeeManager employeeManager;

    BusinessLogicImpl(Persistence persistence) {
        this.persistence = persistence;
        this.clientManager = new ClientManager(persistence.getClientService());
        this.employeeManager = new EmployeeManager(persistence.getEmployeeService());
    }

    BusinessLogicImpl(Persistence persistence, ClientManager clientManager, EmployeeManager employeeManager) {
        this.persistence = persistence;
        this.clientManager = clientManager;
        this.employeeManager = employeeManager;
    }

    @Override
    public ClientManager getClientManager() {
        return clientManager;
    }

    @Override
    public EmployeeManager getEmployeeManager() {
        return employeeManager;
    }

}
