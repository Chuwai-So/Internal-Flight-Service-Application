package businesslogic;

import datarecords.Client;

import java.util.*;
import java.util.stream.Collectors;

public class ClientManager {
    private final BusinessLogic businessLogic;

    private final ArrayList<Client> clients = new ArrayList<>();

    public ClientManager(BusinessLogic businessLogic) {
        this.businessLogic = businessLogic;
        this.refresh();
    }

    public void refresh() {
        List<Client> allClients = businessLogic.getPersistence().getClientService().getAllClient();
        if (allClients != null) {
            clients.clear();
            clients.addAll(allClients);
        }
        else {
            System.out.println("Went wrong with manager");
        }
    }

    public List<Client> getAllClient() {
        return clients;
    }

    public List<Client> getByName(String name) {
        String searchTerm = name.toLowerCase();
        return clients.stream()
                .filter(client -> (client.getFirstname() != null && client.getFirstname().toLowerCase().contains(searchTerm)) ||
                        (client.getLastname() != null && client.getLastname().toLowerCase().contains(searchTerm)))
                .collect(Collectors.toList());


    }

    public Client getById(int id) {
        return clients.stream().filter(element -> element.id == id).findFirst().orElse(null);
    }

    public Client getByIdFresh(int id) {
        Client remoteClient = businessLogic.getPersistence().getClientService().getById(id);
        clients.removeIf(element -> element.id == id);
        clients.add(remoteClient);
        return remoteClient;
    }

    public Client insert(Client client) {
        Client clientRemote = businessLogic.getPersistence().getClientService().insert(client);
        clients.add(clientRemote);
        return clientRemote;
    }

    public Client updateById(Client client) {
        businessLogic.getPersistence().getClientService().updateById(client);
        clients.removeIf(element -> Objects.equals(element.id, client.id));
        clients.add(client);
        Collections.sort(clients, Comparator.comparing(Client::getId));
        return client;
    }

    public Client updateById(Client client, Integer id) {
        if (id != null && client.id != null) {
            throw new IllegalArgumentException("Both ID and client ID provided");
        }

        if (id == null && client.id == null) {
            throw new IllegalArgumentException("No ID provided");
        }

        if (id != null) {
            client.id = id;
        }

        return this.updateById(client);
    }



    public void deleteById(Client client) {
        if (client.id == null) {
            throw new IllegalArgumentException("No ID provided");
        }
        businessLogic.getPersistence().getClientService().deleteById(client);
        clients.removeIf(element -> element.id == client.id);

    }
}
