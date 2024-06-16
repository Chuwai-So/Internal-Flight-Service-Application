package persistence;

import datarecords.Employee;

import java.util.List;

public interface EmployeeService {
    List<Employee> getAll() throws PersistenceDatabaseException;

    Employee getById(int id) throws PersistenceDatabaseException;

    Employee insert(Employee employee, String password) throws PersistenceDatabaseException;

    void updateById(Employee employee, String password) throws PersistenceDatabaseException;

    void deleteById(int id) throws PersistenceDatabaseException;
}
