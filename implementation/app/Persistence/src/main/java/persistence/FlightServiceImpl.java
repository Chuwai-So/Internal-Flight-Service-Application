package persistence;

import datarecords.Route;

import java.sql.Array;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.ArrayList;

public class FlightServiceImpl implements FlightService{

    @Override
    public ArrayList<Route> getRoutes() {
//        String selectRoutes = "SELECT * FROM Routes";
//        try (Connection con = datasource.getConnection()){
//            ArrayList<String> routes = new ArrayList();
//            routes = selectRoutes.executeSelect();
//            for (String route: routes){
//                ArrayList<String> = route.split();
//            }
//
//        }
    return null;
    }
}
