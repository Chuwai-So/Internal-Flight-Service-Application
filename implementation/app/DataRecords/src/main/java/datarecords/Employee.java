package datarecords;

import java.util.List;

public class Employee {
    public Integer id;
    public final String firstname;
    public final String lastname;
    public final List<EmployeeRole> roles;
    public String password;


    public Employee(String firstname, String lastname, List<EmployeeRole> roles) {
        this.firstname = firstname;
        this.lastname = lastname;
        this.roles = roles;

    }

    public Employee(Integer id, String firstname, String lastname, List<EmployeeRole> roles) {
        this.id = id;
        this.firstname = firstname;
        this.lastname = lastname;
        this.roles = roles;
    }

    public Employee(String firstname, String lastname, List<EmployeeRole> roles, String password) {
        this.firstname = firstname;
        this.lastname = lastname;
        this.roles = roles;
        this.password = password;
    }

    public Employee(Integer id, String firstname, String lastname, List<EmployeeRole> roles, String password) {
        this.id = id;
        this.firstname = firstname;
        this.lastname = lastname;
        this.roles = roles;
        this.password = password;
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

    public String getPassword() {
        return password;
    }


    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", firstname='" + firstname + '\'' +
                ", lastname='" + lastname + '\'' +
                ", roles=" + roles +
                '}';
    }
}
