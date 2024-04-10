package persistence;

import datarecords.Airline;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class AirlineServiceImpl implements AirlineService {

    @Override
    public List<Airline> getAirlines() {
        String selectAirlines = "SELECT iata, name, icao, callsign, country FROM ais.airlines";
        try {
            Connection connection = DatabaseProvider.getConnection();
            Statement statement = connection.createStatement();

            List<Airline> airlines = new ArrayList<>();
            ResultSet resultSet = statement.executeQuery(selectAirlines);

            while (resultSet.next()) {
                airlines.add(new Airline(resultSet.getString(0), resultSet.getString(1), resultSet.getString(2), resultSet.getString(3), resultSet.getString(4)));
            }

            return airlines;
        } catch (PersistenceDatabaseConnectionException e) {
            return null;
        } catch (SQLException e) {
            return null;
        }
    }
}
