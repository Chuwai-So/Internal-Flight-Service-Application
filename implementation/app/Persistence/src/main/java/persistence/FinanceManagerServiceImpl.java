package persistence;

import datarecords.DiscountTimed;
import datarecords.DiscountTimedTimeframe;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FinanceManagerServiceImpl implements FinanceManagerService {

    private final Persistence persistence;

    public FinanceManagerServiceImpl(Persistence persistence) {
        this.persistence = persistence;
    }

    @Override
    public void insertTimedDiscount(DiscountTimed discountTimed) {

        Connection connection = persistence.getDatabaseProvider().getConnection();
        //delete old discount
        String deleteQuery = "DELETE from ais.discounts_timed WHERE timeframe::text = ?";
        try {
            PreparedStatement deleteStatement = connection.prepareStatement(deleteQuery);
            deleteStatement.setString(1, discountTimed.timeframe.toString().toUpperCase());
            deleteStatement.executeUpdate();
        } catch (SQLException e) {
            throw PersistenceDatabaseQueryException.queryError(deleteQuery, e.getMessage());
        }

        //Insert new discount
        String query = "INSERT INTO ais.discounts_timed (percentage, delta, timeframe, employee) VALUES (?,?,?::ais.discount_timeframe,?)";
        try {
            PreparedStatement employeeStatement = connection.prepareStatement(query);
            employeeStatement.setDouble(1, discountTimed.percentage);
            employeeStatement.setInt(2, (int) discountTimed.delta);
            employeeStatement.setString(3, discountTimed.timeframe.toString().toUpperCase());
            employeeStatement.setInt(4, discountTimed.employeeId);
            employeeStatement.executeUpdate();
        } catch (SQLException e) {
            throw PersistenceDatabaseQueryException.queryError(query, e.getMessage());
        }
    }

    @Override
    public List<DiscountTimed> getCurrentDiscounts() {
        Connection connection = persistence.getDatabaseProvider().getConnection();
        String discountQuery = "SELECT * FROM ais.discounts_timed";
        try {
            Statement discountStatement = connection.createStatement();
            ResultSet resultSet = discountStatement.executeQuery(discountQuery);
            System.out.println(resultSet);

            List<DiscountTimed> finalReturn = new ArrayList<>();
            while (resultSet.next()) {
                DiscountTimedTimeframe timeframe;
                if (resultSet.getString("timeframe").equals("AFTER")) {
                    timeframe = DiscountTimedTimeframe.AFTER;
                } else {
                    timeframe = DiscountTimedTimeframe.BEFORE;
                }
                DiscountTimed discountTimed = new DiscountTimed(resultSet.getInt("id"), resultSet.getDouble("percentage"), resultSet.getDouble("delta"), timeframe, resultSet.getInt("employee"));
                finalReturn.add(discountTimed);
            }
            return finalReturn;
        } catch (SQLException e) {
            throw PersistenceDatabaseQueryException.queryError(discountQuery, e.getMessage());
        }
    }
}
