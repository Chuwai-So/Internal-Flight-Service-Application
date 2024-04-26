package persistence;

import datarecords.Client;
import datarecords.Passenger;

import java.util.List;

public interface ClientService {

    List<Client> getAll();
    List<Passenger> getAllPassenger();

    Client getById(int id);

    Client insert(Client client);

    void updateById(Client client);

    void deleteById(int id);
}
