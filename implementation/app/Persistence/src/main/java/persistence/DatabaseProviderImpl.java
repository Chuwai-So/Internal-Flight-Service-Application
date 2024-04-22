package persistence;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;
import java.util.logging.Level;
import java.util.logging.Logger;

public class DatabaseProviderImpl implements DatabaseProvider {
    private static Connection connection;

    public Connection getConnection() throws PersistenceDatabaseException {
        try {
            if (connection != null && !connection.isClosed()) return connection;
        } catch (SQLException exception) {
            Logger.getLogger(DatabaseProviderImpl.class.getName()).log(Level.SEVERE, "Connection is broken. Rebuilding...", exception);
        }

        Properties properties = properties();
        String url = url(properties);
        Properties params = params(properties);

        try {
            connection = DriverManager.getConnection(url, params);
        } catch (SQLException exception) {
            throw PersistenceDatabaseConnectionException.connectionError();
        }

        return connection;
    }

    public void closeConnection() throws PersistenceDatabaseException {
        try {
            if (connection != null && !connection.isClosed()) connection.close();
            else throw PersistenceDatabaseConnectionException.terminationError();
        } catch (SQLException exception) {
            throw PersistenceDatabaseConnectionException.terminationError();
        }
    }

    private Properties properties() throws PersistenceDatabaseException {
        Properties properties = new Properties();


        try {
            InputStream fileInputStream = DatabaseProviderImpl.class.getClassLoader().getResourceAsStream("application.properties");
            properties.load(fileInputStream);
        } catch (IOException exception) {
            throw PersistenceDatabaseConnectionException.configurationError();
        }

        return properties;
    }

    private String url(Properties properties) throws PersistenceDatabaseException {
        if (properties == null) {
            throw PersistenceDatabaseConnectionException.configurationError();
        }

        return "jdbc:postgresql://" + properties.getProperty("db.host") + ":" + properties.getProperty("db.port") + "/" + properties.getProperty("db.name");
    }

    private Properties params(Properties properties) throws PersistenceDatabaseException {
        if (properties == null) {
            throw PersistenceDatabaseConnectionException.configurationError();
        }

        Properties params = new Properties();
        params.setProperty("user", properties.getProperty("db.username"));
        params.setProperty("password", properties.getProperty("db.password"));
        params.setProperty("ssl", properties.getProperty("db.ssl"));
        return params;
    }
}
