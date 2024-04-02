package persistence;

import datarecords.Employee;
import datarecords.EmployeeRole;

import java.util.ArrayList;
import java.util.List;

public class EmployeeServiceImpl implements EmployeeService {
    private List<Employee> dummy = new ArrayList<>(List.of(
            new Employee(1, "John", "Doe", new ArrayList<>(List.of(EmployeeRole.AGENT, EmployeeRole.SALES))),
            new Employee(2, "Jane", "Doe", new ArrayList<>(List.of(EmployeeRole.ADMIN))),
            new Employee(3, "Jack", "Doe", new ArrayList<>(List.of(EmployeeRole.AGENT)))
    ));

    @Override
    public List<Employee> getAll() {
        return List.copyOf(dummy);
    }

    @Override
    public Employee getById(int id) {
        return dummy.stream().filter(element -> element.id.equals(id)).findFirst().orElse(null);
    }

    @Override
    public Employee insert(Employee employee) {
        if (employee.id != null) {
            throw new IllegalArgumentException("ID provided");
        }

        Employee insert = new Employee(dummy.size() + 1, employee.firstname, employee.lastname, employee.roles);
        dummy.add(insert);
        return insert;
    }

    @Override
    public void updateById(Employee employee) {
        if (employee.id == null) {
            throw new IllegalArgumentException("No ID provided");
        }

        if (dummy.stream().noneMatch(element -> element.id.equals(employee.id))) {
            throw new IllegalArgumentException("Employee does not exist");
        }

        dummy.removeIf(element -> element.id.equals(employee.id));
        dummy.add(employee);
    }

    @Override
    public void deleteById(int id) {
        if (dummy.stream().noneMatch(element -> element.id.equals(id))) {
            throw new IllegalArgumentException("Employee does not exist");
        }

        dummy.removeIf(element -> element.id.equals(id));
    }
}
