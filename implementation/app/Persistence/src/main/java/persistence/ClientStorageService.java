package persistence;

import datarecords.Client;

import java.util.List;

/**
 * Interface that describes all services offered by the ClientStorageService.
 *
 * @author Informatics Fontys Venlo
 */
public interface ClientStorageService {

    Client add(Client client);

    List<Client> getAll();
}
