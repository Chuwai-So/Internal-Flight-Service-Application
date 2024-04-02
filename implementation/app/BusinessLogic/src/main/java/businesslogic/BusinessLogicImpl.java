package businesslogic;

import persistence.Persistence;

class BusinessLogicImpl implements BusinessLogic {

    final Persistence persistence;

    BusinessLogicImpl(Persistence persistence) {
        this.persistence = persistence;
    }

    @Override
    public ClientManager getClientManager() {
        return new ClientManager(persistence.getClientService());
    }

    @Override
    public EmployeeManager getEmployeeManager() {
        return new EmployeeManager(persistence.getEmployeeService());
    }

}
