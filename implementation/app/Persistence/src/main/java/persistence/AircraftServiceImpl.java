package persistence;

import datarecords.Aircraft;

import java.sql.*;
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
            throw PersistenceDatabaseQueryException.queryError(aircraftQuery, e.getMessage());
        }

        this.aircrafts = aircrafts;
        return aircrafts;
    }

    @Override
    public Aircraft getByIata(String iata) {
        //if (aircrafts != null) {
        //    return aircrafts; //streaming?
        //}

        Connection connection = persistence.getDatabaseProvider().getConnection();

        String aircraftQuery = "SELECT icao, model FROM ais.aircrafts WHERE iata = ? LIMIT 1";
        try {
            PreparedStatement aircraftStatement = connection.prepareStatement(aircraftQuery);
            aircraftStatement.setString(1, iata);
            ResultSet aircraftResult = aircraftStatement.executeQuery();

            if (aircraftResult.next()) {
                String icao = aircraftResult.getString(1);
                String model = aircraftResult.getString(2);

                return new Aircraft(iata, icao, model);
            } else {
                throw PersistenceDatabaseQueryException.resultError(aircraftQuery);
            }
        } catch (SQLException e) {
            throw PersistenceDatabaseQueryException.queryError(aircraftQuery, e.getMessage());
        }
    }
}
