package persistence;

import datarecords.Airport;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class AirportServiceImpl implements AirportService {
    private final Persistence persistence;

    AirportServiceImpl(Persistence persistence) {
        this.persistence = persistence;
    }

    @Override
    public List<Airport> getAirports() {
        Connection connection = persistence.getDatabaseProvider().getConnection();

        List<Airport> airports = new ArrayList<>();

        String airportQuery = "SELECT iata, name, country, latitude, longitude FROM ais.airports ORDER BY iata ASC";
        try {
            Statement airportStatement = connection.createStatement();
            ResultSet resultSet = airportStatement.executeQuery(airportQuery);

            while (resultSet.next()) {
                String iata = resultSet.getString(1);
                String name = resultSet.getString(2);
                String country = resultSet.getString(3);
                double latitude = resultSet.getDouble(4);
                double longitude = resultSet.getDouble(5);

                airports.add(new Airport(iata, name, country, latitude, longitude));
            }
        } catch (SQLException e) {
            throw PersistenceDatabaseQueryException.queryError(airportQuery);
        }

        return airports;
    }
}
