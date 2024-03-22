package businesslogic;

import datarecords.Client;
import persistence.ClientStorageService;

/**
 * Manages customers in the business logic.
 * Linking pin between GUI and persistence. Connected to customerStorageService
 * in order to retrieve customers and to persist changes.
 *
 * @author Informatics Fontys Venlo
 */
public class ClientManager {

    private final ClientStorageService clientStorageService;

    public ClientManager(ClientStorageService clientStorageService) {
        this.clientStorageService = clientStorageService;
    }

    public Client add(Client client) {
        return clientStorageService.add(client);
    }

}
