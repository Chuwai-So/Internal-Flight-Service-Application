package persistence;

class PersistenceImpl implements Persistence {

    @Override
    public ClientService getClientService() {
        return new ClientServiceImpl();
    }

    @Override
    public EmployeeService getEmployeeService() {
        return new EmployeeServiceImpl();
    }
}
