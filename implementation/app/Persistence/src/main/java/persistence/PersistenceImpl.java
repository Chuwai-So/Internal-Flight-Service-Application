package persistence;

import org.postgresql.jdbc.PgConnection;

import java.sql.Connection;

class PersistenceImpl implements Persistence {
    private final ClientService clientService = new ClientServiceImpl();
    private final EmployeeService employeeService = new EmployeeServiceImpl();
    private final DBProvider dbProvider = new DBProvider();

    @Override
    public ClientService getClientService() {
        return clientService;
    }

    @Override
    public EmployeeService getEmployeeService() {
        return employeeService;
    }
}
