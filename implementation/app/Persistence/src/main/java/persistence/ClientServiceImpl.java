package persistence;

import datarecords.Client;

import datarecords.Passenger;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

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
    public List<Passenger> getAllPassenger() {
        Connection connection = persistence.getDatabaseProvider().getConnection();

        List<Passenger> passengerList = new ArrayList<>();
        String passengerQuery = "SELECT id, firstname, lastname, birthdate, passportnum FROM ais.clients WHERE ais.clients.passportnum IS NOT NULL";
        try {
            Statement passengerStatement = connection.createStatement();
            ResultSet passengerResult = passengerStatement.executeQuery(passengerQuery);

            while(passengerResult.next()) {
                Integer id = passengerResult.getInt(1);
                String firstname = passengerResult.getString(2);
                String lastname = passengerResult.getString(3);
                Date birthdate = passengerResult.getDate(4);
                String passportnum = passengerResult.getString(5);

                passengerList.add(new Passenger(id, firstname, lastname, birthdate, passportnum));
            }
        }
        catch (SQLException e) {
            throw PersistenceDatabaseQueryException.queryError(passengerQuery);
        }
        return passengerList;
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
