package persistence;

import datarecords.DiscountGlobal;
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
    public void insertTimedDiscount(DiscountTimed discountTimed) throws PersistenceDatabaseQueryException {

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
    public List<DiscountTimed> getCurrentTimedDiscounts() {
        Connection connection = persistence.getDatabaseProvider().getConnection();
        String discountQuery = "SELECT * FROM ais.discounts_timed";
        try {
            Statement discountStatement = connection.createStatement();
            ResultSet resultSet = discountStatement.executeQuery(discountQuery);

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

    @Override
    public void insertGlobalDiscount(DiscountGlobal discountGlobal) throws PersistenceDatabaseQueryException {

        Connection connection = persistence.getDatabaseProvider().getConnection();
        String query = "INSERT INTO ais.discounts_global(percentage, \"from\", until, employee) VALUES (?,?,?,?)";
        try {
            PreparedStatement employeeStatement = connection.prepareStatement(query);
            employeeStatement.setDouble(1, discountGlobal.percentage);
            employeeStatement.setDate(2, Date.valueOf(discountGlobal.from));
            employeeStatement.setDate(3, Date.valueOf(discountGlobal.until));
            employeeStatement.setInt(4, discountGlobal.employeeId);
            employeeStatement.executeUpdate();
        } catch (SQLException e) {
            throw PersistenceDatabaseQueryException.queryError(query, e.getMessage());
        }
    }

    @Override
    public List<DiscountGlobal> getCurrentGlobalDiscounts() {
        Connection connection = persistence.getDatabaseProvider().getConnection();
        String discountQuery = "SELECT * FROM ais.discounts_global";
        try {
            Statement discountStatement = connection.createStatement();
            ResultSet resultSet = discountStatement.executeQuery(discountQuery);

            List<DiscountGlobal> finalReturn = new ArrayList<>();
            while (resultSet.next()) {
                DiscountGlobal discountGlobal = new DiscountGlobal(resultSet.getInt("id"), resultSet.getInt("percentage"), resultSet.getDate("from").toLocalDate(), resultSet.getDate("until").toLocalDate(), resultSet.getInt("employee"));
                finalReturn.add(discountGlobal);
            }
            return finalReturn;
        } catch (SQLException e) {
            throw PersistenceDatabaseQueryException.queryError(discountQuery, e.getMessage());
        }
    }

    @Override
    public void deleteSelectedGlobalDiscount(DiscountGlobal discountGlobal) {
        Connection connection = persistence.getDatabaseProvider().getConnection();
        String deleteQuery = "delete from ais.discounts_global where id = ?";
        try {
            PreparedStatement deleteStatement = connection.prepareStatement(deleteQuery);
            deleteStatement.setInt(1, discountGlobal.id);
            deleteStatement.executeUpdate();
        } catch (SQLException e) {
            throw PersistenceDatabaseQueryException.queryError(deleteQuery, e.getMessage());
        }
    }
}
