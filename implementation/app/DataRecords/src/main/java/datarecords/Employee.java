package datarecords;

import java.util.List;

public class Employee {
    public final int number;
    public final String firstname;
    public final String lastname;
    public final List<EmployeeRole> roles;

    public Employee(int number, String firstname, String lastname, List<EmployeeRole> roles) {
        this.number = number;
        this.firstname = firstname;
        this.lastname = lastname;
        this.roles = roles;
    }
}
