package persistence;

import datarecords.Client;

import java.util.List;

public class ClientServiceImpl implements ClientService {
    @Override
    public List<Client> getAll() {
        return null;
    }

    @Override
    public Client getById(int id) {
        return null;
    }

    @Override
    public Client insert(Client client) {
        if (client.id != null) {
            throw new IllegalArgumentException("ID provided");
        }

        return null;
    }

    @Override
    public void updateById(Client client) {
        if (client.id == null) {
            throw new IllegalArgumentException("No ID provided");
        }

    }

    @Override
    public void deleteById(int id) {

    }
}
