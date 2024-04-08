package persistence;

import datarecords.Route;

import java.sql.*;
import java.util.ArrayList;

public class FlightServiceImpl implements FlightService{

    @Override
    public ArrayList<Route> getRoutes() {
//        String selectRoutes = "SELECT * FROM Routes";
//        try (Connection con = DBProvider.getDataSource().getConnection();
//                    Statement stmt = con.createStatement()){
//
//            ArrayList<String> routes = new ArrayList();
//            ResultSet rs = stmt.executeQuery(selectRoutes);
//            while (rs.next()){
//                ArrayList<String> routeRaw = new ArrayList();
//
//                for(int i=0; i<6;i++) {
//                    routeRaw.add(rs.getString(i));//rs starts at 0 or 1?
//
//                }
//            }
////            for (String routeSplit: routes) {
////
////            }
//
//            }catch(SQLException e){
//
//            }

    return null;
    }
}
