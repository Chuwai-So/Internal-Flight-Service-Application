package persistence;

import datarecords.Aircraft;
import datarecords.Flight;
import datarecords.Route;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class FlightServiceImpl implements FlightService {
    private final Persistence persistence;

    FlightServiceImpl(Persistence persistence) {
        this.persistence = persistence;
    }

    @Override
    public List<Flight> getFlights() {
        String selectFlights = "SELECT id, start, \"end\", route, aircraft FROM ais.employee";
        List<Aircraft> aircrafts = persistence.getAircraftService().getAircrafts();
        List<Route> routes = persistence.getRouteService().getRoutes();

        try {
            Connection connection = DatabaseProvider.getConnection();
            Statement statement = connection.createStatement();
            List<Flight> flights = new ArrayList<>();
            ResultSet resultSet = statement.executeQuery(selectFlights);
            while (resultSet.next()) {
                int routeId = resultSet.getInt(4);
                String aircraftModel = resultSet.getString(5);
                Route route = routes.stream().filter((e) -> e.id.equals(routeId)).findFirst().orElse(null);
                Aircraft aircraft = aircrafts.stream().filter((e) -> e.model.equals(aircraftModel)).findFirst().orElse(null);
                flights.add(new Flight(resultSet.getInt(0), resultSet.getTimestamp(1).toLocalDateTime().toLocalDate(), resultSet.getTimestamp(2).toLocalDateTime().toLocalDate(), route, aircraft));
            }
            return flights;
        } catch (PersistenceDatabaseConnectionException e) {
            return null;
        } catch (SQLException e) {
            return null;
        }
    }

    @Override
    public List<Flight> getSpecificFlight(Route route, LocalDate date) {
        return null;
    }
}
