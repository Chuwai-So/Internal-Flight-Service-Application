package persistence;

import datarecords.*;

import java.sql.*;
import java.time.LocalDate;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.List;

public class ClientServiceImpl implements ClientService {
    private final Persistence persistence;

    ClientServiceImpl(Persistence persistence) {
        this.persistence = persistence;
    }

    @Override
    public List<Client> getAllClient() {
        Connection connection = persistence.getDatabaseProvider().getConnection();

        List<Client> clientList = new ArrayList<>();
        String passengerQuery = "SELECT id, firstname, lastname, birthdate FROM ais.clients WHERE deleted is null";
        try {
            Statement passengerStatement = connection.createStatement();
            ResultSet passengerResult = passengerStatement.executeQuery(passengerQuery);

            while (passengerResult.next()) {
                Integer id = passengerResult.getInt(1);
                String firstname = passengerResult.getString(2);
                String lastname = passengerResult.getString(3);
                LocalDate birthdate = passengerResult.getDate(4).toLocalDate();
                clientList.add(new Client(id, firstname, lastname, birthdate));
            }
        } catch (SQLException e) {
            throw PersistenceDatabaseQueryException.queryError(passengerQuery, e.getMessage());
        }
        return clientList;
    }

    @Override
    public List<Client> getByName(String name) {
        Connection connection = persistence.getDatabaseProvider().getConnection();
        List<Client> clientList = new ArrayList<>();
        //String searchQuery = "SELECT * FROM ais.clients where firstname = ? or lastname = ?";
        String searchQuery = "SELECT * FROM ais.clients WHERE LOWER(firstname) ILIKE ? OR LOWER(lastname) ILIKE ?";
        try (PreparedStatement searchStatement = connection.prepareStatement(searchQuery)){
            System.out.println("hallo from getByName persistence");
            String searchPattern = "%" + name.toLowerCase() + "%";
            System.out.println(searchPattern);
            searchStatement.setString(1, searchPattern);
            searchStatement.setString(2, searchPattern);
            ResultSet searchResult = searchStatement.executeQuery();

            while (searchResult.next()) {
               Integer id = searchResult.getInt(1);
                String firstname = searchResult.getString(2);
                String lastname = searchResult.getString(3);
                LocalDate birthdate = searchResult.getDate(4).toLocalDate();
                clientList.add(new Client(id, firstname, lastname, birthdate));
            }

        } catch (SQLException e) {
            throw PersistenceDatabaseQueryException.queryError(searchQuery, e.getMessage());
        }
        return clientList;
    }

    @Override
    public Client getById(int id) {

        Connection connection = persistence.getDatabaseProvider().getConnection();

        String clientQuery = "SELECT firstname, lastname, birthdate FROM ais.clients WHERE id = ? LIMIT 1";
        String firstname;
        String lastname;
        LocalDate birthdate;
        try {
            PreparedStatement clientStatement = connection.prepareStatement(clientQuery);
            clientStatement.setInt(1, id);
            ResultSet clientResultSet = clientStatement.executeQuery();

            if (clientResultSet.next()) {
                firstname = clientResultSet.getString(1);
                lastname = clientResultSet.getString(2);
                birthdate = new java.sql.Date(clientResultSet.getDate(3).getTime()).toLocalDate();
            } else {
                return null;
            }

        } catch (SQLException e) {
            throw PersistenceDatabaseQueryException.queryError(clientQuery, e.getMessage());
        }

        return new Client(id, firstname, lastname, birthdate);
    }



    @Override
    public Client insert(Client client) {
        if (client == null) {
            throw new IllegalArgumentException("Arguments missing");
        }

        if (client.id != null) {
            throw new IllegalArgumentException("ID provided");
        }

        Connection connection = persistence.getDatabaseProvider().getConnection();
        String clientInsert = "INSERT INTO ais.clients (firstname, lastname, birthdate) VALUES (?, ?, ?)";
        try {
            PreparedStatement clientStatement = connection.prepareStatement(clientInsert);
            clientStatement.setString(1, client.firstname);
            clientStatement.setString(2, client.lastname);
            java.sql.Date sqlDate = java.sql.Date.valueOf(client.getBirthdate());
            clientStatement.setDate(3, sqlDate);

            clientStatement.executeUpdate();

        } catch (SQLException e) {
            throw PersistenceDatabaseQueryException.queryError(clientInsert, e.getMessage());
        }

        return client;
    }

    @Override
    public void updateById(Client client) {
        if (client == null) {
            throw new IllegalArgumentException("Arguments missing");
        }

        if (client.id == null) {
            throw new IllegalArgumentException("No ID provided");
        }
        Connection connection = persistence.getDatabaseProvider().getConnection();
        String clientUpdate = "UPDATE ais.clients SET firstname = ?, lastname = ?, birthdate = ? WHERE id = ?";
        try {
            PreparedStatement clientStatement = connection.prepareStatement(clientUpdate);
            clientStatement.setString(1, client.firstname);
            clientStatement.setString(2, client.lastname);
            java.sql.Date sqlDate = java.sql.Date.valueOf(client.getBirthdate());
            clientStatement.setDate(3, sqlDate);
            clientStatement.setInt(4, client.id);

            clientStatement.executeUpdate();

        } catch (SQLException e) {
            throw PersistenceDatabaseQueryException.queryError(clientUpdate, e.getMessage());
        }




    }

    @Override
    public void deleteById(Client client) {
        Connection connection = persistence.getDatabaseProvider().getConnection();
        String clientDelete = "UPDATE ais.clients SET deleted = ? WHERE id = ?";
        try {
            PreparedStatement clientStatement = connection.prepareStatement(clientDelete);
            clientStatement.setInt(2, client.id);
            clientStatement.setTimestamp(1, Timestamp.from(ZonedDateTime.now().toInstant()));
            // Parse ZonedDateTime deleted into the database. Set ZoneDateTime as now.
            clientStatement.executeUpdate();
        } catch (SQLException e) {
            throw  PersistenceDatabaseQueryException.queryError(clientDelete, e.getMessage());
        }
    }
}
