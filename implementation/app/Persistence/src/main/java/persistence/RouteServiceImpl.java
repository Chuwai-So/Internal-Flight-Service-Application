package persistence;

import datarecords.Airline;
import datarecords.Airport;
import datarecords.Route;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class RouteServiceImpl implements RouteService {
    private final Persistence persistence;

    RouteServiceImpl(Persistence persistence) {
        this.persistence = persistence;
    }

    @Override
    public List<Route> getRoutes(List<Airport> airports, List<Airline> airlines) {
        if (airports == null || airlines == null) {
            throw new IllegalArgumentException("Arguments missing");
        }

        Connection connection = persistence.getDatabaseProvider().getConnection();

        List<Route> routes = new ArrayList<>();

        String routeQuery = "SELECT id, source, destination, airline, codeshare FROM ais.routes ORDER BY id ASC";
        try {
            Statement routeStatement = connection.createStatement();
            ResultSet routeResult = routeStatement.executeQuery(routeQuery);

            while (routeResult.next()) {
                Integer id = routeResult.getInt(1);
                String sourceIATA = routeResult.getString(2);
                String destinationIATA = routeResult.getString(3);
                String airlineIATA = routeResult.getString(4);
                boolean codeshare = routeResult.getBoolean(5);

                Airport source = airports.stream().filter((e) -> Objects.equals(e.iata, sourceIATA)).findFirst().orElse(null);
                Airport destination = airports.stream().filter((e) -> Objects.equals(e.iata, destinationIATA)).findFirst().orElse(null);
                Airline airline = airlines.stream().filter((e) -> e.iata.equals(airlineIATA)).findFirst().orElse(null);

                routes.add(new Route(id, source, destination, airline, codeshare));
            }
        } catch (SQLException e) {
            throw PersistenceDatabaseQueryException.queryError(routeQuery);
        }

        return routes;
    }
}
