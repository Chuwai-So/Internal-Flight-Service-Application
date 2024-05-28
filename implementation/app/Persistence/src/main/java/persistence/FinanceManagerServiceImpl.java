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

        String query = "INSERT INTO ais.discounts_timed (id, percentage, delta, timeframe, employee) VALUES (?,?,?,?,?)";
        try {
            PreparedStatement employeeStatement = connection.prepareStatement(query);
            employeeStatement.setInt(1, discountTimed.id);
            employeeStatement.setDouble(2, discountTimed.percentage);
            employeeStatement.setInt(3, (int) discountTimed.delta);
            // set timestamp???
            employeeStatement.setInt(5, discountTimed.employee.id);
            employeeStatement.executeUpdate();
        } catch (SQLException e) {
            throw PersistenceDatabaseQueryException.queryError(query, e.getMessage());
        }
    }
}
