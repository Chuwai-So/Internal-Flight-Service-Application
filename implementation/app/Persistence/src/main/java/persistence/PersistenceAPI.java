package persistence;

/**
 * @author Informatics Fontys Venlo
 */
public interface PersistenceAPI {

    /**
     * Get ClientStorageService. Provides a storage object that knows how to
     * store and retrieve customers. Implemented by a default method, to enable
     * creation of customized PersistenceFacade implementations with limited
     * services, for test purposes.
     *
     * @return ClientStorageService object that knows how to store and
     * retrieve customers.
     */
    default ClientStorageService getClientStorageService() {
        return null;
    }

    // This interface can be extended with all services that need to be made
    // available to the business logic, e.g. to store Products:
    // 
    // ProductStorageService getProductStorageService( );
}
