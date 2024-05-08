package persistence;

public interface PersistenceFactory {
    static Persistence getImplementation() {
        DatabaseProvider databaseProvider = new DatabaseProviderImpl();
        databaseProvider.establishConnectionUnauthenticated();
        return new PersistenceImpl(databaseProvider);
    }
}
