package businesslogic;

import datarecords.Employee;

import java.util.List;

public interface EmployeeStorageServiceMock {

    List<Employee> getAllEmployee();

    void createEmployee(Employee employee);

    void deleteEmployee(int id);

    void modifyEmployee(Employee employee);


}
