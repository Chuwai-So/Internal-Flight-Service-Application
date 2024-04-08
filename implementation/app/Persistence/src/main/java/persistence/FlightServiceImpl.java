package persistence;

import datarecords.Route;

import java.util.List;

public class FlightServiceImpl implements FlightService {

    @Override
    public List<Route> getRoutes() {
        //     String selectRoutes = "SELECT name, city, country, iata, icao, latitude, longitude, altitude, timezone FROM Routes";
        //     try (Connection con = DatabaseProvider.getConnection();
        //          Statement stmt = con.createStatement()) {
//
        //         List<String> routes = new ArrayList();
        //         ResultSet rs = stmt.executeQuery(selectRoutes);
        //         while (rs.next()) {
        //             ArrayList<String> routeRaw = new ArrayList();
//
        //             for (int i = 0; i < 6; i++) {
        //                 routeRaw.add(rs.getString(i));//rs starts at 0 or 1?
//
        //             }
        //             Route route = new Route(Integer.parseInt(routeRaw.get(0)), (Airport) routeRaw.get(1), routeRaw.get(2), routeRaw.get(3), routeRaw.get(4), routeRaw.get(5));
        //         }
// //           for (String routeSplit: routes) {
////
// //           }
//
        //     } catch (SQLException e) {
//
        //     }
//
        return null;
    }
}
