package edu.bbte.idde.prim2283.dataacces;

import edu.bbte.idde.prim2283.dataacces.exceptions.TourCreationException;
import edu.bbte.idde.prim2283.dataacces.exceptions.TourNotFoundException;
import edu.bbte.idde.prim2283.dataacces.exceptions.TourRetrievalException;
import edu.bbte.idde.prim2283.model.Tour;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

public class TourDAOImpl implements TourDAO {

    private final transient Map<Integer, Tour> tours = new ConcurrentHashMap<>();
    private final transient AtomicInteger nextID = new AtomicInteger(1);

    @Override
    public void createTour(Tour tour) {
        try {
            tour.setId(generateId());
            tours.put(tour.getId(), tour);
        } catch (TourCreationException e) {
            throw new TourCreationException("Error in creating tour!", e);
        }
    }

    @Override
    public void updateTour(Tour tour) {
        int id = tour.getId();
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
    public List<Tour> getAllTours() throws TourRetrievalException {
        List<Tour> allTours = new ArrayList<>(tours.values());
        if (allTours.isEmpty()) {
            throw new TourRetrievalException("No tours found.");
        }
        return allTours;
    }

    @Override
    public int generateId() {
        return nextID.getAndIncrement();
    }
}