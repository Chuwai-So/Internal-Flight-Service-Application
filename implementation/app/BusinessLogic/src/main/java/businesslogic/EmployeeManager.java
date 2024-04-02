package businesslogic;

import datarecords.Employee;
import persistence.EmployeeService;

import java.util.ArrayList;
import java.util.List;

public class EmployeeManager {

    private final ArrayList<Employee> employeeList = new ArrayList<>();
    private final EmployeeService employeeService;

    public EmployeeManager(EmployeeService employeeService) {
        this.employeeService = employeeService;
        this.refresh();

    }

    public void refresh() {
        employeeList.clear();
        employeeList.addAll(employeeService.getAll());
    }

    public ArrayList<Employee> findAll() {
        this.refresh();
        return employeeList;
    }


    //public ArrayList<Employee> getAllWorkingEmployees(){}

    public Employee findSpecific(int id) throws EmployeeNotFoundException {
        for (Employee employee : employeeList) {
            if (employee.id == id) {
                return employee;
            }
        }

        throw new EmployeeNotFoundException("The Employee was not found!");
    }

    public List<Employee> findSpecific(String firstName, String lastName) throws EmployeeNotFoundException {
        List<Employee> employees = new ArrayList<>();
        for (Employee employee : employeeList) {
            if (employee.firstname.equals(firstName) && employee.lastname.equals(lastName)) {
                employees.add(employee);
            }
        }

        if (!employees.isEmpty()) {
            return employees;
        } else {
            throw new EmployeeNotFoundException("The Employee was not found!");
        }

    }

<<<<<<< HEAD
    public Employee insert(Employee employee) {
        Employee newEmployee = employeeService.insert(employee);
        employeeList.add(newEmployee);
        return newEmployee;
    }

  

    public void deleteEmployee(int id){

        for (Employee employee : employeeList){

            if (employee.id == id){
=======
>>>>>>> 7cbeaff054a195c5e2b6a9c238e99d40e21f0410

    public void deleteEmployee(int id) {
        for (Employee employee : employeeList) {
            if (employee.id == id) {
                //TODO send a delete request to the percistence people
            }
        }
    }
}
