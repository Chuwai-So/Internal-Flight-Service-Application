package persistence;

import datarecords.DiscountTimed;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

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
            employeeStatement.setInt(4, discountTimed.employee.id);
            employeeStatement.executeUpdate();
        } catch (SQLException e) {
            throw PersistenceDatabaseQueryException.queryError(query, e.getMessage());
        }
    }
}
