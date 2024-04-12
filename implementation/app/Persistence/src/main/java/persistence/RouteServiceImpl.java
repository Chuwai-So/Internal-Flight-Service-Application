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

public class RouteServiceImpl implements RouteService {

    @Override
    public List<Route> getRoutes() {
        String selectRoutes = "SELECT id, source, destination, airline, codeshare FROM ais.routes";

        try {
            Connection connection = DatabaseProvider.getConnection();
            Statement statement = connection.createStatement();

            AirportServiceImpl airportsServiceImpl = new AirportServiceImpl();
            List<Airport> airports = airportsServiceImpl.getAirports();

            List<Route> routes = new ArrayList<>();
            AirlineServiceImpl airlineServiceImpl = new AirlineServiceImpl();

            List<Airline> airlines = airlineServiceImpl.getAirlines();
            ResultSet resultSet = statement.executeQuery(selectRoutes);

            while (resultSet.next()) {
                String airportIATA = resultSet.getString(1);
                String airlineIATA = resultSet.getString(3);

                Airport airport = airports.stream().filter((e) -> e.iata.equals(airportIATA)).findFirst().orElse(null);
                Airline airline = airlines.stream().filter((e) -> e.iata.equals(airlineIATA)).findFirst().orElse(null);

                routes.add(new Route(resultSet.getInt(0), airport, airport, airline, resultSet.getBoolean(4)));
            }
            return routes;
        } catch (SQLException e) {
            return null;
        } catch (PersistenceDatabaseConnectionException e) {
            return null;
        }
    }
}
