package datarecords;

import java.util.Date;
import java.util.List;

public class Employee {
    public Integer id;
    public final String firstname;
    public final String lastname;
    public final List<EmployeeRole> roles;
    public final Date birthdate;

    public Employee(String firstname, String lastname, List<EmployeeRole> roles, Date birthdate) {
        this.firstname = firstname;
        this.lastname = lastname;
        this.roles = roles;
        this.birthdate = birthdate;
    }

    public Employee(Integer id, String firstname, String lastname, List<EmployeeRole> roles, Date birthdate) {
        this.id = id;
        this.firstname = firstname;
        this.lastname = lastname;
        this.roles = roles;
        this.birthdate = birthdate;
    }

    public String getFirstname() {
        return this.firstname;
    }

    public Integer getId() {
        return id;
    }

    public String getLastname() {
        return lastname;
    }

    public List<EmployeeRole> getRoles() {
        return roles;
    }

    public Date getBirthdate() {
        return birthdate;
    }
}
