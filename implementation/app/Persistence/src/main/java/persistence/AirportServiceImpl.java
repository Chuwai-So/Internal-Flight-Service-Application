package persistence;

import datarecords.Airport;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class AirportServiceImpl implements AirportService {

    @Override
    public List<Airport> getAirports() {
        String selectAirports = "SELECT iata, name, country, longitude, latitude FROM ais.airports";
        try {
            Connection connection = DatabaseProvider.getConnection();
            Statement statement = connection.createStatement();

            List<Airport> airports = new ArrayList<>();
            ResultSet resultSet = statement.executeQuery(selectAirports);

            while (resultSet.next()) {
                airports.add(new Airport(resultSet.getString(0), resultSet.getString(1), resultSet.getString(2), resultSet.getDouble(3), resultSet.getDouble(4)));
            }

            return airports;
        } catch (PersistenceDatabaseConnectionException e) {
            return null;
        } catch (SQLException e) {
            return null;
        }
    }
}
