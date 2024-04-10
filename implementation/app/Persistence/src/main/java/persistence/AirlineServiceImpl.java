package persistence;

import datarecords.Airline;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class AirlineServiceImpl implements AirlineService {

    @Override
    public List<Airline> getAirlines() {
        String selectAirlines = "SELECT aida, name, icao, callsign, country FROM Airlines";
        try {
            Connection con = DatabaseProvider.getConnection();
            Statement stmt = con.createStatement();

            List<Airline> airlines = new ArrayList<>();
            ResultSet rs = stmt.executeQuery(selectAirlines);

            while (rs.next()) {
                airlines.add(
                        new Airline(
                                rs.getString(0),
                                rs.getString(1),
                                rs.getString(2),
                                rs.getString(3),
                                rs.getString(4)
                        )
                );
            }

            return airlines;
        } catch (PersistenceDatabaseConnectionException e) {
            return null;
        } catch (SQLException e) {
            return null;
        }
    }
}
