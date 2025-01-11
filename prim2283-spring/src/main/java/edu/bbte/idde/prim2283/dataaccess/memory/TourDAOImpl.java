package edu.bbte.idde.prim2283.dataaccess.memory;

import edu.bbte.idde.prim2283.dataaccess.TourDAO;
import edu.bbte.idde.prim2283.dataaccess.exceptions.TourCreationException;
import edu.bbte.idde.prim2283.dataaccess.exceptions.TourNotFoundException;
import edu.bbte.idde.prim2283.model.Participant;
import edu.bbte.idde.prim2283.model.Tour;
import edu.bbte.idde.prim2283.service.exceptions.TourRetrievalException;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

@Repository
@Profile("in-memory")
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
    public List<Tour> getAllTours() {
        List<Tour> allTours = new ArrayList<>(tours.values());
        if (allTours.isEmpty()) {
            return new ArrayList<>();
        }
        return allTours;
    }

    @Override
    public List<Tour> searchByName(String name) {
        List<Tour> matchingTours = new ArrayList<>();
        for (Tour tour : tours.values()) {
            if (tour.getName() != null && tour.getName().toLowerCase(Locale.ROOT)
                    .contains(name.toLowerCase(Locale.ROOT))) {
                matchingTours.add(tour);
            }
        }
        return matchingTours;
    }

    @Override
    public List<Participant> getParticipantsByTourId(int tourId) throws TourRetrievalException {
        return List.of();
    }

    @Override
    public Participant addParticipantToTour(int tourId, Participant participant) {
        return null;
    }

    @Override
    public void removeParticipantFromTour(int tourId, int participantId) {

    }

    @Override
    public int generateId() {
        return nextID.getAndIncrement();
    }
}