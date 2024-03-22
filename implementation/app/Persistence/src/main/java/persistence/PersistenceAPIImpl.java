package persistence;

/**
 * Actual creator of storage services.
 *
 * @author Informatics Fontys Venlo
 */
class PersistenceAPIImpl implements PersistenceAPI {

    @Override
    public ClientStorageService getClientStorageService() {
        return new ClientStorageServiceImpl();
    }


}
