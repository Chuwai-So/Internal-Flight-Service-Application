package persistence;

import datarecords.Aircraft;
import datarecords.Flight;
import datarecords.Route;
import datarecords.RouteRaw;

import java.sql.*;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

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

        String flightsQuery = "SELECT id, start, \"end\", aircraft FROM ais.flights WHERE route = ? AND start >= ? AND start <= ? ORDER BY id";
        try {
            PreparedStatement flightsStatement = connection.prepareStatement(flightsQuery);
            flightsStatement.setInt(1, route.id);
            flightsStatement.setTimestamp(2, Timestamp.from(fromStart.toInstant()));
            flightsStatement.setTimestamp(3, Timestamp.from(toStart.toInstant()));
            ResultSet flightsResults = flightsStatement.executeQuery();

            while (flightsResults.next()) {
                Integer id = flightsResults.getInt(1);
                ZonedDateTime start = ZonedDateTime.parse(flightsResults.getString(2).replace(" ", "T"));
                ZonedDateTime end = ZonedDateTime.parse(flightsResults.getString(3).replace(" ", "T"));
                String model = flightsResults.getString(4);
                Aircraft aircraft = aircrafts.stream().filter((e) -> e.model.equals(model)).findFirst().orElse(null);

                flights.add(new Flight(id, start, end, route, aircraft));

            }
        } catch (SQLException e) {
            throw PersistenceDatabaseQueryException.queryError(flightsQuery, e.getMessage());
        }

        return flights;
    }

    @Override
    public List<Flight> getSpecificFlight(RouteRaw routeRaw, ZonedDateTime fromStart, ZonedDateTime toStart) throws PersistenceDatabaseException {
        if (routeRaw == null || fromStart == null || toStart == null) {
            throw new IllegalArgumentException("Arguments missing");
        }

        Connection connection = persistence.getDatabaseProvider().getConnection();

        List<Aircraft> aircrafts = persistence.getAircraftService().getAircrafts();
        List<Route> routes = persistence.getRouteService().getRoutes();
        List<Flight> flights = new ArrayList<>();

        String flightsQuery = "SELECT id, start, \"end\", aircraft FROM ais.flights WHERE route = ? AND start >= ? AND start <= ? ORDER BY id";
        for (Route route : routes.stream().filter((e) -> Objects.equals(e.source.iata, routeRaw.source.iata) && Objects.equals(e.destination.iata, routeRaw.destination.iata)).toList()) {
            try {
                PreparedStatement flightsStatement = connection.prepareStatement(flightsQuery);
                flightsStatement.setInt(1, route.id);
                flightsStatement.setTimestamp(2, Timestamp.from(fromStart.toInstant()));
                flightsStatement.setTimestamp(3, Timestamp.from(toStart.toInstant()));
                ResultSet flightsResults = flightsStatement.executeQuery();

                while (flightsResults.next()) {
                    Integer id = flightsResults.getInt(1);
                    ZonedDateTime start = ZonedDateTime.parse(flightsResults.getString(2).replace(" ", "T"));
                    ZonedDateTime end = ZonedDateTime.parse(flightsResults.getString(3).replace(" ", "T"));
                    String model = flightsResults.getString(4);
                    Aircraft aircraft = aircrafts.stream().filter((e) -> e.model.equals(model)).findFirst().orElse(null);

                    flights.add(new Flight(id, start, end, route, aircraft));
                }
            } catch (SQLException e) {
                throw PersistenceDatabaseQueryException.queryError(flightsQuery, e.getMessage());
            }
        }

        return flights;
    }

    @Override
    public Flight getById(int id) {
        Connection connection = persistence.getDatabaseProvider().getConnection();

        String flightQuery = "SELECT id, route, start, \"end\", aircraft FROM ais.flights WHERE id = ? LIMIT 1";
        ZonedDateTime start;
        ZonedDateTime end;
        Route route;
        Aircraft aircraft;

        try {
            PreparedStatement flightStatement = connection.prepareStatement(flightQuery);
            flightStatement.setInt(1, id);
            ResultSet flightResultSet = flightStatement.executeQuery();

            if (flightResultSet.next()) {
                start = ZonedDateTime.parse(flightResultSet.getString(3).replace(" ", "T"));
                end = ZonedDateTime.parse(flightResultSet.getString(4).replace(" ", "T"));
                route = persistence.getRouteService().getById(flightResultSet.getInt(2));
                aircraft = persistence.getAircraftService().getByIata(flightResultSet.getString(5));
            } else {
                return null;
            }

        } catch (SQLException e) {
            throw PersistenceDatabaseQueryException.queryError(flightQuery, e.getMessage());
        }

        return new Flight(id, start, end, route, aircraft);
    }
}
