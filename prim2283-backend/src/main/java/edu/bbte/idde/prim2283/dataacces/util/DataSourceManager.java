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
        HikariConfig config = new HikariConfig();
        config.setJdbcUrl(PropertyProvider.getProperty("db.url"));
        config.setUsername(PropertyProvider.getProperty("db.username"));
        config.setPassword(PropertyProvider.getProperty("db.password"));
        config.setDriverClassName(PropertyProvider.getProperty("db.driverClassName"));
        config.setMaximumPoolSize(Integer.parseInt(PropertyProvider.getProperty("db.maximumPoolSize")));
        config.setConnectionTimeout(Integer.parseInt(PropertyProvider.getProperty("db.connectionTimeout")));
        config.setIdleTimeout(Long.parseLong(PropertyProvider.getProperty("db.idleTimeout")));
        config.setMaxLifetime(Long.parseLong(PropertyProvider.getProperty("db.maxLifetime")));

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
