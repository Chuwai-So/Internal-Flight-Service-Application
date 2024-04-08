package persistence;

import datarecords.Airport;

import java.util.List;

public class AirportServiceImpl implements AirportService {

    @Override
    public List<Airport> getAirports() {
        // String selectAirports = "SELECT  FROM Airports";
        // try (Connection con = DBProvider.getDataSource().getConnection();
        //      Statement stmt = con.createStatement()) {
//
        //     List<String> airports = new ArrayList();
        //     ResultSet rs = stmt.executeQuery(selectAirports);
        //     while (rs.next()) {
        //         List<String> airportsRaw = new ArrayList();
        //         for (Airport airport : rs.getString {
//
        //         }
        //         for (int i = 0; i < 5; i++) {
        //             airportsRaw.add(rs.getString(i));//rs starts at 0 or 1?
        //         }
        //         Route route = new Route(Integer.parseInt(routeRaw.get(0)), (Airport) routeRaw.get(1), routeRaw.get(2), routeRaw.get(3), routeRaw.get(4), routeRaw.get(5));
        //     }
//     //       for (String routeSplit: routes) {
////
//     //       }
//
        // } catch (SQLException e) {
//
        // }
        return null;
    }
}
