package datarecords;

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
}
