package persistence;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FlightPriceServiceImpl implements FlightPriceService {

    private final Persistence persistence;

    FlightPriceServiceImpl(Persistence persistence) {
        this.persistence = persistence;
    }

    @Override
    public void insertPPK(Double price, Double percentage, Integer employeeID) {

        Connection connection = persistence.getDatabaseProvider().getConnection();

        String insertTicketPriceQuery = "INSERT INTO ais.flight_prices (price_per_km_e, b_class_percentage, employee) VALUES (?, ?, ?)";

        try {
            PreparedStatement priceStatement = connection.prepareStatement(insertTicketPriceQuery);
            priceStatement.setDouble(1, price);
            priceStatement.setDouble(2, percentage);
            priceStatement.setInt(3, employeeID);
            priceStatement.executeUpdate();
        } catch (SQLException e) {
            throw PersistenceDatabaseQueryException.queryError(insertTicketPriceQuery, "FlightPriceServiceImpl");
        }

    }


    @Override
    public List<Double> getLatestPPK() {
        Connection connection = persistence.getDatabaseProvider().getConnection();
        List<Double> priceAndPercentage = new ArrayList<>();

        String priceQuery = "SELECT  price_per_km_e, b_class_percentage, created  FROM ais.flight_prices ORDER BY created DESC LIMIT 1";
        try {
            Statement priceStatement = connection.createStatement();
            ResultSet priceResultSet = priceStatement.executeQuery(priceQuery);

            System.out.println("got executed");


            while (priceResultSet.next()) {
                System.out.println(priceResultSet.getDouble(1));

                Double ppk = priceResultSet.getDouble(1);
                Double percentage = priceResultSet.getDouble(2);
                // ZonedDateTime created = ZonedDateTime.parse(priceResultSet.getString(3).replace(" ", "T"));
                // Employee employee = persistence.getEmployeeService().getById(priceResultSet.getInt(4));

                priceAndPercentage.add(ppk);
                priceAndPercentage.add(percentage);

            }
        } catch (SQLException e) {
            System.out.println(e);
            throw PersistenceDatabaseQueryException.queryError(priceQuery, "FlightpriceServiceImpl");
        }


        return priceAndPercentage;
    }
}
