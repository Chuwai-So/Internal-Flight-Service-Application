package persistence;

import datarecords.Aircraft;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class AircraftServiceImpl implements AircraftService {
    @Override
    public List<Aircraft> getAircrafts() {
        String selectAircrafts = "SELECT icao, iata, model FROM ais.aircrafts";
        try {
            Connection connection = DatabaseProvider.getConnection();
            Statement statement = connection.createStatement();
            List<Aircraft> aircrafts = new ArrayList<>();
            ResultSet resultSet = statement.executeQuery(selectAircrafts);
            while (resultSet.next()) {
                aircrafts.add(new Aircraft(resultSet.getString(0), resultSet.getString(1), resultSet.getString(2)));
            }
            return aircrafts;
        } catch (PersistenceDatabaseConnectionException e) {
            return null;
        } catch (SQLException e) {
            return null;
        }
    }
}
