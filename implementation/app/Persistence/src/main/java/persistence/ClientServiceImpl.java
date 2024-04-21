package persistence;

import datarecords.Client;

import java.util.List;

public class ClientServiceImpl implements ClientService {
    private final Persistence persistence;

    ClientServiceImpl(Persistence persistence) {
        this.persistence = persistence;
    }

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
        if (client == null) {
            throw new IllegalArgumentException("Arguments missing");
        }

        if (client.id != null) {
            throw new IllegalArgumentException("ID provided");
        }

        return null;
    }

    @Override
    public void updateById(Client client) {
        if (client == null) {
            throw new IllegalArgumentException("Arguments missing");
        }

        if (client.id == null) {
            throw new IllegalArgumentException("No ID provided");
        }

    }

    @Override
    public void deleteById(int id) {

    }
}
