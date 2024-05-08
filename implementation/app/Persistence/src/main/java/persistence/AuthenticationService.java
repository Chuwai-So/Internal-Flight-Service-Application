package persistence;

import datarecords.User;

public interface AuthenticationService {
    void login(User user);

    void logout();

    User user();
}
