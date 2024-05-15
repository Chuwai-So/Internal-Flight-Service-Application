package datarecords;

import java.util.List;
import java.util.stream.Collectors;

public class Employee {
    public Integer id;
    public final String firstname;
    public final String lastname;
    public final List<EmployeeRole> roles;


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

    public Integer getId() {
        return id;
    }

    public String getFirstname() {
        return firstname;
    }

    public String getLastname() {
        return lastname;
    }

    public String getRoles() {
        return roles.stream().map(Enum::name).collect(Collectors.joining(", "));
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
