package businesslogic;

import datarecords.Employee;
import datarecords.User;

public class AuthenticationManager {
    private final BusinessLogic businessLogic;

    public AuthenticationManager(BusinessLogic businessLogic) {
        this.businessLogic = businessLogic;
    }

    public void login(User user) {
        businessLogic.getPersistence().getAuthenticationService().login(user);
    }

    public void logout() {
        businessLogic.getPersistence().getAuthenticationService().logout();
    }

    public User user() {
        return businessLogic.getPersistence().getAuthenticationService().user();
    }

    public Employee employee() {
        User user = user();
        if (user == null) return null;
        return businessLogic.getPersistence().getEmployeeService().getById(user.employee);
    }

    public boolean loggedIn() {
        return businessLogic.getPersistence().getAuthenticationService().user() != null;
    }
}
