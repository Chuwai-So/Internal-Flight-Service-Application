package persistence;

import datarecords.User;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;
import java.util.logging.Level;
import java.util.logging.Logger;

public class DatabaseProviderImpl implements DatabaseProvider {
    private Connection connection;

    public Connection getConnection() throws PersistenceDatabaseException {
        try {
            if (connection != null && !connection.isClosed()) return connection;
        } catch (SQLException exception) {
            Logger.getLogger(DatabaseProviderImpl.class.getName()).log(Level.SEVERE, "Connection is broken. Rebuilding...", exception);
        }

        return connection;
    }

    public void closeConnection() throws PersistenceDatabaseException {
        try {
            if (connection != null && !connection.isClosed()) connection.close();
            else throw PersistenceDatabaseConnectionException.terminationError();
            connection = null;
        } catch (SQLException exception) {
            throw PersistenceDatabaseConnectionException.terminationError();
        }
    }

    public void establishConnectionUnauthenticated() throws PersistenceDatabaseException {
        if (connection != null) closeConnection();

        Properties properties = properties();
        String url = url(properties);
        Properties params = paramsUnauthenticated(properties);

        try {
            connection = DriverManager.getConnection(url, params);
        } catch (SQLException exception) {
            throw PersistenceDatabaseConnectionException.connectionError();
        }

        System.out.println("Logged in unauthenticated");
    }

    public void establishConnectionAuthenticated(User user) throws PersistenceDatabaseException {
        if (connection != null) closeConnection();

        Properties properties = properties();
        String url = url(properties);
        Properties params = paramsAuthenticated(properties, user);

        try {
            connection = DriverManager.getConnection(url, params);
        } catch (SQLException exception) {
            throw PersistenceDatabaseConnectionException.connectionError();
        }

        System.out.println("Logged in authenticated");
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
        if (properties == null) throw PersistenceDatabaseConnectionException.configurationError();

        return "jdbc:postgresql://" + properties.getProperty("db.host") + ":" + properties.getProperty("db.port") + "/" + properties.getProperty("db.name");
    }

    private Properties paramsUnauthenticated(Properties properties) throws PersistenceDatabaseException {
        if (properties == null) throw PersistenceDatabaseConnectionException.configurationError();

        Properties params = new Properties();
        params.setProperty("user", properties.getProperty("db.username"));
        params.setProperty("password", properties.getProperty("db.password"));
        params.setProperty("ssl", properties.getProperty("db.ssl"));
        return params;
    }

    private Properties paramsAuthenticated(Properties properties, User user) throws PersistenceDatabaseException {
        if (properties == null) throw PersistenceDatabaseConnectionException.configurationError();

        Properties params = new Properties();
        params.setProperty("user", user.getUsername());
        params.setProperty("password", user.password);
        params.setProperty("ssl", properties.getProperty("db.ssl"));
        return params;
    }
}
