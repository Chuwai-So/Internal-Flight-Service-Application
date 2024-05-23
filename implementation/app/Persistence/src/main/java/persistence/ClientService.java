package persistence;

import datarecords.Client;

import java.util.List;

public interface ClientService {

    List<Client> getAllClient();


    Client getById(int id);

    Client insert(Client client);

    void updateById(Client client);

    void deleteById(int id);
}
