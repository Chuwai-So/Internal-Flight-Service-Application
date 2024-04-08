package persistence;

class PersistenceImpl implements Persistence {
    private final ClientService clientService = new ClientServiceImpl();
    private final EmployeeService employeeService = new EmployeeServiceImpl();


    @Override
    public ClientService getClientService() {
        return clientService;
    }

    @Override
    public EmployeeService getEmployeeService() {
        return employeeService;
    }
}
