package edu.bbte.idde.prim2283.dataacces.util;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Properties;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class DataSourceManager {
    private static final HikariDataSource hikariDataSource;
    private static final Logger logger = LoggerFactory.getLogger(DataSourceManager.class);

    static {
        Properties properties = new Properties();
        try (InputStream input = Thread.currentThread().getContextClassLoader()
                        .getResourceAsStream("application.properties")) {
            if (input == null) {
                logger.error("application.properties file not found. Using default configuration.");
            } else {
                properties.load(input);
            }
        } catch (IOException e) {
            logger.error("Error loading application.properties. Using default configuration.", e);
        }

        HikariConfig config = new HikariConfig();
        config.setJdbcUrl(properties.getProperty("db.url", "jdbc:mysql://localhost:3306/idde"));
        config.setUsername(properties.getProperty("db.username", "root"));
        config.setPassword(properties.getProperty("db.password", "root"));
        config.setDriverClassName("com.mysql.jdbc.Driver");
        config.setMaximumPoolSize(Integer.parseInt(properties.getProperty("db.maximumPoolSize", "10")));
        config.setConnectionTimeout(Long.parseLong(properties.getProperty("db.connectionTimeout", "30000")));
        config.setIdleTimeout(Long.parseLong(properties.getProperty("db.idleTimeout", "600000")));
        config.setMaxLifetime(Long.parseLong(properties.getProperty("db.maxLifetime", "1800000")));

        hikariDataSource = new HikariDataSource(config);
        logger.info("HikariCP DataSource initialized successfully.");
    }

    private DataSourceManager() {
    }

    public static Connection getConnection() throws SQLException {
        return hikariDataSource.getConnection();
    }

    public static void closeConnection() {
        if (hikariDataSource != null && !hikariDataSource.isClosed()) {
            hikariDataSource.close();
        }
    }
}
