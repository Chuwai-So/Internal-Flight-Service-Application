package persistence;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;
import java.util.logging.Level;
import java.util.logging.Logger;

public class DatabaseProvider {
    private static Connection connection;

    public static Connection getConnection() throws PersistenceDatabaseConnectionException {
        try {
            if (connection != null && !connection.isClosed()) return connection;
        } catch (SQLException exception) {
            Logger.getLogger(DatabaseProvider.class.getName()).log(Level.SEVERE, "Connection is broken. Rebuilding...", exception);
        }

        Properties properties = properties();
        String url = url(properties);

        try {
            connection = DriverManager.getConnection(url);
        } catch (SQLException exception) {
            throw PersistenceDatabaseConnectionException.connectionError();
        }

        return connection;
    }

    public static void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) connection.close();
        } catch (SQLException exception) {
            Logger.getLogger(DatabaseProvider.class.getName()).log(Level.SEVERE, "Connection could not be closed.", exception);
        }
    }

    private static Properties properties() {
        Properties properties = new Properties();

        try (FileInputStream fileInputStream = new FileInputStream("../../../../../application.properties")) {
            properties.load(fileInputStream);
        } catch (IOException exception) {
            Logger.getLogger(DatabaseProvider.class.getName()).log(Level.SEVERE, "Connection to database could not be established.", exception);
        }

        return properties;
    }

    private static String url(Properties properties) {
        return "jdbc:postgresql://" + properties.getProperty("db.username") + ":" + properties.getProperty("db.password") + "@" + properties.getProperty("db.host") + ":" + properties.getProperty("db.port") + "/" + properties.getProperty("db.name") + "/" + properties.getProperty("db.schema");
    }
}
