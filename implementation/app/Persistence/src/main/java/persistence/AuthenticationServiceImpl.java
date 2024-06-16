package persistence;

import datarecords.User;

public class AuthenticationServiceImpl implements AuthenticationService {
    private final Persistence persistence;

    private User user = null;

    public AuthenticationServiceImpl(Persistence persistence) {
        this.persistence = persistence;
    }

    @Override
    public void login(User user) {
        persistence.getDatabaseProvider().establishConnectionAuthenticated(user);
        this.user = user;
    }

    @Override
    public void logout() {
        persistence.getDatabaseProvider().closeConnection();
        user = null;
    }

    @Override
    public User user() {
        return user;
    }
}
