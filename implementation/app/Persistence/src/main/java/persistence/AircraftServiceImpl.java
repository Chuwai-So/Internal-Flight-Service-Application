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

    private List<Aircraft> aircrafts;

    @Override
    public List<Aircraft> getAircrafts() {
        if (aircrafts != null) {
            return aircrafts;
        }

        Connection connection = persistence.getDatabaseProvider().getConnection();

        List<Aircraft> aircrafts = new ArrayList<>();

        String aircraftQuery = "SELECT iata, icao, model FROM ais.aircrafts ORDER BY iata";
        try {
            Statement aircraftStatement = connection.createStatement();
            ResultSet aircraftResult = aircraftStatement.executeQuery(aircraftQuery);

            while (aircraftResult.next()) {
                String iata = aircraftResult.getString(1);
                String icao = aircraftResult.getString(2);
                String model = aircraftResult.getString(3);

                aircrafts.add(new Aircraft(iata, icao, model));
            }
        } catch (SQLException e) {
            throw PersistenceDatabaseQueryException.queryError(aircraftQuery);
        }

        this.aircrafts = aircrafts;
        return aircrafts;
    }
}
