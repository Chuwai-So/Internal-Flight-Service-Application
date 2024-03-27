package businesslogic;

import datarecords.Employee;

import java.util.ArrayList;
import java.util.List;

public class EmployeeManager {

    ArrayList<Employee> employeeList;

    public EmployeeManager(){

        employeeList = findAll();

    }


    public ArrayList<Employee> findAll(){

        return null;

    }


    //public ArrayList<Employee> getAllWorkingEmployees(){}

    public Employee findSpecific(int id) throws EmployeeNoTFoundException{

        for (Employee employee : employeeList){

            if (employee.number == id){

                return employee;

            }

        }

        throw new EmployeeNoTFoundException("The Employee was not found!");

    }
    public List<Employee> findSpecific(String firstName, String lastName) throws EmployeeNoTFoundException{

        List<Employee> employees = new ArrayList<>();

        for (Employee employee : employeeList){

            if (employee.firstname == firstName && employee.lastname == lastName){

                employees.add(employee);

            }

        }

        if (!employees.isEmpty()){

            return employees;

        }else{

            throw new EmployeeNoTFoundException("The Employee was not found!");

        }

    }

    public void deleteEmployee(int id){

        for (Employee employee : employeeList){

            if (employee.number == id){

                //TODO send a delete request to the percistence people

            }

        }

    }


}
