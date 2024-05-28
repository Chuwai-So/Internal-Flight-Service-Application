package datarecords;

import java.util.Objects;

public class User {
    public final int employee; // id from employee
    public final String password;

    public User(int employee, String password) {
        this.employee = employee;
        this.password = password;
    }

    public String getUsername() {
        return String.format("employee_%d", employee);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        User user = (User) o;
        return Objects.equals(employee, user.employee) && Objects.equals(password, user.password);
    }
}
