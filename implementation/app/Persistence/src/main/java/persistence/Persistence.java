package persistence;

public interface Persistence {
    default ClientService getClientService() {
        return null;
    }

    default EmployeeService getEmployeeService() {
        return null;
    }
}
