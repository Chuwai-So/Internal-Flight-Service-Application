package persistence;

public class PersistenceDatabaseException extends RuntimeException {
    protected PersistenceDatabaseException(String message) {
        super(message);
    }

    public PersistenceDatabaseException(String message, Throwable cause) {
        super(message, cause);
    }
}

