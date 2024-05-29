package persistence;

import datarecords.Airline;
import datarecords.Airport;
import datarecords.Route;
import datarecords.RouteRaw;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class RouteServiceImpl implements RouteService {
    private final Persistence persistence;

    RouteServiceImpl(Persistence persistence) {
        this.persistence = persistence;
    }

    private List<Route> routes;
    private List<RouteRaw> routesRaw;

    @Override
    public List<Route> getRoutes() {
        if (routes != null) {
            return routes;
        }

        List<Airport> airports = persistence.getAirportService().getAirports();
        List<Airline> airlines = persistence.getAirlineService().getAirlines();

        Connection connection = persistence.getDatabaseProvider().getConnection();

        List<Route> routes = new ArrayList<>();

        String routeQuery = "SELECT id, source, destination, airline FROM ais.routes ORDER BY id";
        try {
            Statement routeStatement = connection.createStatement();
            ResultSet routeResult = routeStatement.executeQuery(routeQuery);

            while (routeResult.next()) {
                Integer id = routeResult.getInt(1);
                String sourceIATA = routeResult.getString(2);
                String destinationIATA = routeResult.getString(3);
                String airlineIATA = routeResult.getString(4);

                Airport source = airports.stream().filter((e) -> Objects.equals(e.iata, sourceIATA)).findFirst().orElse(null);
                Airport destination = airports.stream().filter((e) -> Objects.equals(e.iata, destinationIATA)).findFirst().orElse(null);
                Airline airline = airlines.stream().filter((e) -> Objects.equals(e.iata, airlineIATA)).findFirst().orElse(null);

                routes.add(new Route(id, source, destination, airline));
            }
        } catch (SQLException e) {
            throw PersistenceDatabaseQueryException.queryError(routeQuery, e.getMessage());
        }

        this.routes = routes;
        return routes;
    }

    @Override
    public List<RouteRaw> getRoutesRaw() {
        if (routesRaw != null) {
            return routesRaw;
        }

        List<Airport> airports = persistence.getAirportService().getAirports();

        Connection connection = persistence.getDatabaseProvider().getConnection();

        List<RouteRaw> routes = new ArrayList<>();

        String routeQuery = "SELECT source, destination FROM ais.routes GROUP BY source, destination";
        try {
            Statement routeStatement = connection.createStatement();
            ResultSet routeResult = routeStatement.executeQuery(routeQuery);

            while (routeResult.next()) {
                String sourceIATA = routeResult.getString(1);
                String destinationIATA = routeResult.getString(2);

                Airport source = airports.stream().filter((e) -> Objects.equals(e.iata, sourceIATA)).findFirst().orElse(null);
                Airport destination = airports.stream().filter((e) -> Objects.equals(e.iata, destinationIATA)).findFirst().orElse(null);

                routes.add(new RouteRaw(source, destination));
            }
        } catch (SQLException e) {
            throw PersistenceDatabaseQueryException.queryError(routeQuery, e.getMessage());
        }

        this.routesRaw = routes;
        return routes;
    }

    @Override
    public Route getById(int id) {
        //if (routes != null) {
        //    return routes; // should it be filtered then?
        //}

        List<Airport> airports = persistence.getAirportService().getAirports();
        List<Airline> airlines = persistence.getAirlineService().getAirlines();

        Connection connection = persistence.getDatabaseProvider().getConnection();

        String routeQuery = "SELECT source, destination, airline FROM ais.routes WHERE id = ? LIMIT 1";
        try {
            PreparedStatement routeStatement = connection.prepareStatement(routeQuery);
            routeStatement.setInt(1, id);
            ResultSet routeResult = routeStatement.executeQuery();
            if (!routeResult.next()) {
                throw PersistenceDatabaseQueryException.resultError(routeQuery);
            }
            String sourceIATA = routeResult.getString(1);
            String destinationIATA = routeResult.getString(2);
            String airlineIATA = routeResult.getString(3);

            Airport source = airports.stream().filter((e) -> Objects.equals(e.iata, sourceIATA)).findFirst().orElse(null);
            Airport destination = airports.stream().filter((e) -> Objects.equals(e.iata, destinationIATA)).findFirst().orElse(null);
            Airline airline = airlines.stream().filter((e) -> Objects.equals(e.iata, airlineIATA)).findFirst().orElse(null);

            return new Route(id, source, destination, airline);

        } catch (SQLException e) {
            throw PersistenceDatabaseQueryException.queryError(routeQuery, e.getMessage());
        }
    }
}
