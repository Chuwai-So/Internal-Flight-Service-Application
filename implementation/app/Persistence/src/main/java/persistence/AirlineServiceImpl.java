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

        String airlineQuery = "SELECT iata, icao, name, callsign, country FROM ais.airlines ORDER BY iata";
        try {
            Statement airlineStatement = connection.createStatement();
            ResultSet airlineResult = airlineStatement.executeQuery(airlineQuery);

            while (airlineResult.next()) {
                String iata = airlineResult.getString(1);
                String icao = airlineResult.getString(2);
                String name = airlineResult.getString(3);
                String callsign = airlineResult.getString(4);
                String country = airlineResult.getString(5);

                airlines.add(new Airline(iata, name, icao, callsign, country));
            }
        } catch (SQLException e) {
            throw PersistenceDatabaseQueryException.queryError(airlineQuery);
        }

        return airlines;
    }
}
