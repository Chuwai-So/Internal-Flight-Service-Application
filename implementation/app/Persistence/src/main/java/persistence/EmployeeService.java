package persistence;

import datarecords.Employee;

import java.util.List;

public interface EmployeeService {
    List<Employee> getAll();

    Employee getById(int id);

    Employee insert(Employee employee, String password);

    void updateById(Employee employee);

    void deleteById(int id);
}
