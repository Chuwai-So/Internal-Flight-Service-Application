package persistence;

import datarecords.Aircraft;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class AircraftServiceImpl implements AircraftService {
    private final Persistence persistence;

    AircraftServiceImpl(Persistence persistence) {
        this.persistence = persistence;
    }

    @Override
    public List<Aircraft> getAircrafts() {
        Connection connection = persistence.getDatabaseProvider().getConnection();

        List<Aircraft> aircrafts = new ArrayList<>();

        String aircraftQuery = "SELECT iata, icao, model FROM ais.aircrafts ORDER BY iata ASC";
        try {
            Statement aircraftStatement = connection.createStatement();
            ResultSet resultSet = aircraftStatement.executeQuery(aircraftQuery);

            while (resultSet.next()) {
                String iata = resultSet.getString(1);
                String icao = resultSet.getString(2);
                String model = resultSet.getString(3);

                aircrafts.add(new Aircraft(iata, icao, model));
            }
        } catch (SQLException e) {
            throw PersistenceDatabaseQueryException.queryError(aircraftQuery);
        }

        return aircrafts;
    }
}
