package edu.bbte.idde.prim2283.dataaccess.jdbc;

import edu.bbte.idde.prim2283.dataaccess.TourDAO;
import edu.bbte.idde.prim2283.dataaccess.exceptions.TourNotFoundException;
import edu.bbte.idde.prim2283.model.Tour;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Profile;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@Profile("jdbc")
public class TourDAOJdbcImpl implements TourDAO {
    private static final Logger logger = LoggerFactory.getLogger(TourDAOJdbcImpl.class);
    private final JdbcTemplate jdbcTemplate;

    public TourDAOJdbcImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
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
                "price DOUBLE"
                +
                ")";
        jdbcTemplate.execute(query);
    }

    @Override
    public void createTour(Tour tour) {
        String query = "INSERT INTO Tours(name, startPlace, endPlace, startTime, price) VALUES (?, ?, ?, ?, ?)";
        jdbcTemplate.update(query, tour.getName(), tour.getStartPlace(),
                tour.getEndPlace(), tour.getStartTime(), tour.getPrice());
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

    @Override
    public int generateId() {
        return 0;
    }
}