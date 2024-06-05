package businesslogic;

import datarecords.Client;
import persistence.PersistenceDatabaseQueryException;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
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

    public List<Client> getAllClient() throws PersistenceDatabaseQueryException {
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



    public Client insert(Client client) throws PersistenceDatabaseQueryException {
        validateClient(client);
        Client clientRemote = businessLogic.getPersistence().getClientService().insert(client);
        clients.add(clientRemote);
        return clientRemote;
    }

    private void validateClient(Client client) {
        if (client == null) {
            throw new IllegalArgumentException("Client cannot be null");
        }
        if (client.firstname == null || !client.firstname.matches("^([a-zA-ZäöüÄÖÜß]+([ ,.-][a-zA-ZäöüÄÖÜß]+)*)+$")) {
            throw new IllegalArgumentException("First name must only contain valid letters");
        }
        if (client.lastname == null || !client.lastname.matches("^([a-zA-ZäöüÄÖÜß]+([ ,.-][a-zA-ZäöüÄÖÜß]+)*)+$")) {
            throw new IllegalArgumentException("Last name must only contain valid letters");
        }

            if (client.birthdate.isAfter(LocalDate.now())) {
                throw new IllegalArgumentException("Birthdate cannot be in the future");
            }





    }

    public Client updateById(Client client) throws PersistenceDatabaseQueryException {
        validateClient(client);
        businessLogic.getPersistence().getClientService().updateById(client);
        clients.removeIf(element -> Objects.equals(element.id, client.id));
        clients.add(client);
        return client;
    }

    

    public void deleteById(Client client) throws PersistenceDatabaseQueryException {
        if (client.id == null) {
            throw new IllegalArgumentException("No ID provided");
        }
        businessLogic.getPersistence().getClientService().deleteById(client);
        clients.removeIf(element -> Objects.equals(element.id, client.id));
    }
}
