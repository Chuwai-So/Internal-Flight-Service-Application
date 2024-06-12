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
        return employees.stream().filter(e -> e.id.toString().equals(search) || e.firstname.toLowerCase().contains(search.toLowerCase()) || e.lastname.toLowerCase().contains(search.toLowerCase())).collect(Collectors.toList());
    }

    public void insert(Employee employee, String password) throws PersistenceDatabaseException {
        validatePassword(password);
        validateEmployee(employee);

        Employee inserted = businessLogic.getPersistence().getEmployeeService().insert(employee, password);
        employees.add(inserted);
        employees.sort(Comparator.comparing(Employee::getId));
    }

    public void update(Employee employee, String password) throws PersistenceDatabaseException {
        if (password != null && !password.isEmpty()) validatePassword(password);
        validateEmployee(employee);
        if (employee.id == null) throw new IllegalArgumentException("Please provide an employee id");

        businessLogic.getPersistence().getEmployeeService().updateById(employee, password);
        employees.removeIf(e -> Objects.equals(e.id, employee.id));
        employees.add(employee);
        employees.sort(Comparator.comparing(Employee::getId));
    }

    public static void validatePassword(String password) {
        if (password == null || password.isEmpty()) throw new IllegalArgumentException("Please provide a password");
        if (password.length() < 8) throw new IllegalArgumentException("Password must be at least 8 characters long");
        if (!password.matches("^(?=.*[A-Za-z])(?=.*\\d)[A-Za-z\\d]{8,}$"))
            throw new IllegalArgumentException("Password must contain at least one letter and one number");
    }

    public static void validateEmployee(Employee employee) {
        if (employee == null) throw new IllegalArgumentException("Please provide an employee");
        if (employee.firstname == null || employee.firstname.isEmpty())
            throw new IllegalArgumentException("Please provide a first name");
        if (employee.lastname == null || employee.lastname.isEmpty())
            throw new IllegalArgumentException("Please provide a last name");
        if (employee.roles == null || employee.roles.isEmpty())
            throw new IllegalArgumentException("Please provide at least one role");
        if (!employee.firstname.matches("^[a-zA-ZäöüÄÖÜß ,.-]+$"))
            throw new IllegalArgumentException("First name must only contain valid letters");
        if (!employee.lastname.matches("^[a-zA-ZäöüÄÖÜß ,.-]+$"))
            throw new IllegalArgumentException("Last name must only contain valid letters");
    }

    public void delete(int id) throws PersistenceDatabaseException {
        businessLogic.getPersistence().getEmployeeService().deleteById(id);
        employees.removeIf(e -> Objects.equals(e.id, id));
        employees.sort(Comparator.comparing(Employee::getId));
    }

    public Employee getSpecific(int id) throws EmployeeNotFoundException {
        return employees().stream()
                .filter(e -> e.getId() == id)
                .findFirst()
                .orElseThrow(() -> new EmployeeNotFoundException("Employee with ID " + id + " not found"));
    }
}
