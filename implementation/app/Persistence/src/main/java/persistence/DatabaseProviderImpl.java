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
    private User user;

    public Connection getConnection() throws PersistenceDatabaseException {
        try {
            if (connection != null && !connection.isClosed()) return connection;
        } catch (SQLException exception) {
            Logger.getLogger(DatabaseProviderImpl.class.getName()).log(Level.SEVERE, "Connection is broken. Rebuilding...", exception);
            if (user != null) establishConnectionAuthenticated(user);
            else establishConnectionUnauthenticated();
        }

        return connection;
    }

    public void closeConnection() throws PersistenceDatabaseException {
        try {
            if (connection != null && !connection.isClosed()) connection.close();
            else throw PersistenceDatabaseConnectionException.terminationError();
            connection = null;
            user = null;
        } catch (SQLException exception) {
            throw PersistenceDatabaseConnectionException.terminationError();
        }
    }

    public void establishConnectionUnauthenticated() throws PersistenceDatabaseException {
        Properties properties = properties();
        String url = url(properties);
        Properties params = paramsUnauthenticated(properties);

        try {
            Connection newConnection = DriverManager.getConnection(url, params);
            if (connection != null) closeConnection();
            connection = newConnection;
            user = null;
        } catch (SQLException exception) {
            throw PersistenceDatabaseConnectionException.connectionError();
        }

        System.out.println("Logged in unauthenticated");
    }

    public void establishConnectionAuthenticated(User user) throws PersistenceDatabaseException {
        Properties properties = properties();
        String url = url(properties);
        Properties params = paramsAuthenticated(properties, user);

        try {
            Connection newConnection = DriverManager.getConnection(url, params);
            if (connection != null) closeConnection();
            connection = newConnection;
            this.user = user;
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
