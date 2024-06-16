package persistence;

public class PersistenceDatabaseConnectionException extends PersistenceDatabaseException {
    private PersistenceDatabaseConnectionException() {
        super(null);
    }

    public static PersistenceDatabaseException connectionError() {
        return new PersistenceDatabaseException("Error establishing a connection to the database", new PersistenceDatabaseConnectionException());
    }

    public static PersistenceDatabaseException terminationError() {
        return new PersistenceDatabaseException("Error terminating the connection to the database", new PersistenceDatabaseConnectionException());
    }

    public static PersistenceDatabaseException configurationError() {
        return new PersistenceDatabaseException("Error loading connection configuration", new PersistenceDatabaseConnectionException());
    }

    public static PersistenceDatabaseException authenticationError() {
        return new PersistenceDatabaseException("Error authenticating the connection to the database", new PersistenceDatabaseConnectionException());
    }
}
