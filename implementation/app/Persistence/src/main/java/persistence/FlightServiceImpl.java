package persistence;

import datarecords.Aircraft;
import datarecords.Flight;
import datarecords.Route;

import java.sql.*;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.List;

public class FlightServiceImpl implements FlightService {
    private final Persistence persistence;

    FlightServiceImpl(Persistence persistence) {
        this.persistence = persistence;
    }

    @Override
    public List<Flight> getSpecificFlight(Route route, ZonedDateTime fromStart, ZonedDateTime toStart) throws PersistenceDatabaseException {
        if (route == null || fromStart == null || toStart == null) {
            throw new IllegalArgumentException("Arguments missing");
        }

        Connection connection = persistence.getDatabaseProvider().getConnection();

        List<Aircraft> aircrafts = persistence.getAircraftService().getAircrafts();
        List<Flight> flights = new ArrayList<>();

        // ist das richtig, dass ihr das alles auf einen table called den man nicht mal öffnen kann? Nur so
        String flightsQuery = "SELECT id, start, \"end\", aircraft FROM ais.flights WHERE route = ? AND start >= ? AND start <= ? ORDER BY id";
        try {
            PreparedStatement flightsStatement = connection.prepareStatement(flightsQuery);
            flightsStatement.setInt(1, route.id);

            flightsStatement.setTimestamp(2, Timestamp.from(fromStart.toInstant()));
            flightsStatement.setTimestamp(3, Timestamp.from(toStart.toInstant()));
            System.out.println(Timestamp.from(fromStart.toInstant()));
            ResultSet flightsResults = flightsStatement.executeQuery();
            System.out.println("good");
            while (flightsResults.next()) {
                Integer id = flightsResults.getInt(1);

                String startString = flightsResults.getString(2).replace(" ", "T");
                String endString = flightsResults.getString(3).replace(" ", "T");
                ZonedDateTime start = ZonedDateTime.parse(startString);
                ZonedDateTime end = ZonedDateTime.parse(endString);

                //ZonedDateTime start = ZonedDateTime.parse(flightsResults.getString(2));
                //ZonedDateTime end = ZonedDateTime.parse(flightsResults.getString(3));
                String model = flightsResults.getString(4);
                System.out.println(start);
                Aircraft aircraft = aircrafts.stream().filter((e) -> e.model.equals(model)).findFirst().orElse(null);

                flights.add(new Flight(id, start, end, route, aircraft));

            }
        } catch (SQLException e) {
            throw PersistenceDatabaseQueryException.queryError(flightsQuery);
        }

        return flights;
    }
}
