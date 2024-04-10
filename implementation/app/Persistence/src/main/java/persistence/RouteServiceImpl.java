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
        String selectRoutes = "SELECT id, source, destination, airline, codeshare, equipments FROM Routes";
        String selectAirports = "SELECT source, destination, airline FROM Airports";
        try {
            Connection connection = DatabaseProvider.getConnection();
            Statement statement = connection.createStatement();

            AirportServiceImpl airportsServiceImpl = new AirportServiceImpl();
            List<Airport> airports = airportsServiceImpl.getAirports();

            List<Route> routes = new ArrayList();
            AirlineServiceImpl airlineServiceImpl = new AirlineServiceImpl();

            List<Airline> airlines = airlineServiceImpl.getAirlines();
            ResultSet rs = statement.executeQuery(selectRoutes);
            while (rs.next()) {
                String iata = rs.getString(1);
                String iada = rs.getString(3);
                Airport airport = airports.stream().filter((a) -> a.iata.equals(iata)).findFirst().orElse(null);
                Airline airline = airlines.stream().filter(a -> a.aida.equals(iada)).findFirst().orElse(null);
                routes.add(new Route(rs.getInt(0), airport, airport, airline, rs.getBoolean(4), (List) rs.getArray(5)));
            }
            return routes;
        } catch (SQLException e) {
            return null;
        } catch (PersistenceDatabaseConnectionException e) {
            return null;
        }
    }
}
