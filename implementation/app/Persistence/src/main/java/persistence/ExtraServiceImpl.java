package persistence;

import datarecords.Extra;
import datarecords.ExtraType;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ExtraServiceImpl implements ExtraService {

    private final Persistence persistence;

    ExtraServiceImpl(Persistence persistence) {
        this.persistence = persistence;
    }

    @Override
    public List<Extra> getExtraByTicketId(int id) {

        Connection connection = persistence.getDatabaseProvider().getConnection();

        List<Extra> extras = new ArrayList<>();

        String extraQuery = "SELECT extra, price FROM ais.ticket_extras JOIN ais.extras ON ais.extras.name = ais.ticket_extras.extra WHERE ticket = ?";
        try {
            PreparedStatement extraStatement = connection.prepareStatement(extraQuery);
            extraStatement.setInt(1, id);
            ResultSet extraResultSet = extraStatement.executeQuery();

            

            while (extraResultSet.next()) {
                String name = extraResultSet.getString(1);
                double price = extraResultSet.getDouble(2);

                extras.add(new Extra(price, ExtraType.valueOf(name.toUpperCase())));
            }
        } catch (SQLException e) {
            throw PersistenceDatabaseQueryException.queryError(extraQuery, e.getMessage());
        }

        return extras;
    }

    @Override
    public ExtraType getExtraType() {
        return null;
    }
}
