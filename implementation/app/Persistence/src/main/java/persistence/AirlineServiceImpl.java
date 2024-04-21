package persistence;

import datarecords.Airline;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class AirlineServiceImpl implements AirlineService {
    private final Persistence persistence;

    AirlineServiceImpl(Persistence persistence) {
        this.persistence = persistence;
    }

    @Override
    public List<Airline> getAirlines() {
        Connection connection = persistence.getDatabaseProvider().getConnection();

        List<Airline> airlines = new ArrayList<>();

        String airlineQuery = "SELECT iata, icao, name, callsign, country FROM ais.airlines ORDER BY iata ASC";
        try {
            Statement airlineStatement = connection.createStatement();
            ResultSet resultSet = airlineStatement.executeQuery(airlineQuery);

            while (resultSet.next()) {
                String iata = resultSet.getString(1);
                String icao = resultSet.getString(2);
                String name = resultSet.getString(3);
                String callsign = resultSet.getString(4);
                String country = resultSet.getString(5);

                airlines.add(new Airline(iata, name, icao, callsign, country));
            }
        } catch (SQLException e) {
            throw PersistenceDatabaseQueryException.queryError(airlineQuery);
        }

        return airlines;
    }
}
