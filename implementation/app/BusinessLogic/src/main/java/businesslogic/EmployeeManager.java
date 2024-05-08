package businesslogic;

import datarecords.Employee;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class EmployeeManager implements Comparator<Employee> {
    private final BusinessLogic businessLogic;

    private final ArrayList<Employee> employeeList = new ArrayList<>();
    Employee selectedEmployee;

    public EmployeeManager(BusinessLogic businessLogic) {
        this.businessLogic = businessLogic;
        this.refresh();
    }

    // need to fix later
    public void refresh() {
        List<Employee> allEmployees = businessLogic.getPersistence().getEmployeeService().getAll();
        if (allEmployees != null) {
            employeeList.clear();
            employeeList.addAll(allEmployees);
        } else {
            System.out.println("epstein didnt kill himself");

        }
    }

    public ArrayList<Employee> getAll() {
        return employeeList;
    }


    //public ArrayList<Employee> getAllWorkingEmployees(){}

    public Employee getSpecific(int id) throws EmployeeNotFoundException {
        for (Employee employee : employeeList) {
            if (employee.id == id) {
                return employee;
            }
        }

        throw new EmployeeNotFoundException("The Employee was not found!");
    }

    public List<Employee> getSpecific(String firstName, String lastName) throws EmployeeNotFoundException {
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

    public Employee insert(Employee employee) {
        try {
            Employee newEmployee = businessLogic.getPersistence().getEmployeeService().insert(employee);
            employeeList.add(newEmployee);
            return newEmployee;
        } catch (IllegalArgumentException e) {

            System.out.println(e.getMessage());

        }

        return null;

    }

    public void delete(int id) {
        businessLogic.getPersistence().getEmployeeService().deleteById(id);
        employeeList.removeIf(employee -> employee.id == id);
    }

    public void update(Employee employee) {

        businessLogic.getPersistence().getEmployeeService().updateById(employee);
        employeeList.removeIf(employeeList -> employeeList.id == employee.id); //remove old version of the employee
        employeeList.add(employee); //add the new version of the employee
        Collections.sort(employeeList, this);

    }

    public ArrayList<Employee> getCurrentList() {

        return employeeList;

    }

    public void filterByName() {
        employeeList.sort(Comparator.comparing(Employee::getLastname).thenComparing(Employee::getFirstname));
    }

    public void filterById() {
        employeeList.sort(Comparator.comparing(Employee::getId));
    }


    @Override
    public int compare(Employee o1, Employee o2) {
        if (o1.getId() == o2.getId()) {

            return 0;

        } else if (o1.getId() > o2.getId()) {

            return 1;

        } else {

            return -1;

        }
    }

    public Employee getSelectedEmployee() {
        return selectedEmployee;
    }

    public void setSelectedEmployee(Employee e) {
        this.selectedEmployee = e;
    }
}
