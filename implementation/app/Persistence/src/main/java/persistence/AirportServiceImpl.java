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

        String airportQuery = "SELECT iata, name, country, city, latitude, longitude FROM ais.airports ORDER BY iata";
        try {
            Statement airportStatement = connection.createStatement();
            ResultSet airportResult = airportStatement.executeQuery(airportQuery);

            while (airportResult.next()) {
                String iata = airportResult.getString(1);
                String name = airportResult.getString(2);
                String country = airportResult.getString(3);
                String city = airportResult.getString(4);
                double latitude = airportResult.getDouble(5);
                double longitude = airportResult.getDouble(6);

                airports.add(new Airport(iata, name, country, city, latitude, longitude));
            }
        } catch (SQLException e) {
            throw PersistenceDatabaseQueryException.queryError(airportQuery, e.getMessage());
        }

        return airports;
    }
}
