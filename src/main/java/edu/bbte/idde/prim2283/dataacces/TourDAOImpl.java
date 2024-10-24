package edu.bbte.idde.prim2283.dataacces;

import edu.bbte.idde.prim2283.dataacces.exceptions.TourNotFoundException;
import edu.bbte.idde.prim2283.model.Tour;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TourDAOImpl implements TourDAO {

    private final Map<Integer, Tour> tours = new HashMap<>();
    private int nextID = 1;

    @Override
    public void createTour(Tour tour) {
        tour.setID(generateId());
        tours.put(tour.getID(), tour);
    }

    @Override
    public void updateTour(Tour tour) {
        int id = tour.getID();
        if (!tours.containsKey(id)) {
            throw new TourNotFoundException("Tour not found with ID: " + id);
        }
        tours.put(id, tour);
    }

    @Override
    public void deleteTour(int id) {
        if (!tours.containsKey(id)) {
            throw new TourNotFoundException("Tour not found with ID: " + id);
        }
        tours.remove(id);
    }

    @Override
    public Tour getTourById(int id) {
        if (!tours.containsKey(id)) {
            throw new TourNotFoundException("Tour not found with ID: " + id);
        }
        return tours.get(id);
    }

    @Override
    public List<Tour> getAllTours() {
        return new ArrayList<>(tours.values());
    }

    @Override
    public int generateId() {
        return nextID++;
    }
}