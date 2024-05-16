package businesslogic;

import datarecords.Employee;
import persistence.PersistenceDatabaseException;

import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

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
        employees.sort(Comparator.comparing(Employee::getId));
    }

    public List<Employee> employees() {
        return employees;
    }

    public List<Employee> filter(String search) {
        return employees.stream().filter(e -> e.firstname.toLowerCase().contains(search.toLowerCase()) || e.lastname.toLowerCase().contains(search.toLowerCase())).collect(Collectors.toList());
    }

    public void insert(Employee employee, String password) throws PersistenceDatabaseException {
        Employee inserted = businessLogic.getPersistence().getEmployeeService().insert(employee, password);
        employees.add(inserted);
        employees.sort(Comparator.comparing(Employee::getId));
    }

    public void update(Employee employee, String password) throws PersistenceDatabaseException {
        businessLogic.getPersistence().getEmployeeService().updateById(employee, password);
        employees.removeIf(e -> Objects.equals(e.id, employee.id));
        employees.add(employee);
        employees.sort(Comparator.comparing(Employee::getId));
    }

    public void delete(int id) throws PersistenceDatabaseException {
        businessLogic.getPersistence().getEmployeeService().deleteById(id);
        employees.removeIf(e -> Objects.equals(e.id, id));
        employees.sort(Comparator.comparing(Employee::getId));
    }
}
