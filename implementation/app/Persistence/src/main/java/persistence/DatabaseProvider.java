package persistence;

import datarecords.User;

import java.sql.Connection;

public interface DatabaseProvider {
    Connection getConnection() throws PersistenceDatabaseConnectionException;

    void closeConnection();

    void establishConnectionUnauthenticated() throws PersistenceDatabaseConnectionException;

    void establishConnectionAuthenticated(User user) throws PersistenceDatabaseConnectionException;
}
