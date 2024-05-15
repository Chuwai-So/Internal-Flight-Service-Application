package businesslogic;

import datarecords.Employee;
import persistence.PersistenceDatabaseException;

import java.util.List;
import java.util.Objects;

public class EmployeeManager {
    private final BusinessLogic businessLogic;
    private List<Employee> employees;
    public Employee selected;

    public EmployeeManager(BusinessLogic businessLogic) {
        this.businessLogic = businessLogic;
        refresh();
    }

    public void refresh() {
        employees = businessLogic.getPersistence().getEmployeeService().getAll();
    }

    public List<Employee> employees() {
        return employees;
    }

    public void insert(Employee employee, String password) throws PersistenceDatabaseException {
        businessLogic.getPersistence().getEmployeeService().insert(employee, password);
        employees.add(employee);
    }

    public void update(Employee employee, String password) throws PersistenceDatabaseException {
        businessLogic.getPersistence().getEmployeeService().updateById(employee, password);
        employees.removeIf(e -> Objects.equals(e.id, employee.id));
        employees.add(employee);
    }

    public void delete(int id) throws PersistenceDatabaseException {
        businessLogic.getPersistence().getEmployeeService().deleteById(id);
        employees.removeIf(e -> Objects.equals(e.id, id));
    }
}
