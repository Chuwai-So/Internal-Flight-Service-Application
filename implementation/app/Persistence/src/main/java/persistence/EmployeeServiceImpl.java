package persistence;

import datarecords.Employee;

import java.util.List;

public class EmployeeServiceImpl implements EmployeeService{
    @Override
    public List<Employee> getAll() {
        return null;
    }

    @Override
    public Employee getById(int id) {
        return null;
    }

    @Override
    public Employee insert(Employee employee) {
        if (employee.id != null) {
            throw new IllegalArgumentException("ID provided");
        }

        return null;
    }

    @Override
    public void updateById(Employee employee) {
        if (employee.id == null) {
            throw new IllegalArgumentException("No ID provided");
        }

    }

    @Override
    public void deleteById(int id) {

    }
}
