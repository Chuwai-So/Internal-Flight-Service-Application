package persistence;

public class PersistenceDatabaseQueryException extends PersistenceDatabaseException {
    private PersistenceDatabaseQueryException() {
        super(null);
    }

    public static PersistenceDatabaseException queryError(String query, String error) {
        return new PersistenceDatabaseException("Error while executing query {" + query + "} with error {" + error + "}", new PersistenceDatabaseQueryException());
    }

    public static PersistenceDatabaseException resultError(String query) {
        return new PersistenceDatabaseException("Query returned an unexpected result {" + query + "}", new PersistenceDatabaseQueryException());
    }

    public static PersistenceDatabaseException stateError(String query) {
        return new PersistenceDatabaseException("Query result is correct but a precondition has failed {" + query + "}", new PersistenceDatabaseQueryException());
    }
}
