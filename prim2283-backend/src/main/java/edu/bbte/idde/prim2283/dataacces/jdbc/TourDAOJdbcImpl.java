package edu.bbte.idde.prim2283.dataacces.jdbc;

import edu.bbte.idde.prim2283.dataacces.TourDAO;
import edu.bbte.idde.prim2283.dataacces.exceptions.*;
import edu.bbte.idde.prim2283.dataacces.util.DataSourceManager;
import edu.bbte.idde.prim2283.model.Tour;
import edu.bbte.idde.prim2283.service.exceptions.TourCreationException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TourDAOJdbcImpl implements TourDAO {
    private static final Logger logger = LoggerFactory.getLogger(TourDAOJdbcImpl.class);

    public TourDAOJdbcImpl() {
        createTableIfNotExists();
    }

    private void createTableIfNotExists() {
        String query = "CREATE TABLE IF NOT EXISTS Tours ("
                +
                "id INT AUTO_INCREMENT PRIMARY KEY, "
                +
                "name VARCHAR(255) NOT NULL, "
                +
                "startPlace VARCHAR(255), "
                +
                "endPlace VARCHAR(255), "
                +
                "startTime VARCHAR(255), "
                +
                "price DOUBLE,"
                +
                "lastUpdatedAt DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,"
                +
                ")";

        try (Connection conn = DataSourceManager.getConnection();
            Statement stmt = conn.createStatement()) {
            stmt.execute(query);

            ResultSet resultSet = stmt.executeQuery("SHOW TABLES LIKE 'Tours'");
            if (resultSet.next()) {
                logger.info("The Tours table already exists!");
            } else {
                logger.info("Tours table created successfully!");
            }
        } catch (SQLException e) {
            logger.error("Error in creating tours table!", e);
        }
    }

    @Override
    public void createTour(Tour tour) {
        String query = "INSERT INTO Tours(name, startPlace, endPlace, startTime, price, lastUpdatedAt) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = DataSourceManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, tour.getName());
            stmt.setString(2, tour.getStartPlace());
            stmt.setString(3, tour.getEndPlace());
            stmt.setString(4, tour.getStartTime());
            stmt.setDouble(5, tour.getPrice());
            stmt.setDate(6, new Date(System.currentTimeMillis()));

            int affectedRows = stmt.executeUpdate();
            if (affectedRows > 0) {
                try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                    if (generatedKeys.next()) {
                        tour.setId(generatedKeys.getInt(1));
                    }
                }
            }
            logger.info("New tour created successfully! {}", tour);
        } catch (SQLException e) {
            logger.error("Error in creating new tour! {}", tour, e);
            throw new TourCreationException("Error in creating new tour!", e);
        }
    }

    @Override
    public void updateTour(Tour tour) throws TourNotFoundException {
        String query = "UPDATE Tours SET name = ?, startPlace = ?, endPlace = ?, startTime = ?, price = ?, lastUpdatedAt = ? WHERE id = ?";

        try (Connection conn = DataSourceManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, tour.getName());
            stmt.setString(2, tour.getStartPlace());
            stmt.setString(3, tour.getEndPlace());
            stmt.setString(4, tour.getStartTime());
            stmt.setDouble(5, tour.getPrice());
            stmt.setInt(6, tour.getId());
            stmt.setDate(7, new Date(System.currentTimeMillis()));

            int rowsAffected = stmt.executeUpdate();

            if (rowsAffected == 0) {
                throw new TourNotFoundException("No tour found with ID: " + tour.getId());
            } else {
                logger.info("Tour updated successfully: {}", tour);
            }

        } catch (SQLException e) {
            logger.error("Error updating tour with ID: {}", tour.getId(), e);
            throw new UpdateTourException("Error updating tour!", e);
        }
    }

    @Override
    public void deleteTour(int id) throws TourNotFoundException {
        String query = "DELETE FROM Tours WHERE id = ?";

        try (Connection conn = DataSourceManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setInt(1, id);

            int affectedRows = stmt.executeUpdate();
            if (affectedRows == 0) {
                throw new TourNotFoundException("No tour found with ID: " + id);
            } else {
                logger.info("Tour with ID {} deleted successfully.", id);
            }
        } catch (SQLException e) {
            logger.error("Error deleting tour with ID: {}", id, e);
            throw new DeleteTourException("Error deleting tour!", e);
        }
    }

    @Override
    public Tour getTourById(int id) throws TourNotFoundException {
        String query = "SELECT * FROM Tours WHERE id = ?";

        try (Connection conn = DataSourceManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setInt(1, id);

            try (ResultSet resultSet = stmt.executeQuery()) {
                if (resultSet.next()) {
                    return getTour(resultSet);
                } else {
                    throw new TourNotFoundException("No tour found with ID: " + id);
                }
            }
        } catch (SQLException e) {
            logger.error("Error retrieving tour with ID: {}", id, e);
            throw new TourNotFoundException("Error retrieving tour!", e);
        }
    }

    @Override
    public List<Tour> getAllTours() {
        String query = "SELECT * FROM Tours";
        List<Tour> tours = new ArrayList<>();
        try (Connection conn = DataSourceManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query);
             ResultSet resultSet = stmt.executeQuery()) {

            while (resultSet.next()) {
                Tour tour = getTour(resultSet);

                tours.add(tour);
            }
        } catch (SQLException e) {
            logger.error("Error in getting all tours!", e);
            throw new TourRetrievalException("Error in getting all tours!", e);
        }
        return tours;
    }

    private static Tour getTour(ResultSet resultSet) throws SQLException {
        Tour tour = new Tour();
        tour.setId(resultSet.getInt("id"));
        tour.setName(resultSet.getString("name"));
        tour.setStartPlace(resultSet.getString("startPlace"));
        tour.setEndPlace(resultSet.getString("endPlace"));
        tour.setStartTime(resultSet.getString("startTime"));
        tour.setPrice(resultSet.getDouble("price"));
        tour.setLastUpdatedAt(resultSet.getTimestamp("lastUpdatedAt"));
        return tour;
    }

    @Override
    public int generateId() {
        return 0;
    }
}