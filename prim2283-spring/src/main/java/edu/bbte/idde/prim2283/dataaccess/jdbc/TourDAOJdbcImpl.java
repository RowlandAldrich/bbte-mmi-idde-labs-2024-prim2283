package edu.bbte.idde.prim2283.dataaccess.jdbc;

import edu.bbte.idde.prim2283.dataaccess.TourDAO;
import edu.bbte.idde.prim2283.dataaccess.exceptions.TourCreationException;
import edu.bbte.idde.prim2283.dataaccess.exceptions.TourNotFoundException;
import edu.bbte.idde.prim2283.model.Participant;
import edu.bbte.idde.prim2283.model.Tour;
import edu.bbte.idde.prim2283.service.exceptions.TourRetrievalException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Profile;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
@Profile("jdbc")
public class TourDAOJdbcImpl implements TourDAO {
    private static final Logger logger = LoggerFactory.getLogger(TourDAOJdbcImpl.class);
    private final JdbcTemplate jdbcTemplate;

    public TourDAOJdbcImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
        createTableTourIfNotExists();
        createTableParticipantsIfNotExists();
    }

    private void createTableTourIfNotExists() {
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
                "price DOUBLE"
                +
                ")";
        jdbcTemplate.execute(query);
    }

    private void createTableParticipantsIfNotExists() {
        String query = "CREATE TABLE IF NOT EXISTS Participants ("
                +
                "id INT AUTO_INCREMENT PRIMARY KEY, "
                +
                "participantName VARCHAR(255) NOT NULL, "
                +
                "age INT NOT NULL, "
                +
                "tourId INT, "
                +
                "FOREIGN KEY (tourId) REFERENCES Tours(id) ON DELETE CASCADE "
                +
                ")";
        jdbcTemplate.execute(query);
    }

    @Override
    public void createTour(Tour tour) {
        String query = "INSERT INTO Tours(name, startPlace, endPlace, startTime, price) VALUES (?, ?, ?, ?, ?)";

        try (Connection connection = jdbcTemplate.getDataSource().getConnection();
             PreparedStatement ps = connection.prepareStatement(query, new String[]{"id"})) {

            ps.setString(1, tour.getName());
            ps.setString(2, tour.getStartPlace());
            ps.setString(3, tour.getEndPlace());
            ps.setString(4, tour.getStartTime());
            ps.setDouble(5, tour.getPrice());
            ps.executeUpdate();

            try (ResultSet generatedKeys = ps.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    tour.setId(generatedKeys.getInt(1));
                }
            } catch (TourCreationException | SQLException e) {
                logger.error("Failed!");
            }
        } catch (TourCreationException | SQLException e) {
            logger.error("Failed to create tour", e);
        }
    }

    @Override
    public void updateTour(Tour tour) throws TourNotFoundException {
        String query = "UPDATE Tours SET name = ?, startPlace = ?, endPlace = ?, startTime = ?, price = ? WHERE id = ?";
        int rowsAffected = jdbcTemplate.update(query, tour.getName(), tour.getStartPlace(),
                tour.getEndPlace(), tour.getStartTime(), tour.getPrice(), tour.getId());
        if (rowsAffected == 0) {
            throw new TourNotFoundException("No tour found with ID: " + tour.getId());
        }
    }

    @Override
    public void deleteTour(int id) throws TourNotFoundException {
        String query = "DELETE FROM Tours WHERE id = ?";
        int rowsAffected = jdbcTemplate.update(query, id);
        if (rowsAffected == 0) {
            throw new TourNotFoundException("No tour found with ID: " + id);
        }
    }

    @Override
    public Tour getTourById(int id) throws TourNotFoundException {
        String query = "SELECT * FROM Tours WHERE id = ?";
        try {
            return jdbcTemplate.queryForObject(query, getRowMapper(), id);
        } catch (org.springframework.dao.EmptyResultDataAccessException e) {
            throw new TourNotFoundException("No tour found with ID: " + id);
        }
    }

    @Override
    public List<Tour> getAllTours() {
        String query = "SELECT * FROM Tours";
        return jdbcTemplate.query(query, getRowMapper());
    }

    @Override
    public List<Tour> searchByName(String name) {
        String query = "SELECT * FROM Tours WHERE name LIKE ?";
        return jdbcTemplate.query(query, getRowMapper(), "%" + name + "%");
    }

    @Override
    public List<Participant> getParticipantsByTourId(int tourId) throws TourRetrievalException {
        String query = "SELECT * FROM Participants WHERE tourId = ?";
        return jdbcTemplate.query(query, getParticipantRowMapper(), tourId);
    }

    @Override
    public Participant addParticipantToTour(int tourId, Participant participant) {
        String query = "INSERT INTO Participants(participantName, age, tourId) VALUES (?, ?, ?)";

        try (Connection connection = jdbcTemplate.getDataSource().getConnection();
             PreparedStatement ps = connection.prepareStatement(query, new String[]{"id"})) {

            ps.setString(1, participant.getParticipantName());
            ps.setInt(2, participant.getAge());
            ps.setInt(3, tourId);
            ps.executeUpdate();

            try (ResultSet generatedKeys = ps.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    participant.setId(generatedKeys.getInt(1));
                }
            }
        } catch (SQLException e) {
            logger.error("Failed to add participant to tour with ID: " + tourId, e);
        }

        Tour tour = new Tour();
        tour.setId(tourId);
        participant.setTour(tour);

        return participant;
    }

    @Override
    public void removeParticipantFromTour(int tourId, int participantId) {
        String query = "DELETE FROM Participants WHERE id = ? AND tourId = ?";
        int rowsAffected = jdbcTemplate.update(query, participantId, tourId);
        if (rowsAffected == 0) {
            throw new TourRetrievalException("No participant found with ID: "
                    + participantId + " for tour ID: " + tourId);
        }
    }

    private RowMapper<Tour> getRowMapper() {
        return (resultSet, i) -> {
            Tour tour = new Tour();
            tour.setId(resultSet.getInt("id"));
            tour.setName(resultSet.getString("name"));
            tour.setStartPlace(resultSet.getString("startPlace"));
            tour.setEndPlace(resultSet.getString("endPlace"));
            tour.setStartTime(resultSet.getString("startTime"));
            tour.setPrice(resultSet.getDouble("price"));
            return tour;
        };
    }

    private RowMapper<Participant> getParticipantRowMapper() {
        return (resultSet, i) -> {
            Participant participant = new Participant();
            participant.setId(resultSet.getInt("id"));
            participant.setParticipantName(resultSet.getString("participantName"));
            participant.setAge(resultSet.getInt("age"));

            Tour tour = new Tour();
            tour.setId(resultSet.getInt("tourId"));
            participant.setTour(tour);

            return participant;
        };
    }

    @Override
    public int generateId() {
        return 0;
    }
}