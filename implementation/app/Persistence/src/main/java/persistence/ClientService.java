package persistence;

import datarecords.Client;

import java.util.List;

public interface ClientService {

    List<Client> getAllClient();


    Client getById(int id);

    List<Client> getByName(String name);

    Client insert(Client client);

    void updateById(Client client);

    void deleteById(Client client);
}
