package persistence;

import datarecords.*;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ClientServiceImpl implements ClientService {
    private final Persistence persistence;

    ClientServiceImpl(Persistence persistence) {
        this.persistence = persistence;
    }

    @Override
    public List<Client> getAll() {
        Connection connection = persistence.getDatabaseProvider().getConnection();
        List<Client> clients = new ArrayList<>();

        String clientsQuery = "SELECT id, firstname, lastname, birthdate FROM ais.clients ORDER BY id";
        try {
            Statement clientstatement = connection.createStatement();
            ResultSet clientResultSet = clientstatement.executeQuery(clientsQuery);

            while (clientResultSet.next()) {
                Integer clientId = clientResultSet.getInt(1);
                String firstname = clientResultSet.getString(2);
                String lastname = clientResultSet.getString(3);
                LocalDate birthdate = clientResultSet.getDate(4).toLocalDate();

                clients.add(new Client(clientId, firstname, lastname, birthdate));
            }
        } catch (SQLException e) {
            throw PersistenceDatabaseQueryException.queryError(clientsQuery);
        }

        return clients;
    }

//    @Override
//    public List<Passenger> getAllPassenger() {
//        Connection connection = persistence.getDatabaseProvider().getConnection();
//
//        List<Passenger> passengerList = new ArrayList<>();
//        String passengerQuery = "SELECT id, firstname, lastname, birthdate, passportnum FROM ais.clients WHERE ais.clients.passportnum IS NOT NULL";
//        try {
//            Statement passengerStatement = connection.createStatement();
//            ResultSet passengerResult = passengerStatement.executeQuery(passengerQuery);
//
//            while (passengerResult.next()) {
//                Integer id = passengerResult.getInt(1);
//                String firstname = passengerResult.getString(2);
//                String lastname = passengerResult.getString(3);
//                Date birthdate = passengerResult.getDate(4);
//                String passportnum = passengerResult.getString(5);
//
//                passengerList.add(new Passenger(id, firstname, lastname, birthdate, passportnum));
//            }
//        } catch (SQLException e) {
//            throw PersistenceDatabaseQueryException.queryError(passengerQuery);
//        }
//        return passengerList;
//    }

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
