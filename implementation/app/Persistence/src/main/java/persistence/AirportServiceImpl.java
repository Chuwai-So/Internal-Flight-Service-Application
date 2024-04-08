package persistence;

import datarecords.Airport;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class AirportServiceImpl implements AirportService {

    @Override
    public List<Airport> getAirports() {
        String selectAirports = "SELECT iata, name, country, longitude, latitude FROM Airports";
        try {
            Connection con = DatabaseProvider.getConnection();
            Statement stmt = con.createStatement();

            List<Airport> airports = new ArrayList<>();
            ResultSet rs = stmt.executeQuery(selectAirports);

            while (rs.next()) {
                airports.add(
                        new Airport(
                                rs.getString(0),
                                rs.getString(1),
                                rs.getString(2),
                                rs.getDouble(3),
                                rs.getDouble(4)
                        )
                );
            }

            return airports;
        } catch (PersistenceDatabaseConnectionException e) {
            return null;
        } catch (SQLException e) {
            return null;
        }
    }
}
