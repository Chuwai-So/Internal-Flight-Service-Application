package persistence;

public interface PersistenceFactory {
    static Persistence getImplementation() {
        return new PersistenceImpl();
    }
}
