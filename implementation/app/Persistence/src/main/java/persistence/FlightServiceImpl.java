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
    public List<Flight> getSpecificFlight(Route route, ZonedDateTime start, ZonedDateTime latestStart) {


        List<Aircraft> aircrafts = persistence.getAircraftService().getAircrafts();
        List<Route> routes = persistence.getRouteService().getRoutes();

        try {
            Connection connection = DatabaseProvider.getConnection();
            String preparedSelectFlights = "SELECT id, start, \"end\", route, aircraft FROM ais.employee " +
                    "WHERE route = ? AND start >= ? AND start <= ?";
            PreparedStatement selectFlights = connection.prepareStatement(preparedSelectFlights);
            selectFlights.setInt(1, route.id);
            selectFlights.setTimestamp(2, Timestamp.from(start.toInstant()));
            selectFlights.setTimestamp(3, Timestamp.from(latestStart.toInstant()));
            List<Flight> flights = new ArrayList<>();
            ResultSet resultSet = selectFlights.executeQuery();
            while (resultSet.next()) {
                int routeId = resultSet.getInt(4);
                String aircraftModel = resultSet.getString(5);
                Aircraft aircraft = aircrafts.stream().filter((e) -> e.model.equals(aircraftModel)).findFirst().orElse(null);
                flights.add(new Flight(resultSet.getInt(0), ZonedDateTime.parse(resultSet.getString(1)), ZonedDateTime.parse(resultSet.getString(2)), route, aircraft));
            }
            return flights;
        } catch (PersistenceDatabaseConnectionException e) {
            return null;
        } catch (SQLException e) {
            return null;
        }
    }
}
