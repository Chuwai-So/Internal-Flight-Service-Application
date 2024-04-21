package persistence;

import java.sql.Connection;

public interface DatabaseProvider {
    Connection getConnection() throws PersistenceDatabaseConnectionException;

    void closeConnection();
}
