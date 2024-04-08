package persistence;

public class PersistenceDatabaseConnectionException extends Exception {
    public PersistenceDatabaseConnectionException(String message) {
        super(message);
    }

    public static PersistenceDatabaseConnectionException connectionError() {
        return new PersistenceDatabaseConnectionException("Connection to database could not be established.");
    }

    public static PersistenceDatabaseConnectionException connectionConfiguration() {
        return new PersistenceDatabaseConnectionException("Couldnot read connection configuration.");
    }
}
