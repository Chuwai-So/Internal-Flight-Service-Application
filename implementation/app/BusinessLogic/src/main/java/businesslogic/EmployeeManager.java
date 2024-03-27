package businesslogic;

import datarecords.Employee;

import java.util.ArrayList;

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
    public Employee findSpecific(String firstName, String lastName) throws EmployeeNoTFoundException{

        for (Employee employee : employeeList){

            if (employee.firstname == firstName && employee.lastname == lastName){

                return employee;

            }

        }

        throw new EmployeeNoTFoundException("The Employee was not found!");

    }

    public void deleteEmployee(int id){

        for (Employee employee : employeeList){

            if (employee.number == id){

                //TODO send a delete request to the percistence people

            }

        }

    }


}
