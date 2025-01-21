package edu.bbte.idde.prim2283.dataaccess.memory;

import edu.bbte.idde.prim2283.dataaccess.TourDAO;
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
@Profile("memory")
public class TourDAOImpl implements TourDAO {

    private final transient Map<Integer, Tour> tours = new ConcurrentHashMap<>();
    private final transient Map<Integer, List<Participant>> participants = new ConcurrentHashMap<>();
    private final transient AtomicInteger nextID = new AtomicInteger(1);
    private final transient AtomicInteger participantID = new AtomicInteger(1);

    @Override
    public void createTour(Tour tour) {
        tour.setId(generateId());
        tours.put(tour.getId(), tour);
        participants.put(tour.getId(), new ArrayList<>()); // Üres lista a résztvevők számára
    }

    @Override
    public void updateTour(Tour tour) {
        if (!tours.containsKey(tour.getId())) {
            throw new TourNotFoundException("Tour not found with ID: " + tour.getId());
        }
        tours.put(tour.getId(), tour);
    }

    @Override
    public void deleteTour(int id) {
        if (!tours.containsKey(id)) {
            throw new TourNotFoundException("Tour not found with ID: " + id);
        }
        tours.remove(id);
        participants.remove(id);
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
    public List<Participant> getParticipantsByTourId(int tourId) {
        if (!participants.containsKey(tourId)) {
            throw new TourRetrievalException("No participants found for tour ID: " + tourId);
        }
        return new ArrayList<>(participants.get(tourId));
    }

    @Override
    public Participant addParticipantToTour(int tourId, Participant participant) {
        if (!tours.containsKey(tourId)) {
            throw new TourNotFoundException("Tour not found with ID: " + tourId);
        }
        participant.setId(participantID.getAndIncrement());
        participants.get(tourId).add(participant);
        return participant;
    }

    @Override
    public void removeParticipantFromTour(int tourId, int participantId) {
        if (!participants.containsKey(tourId)) {
            throw new TourRetrievalException("No participants found for tour ID: " + tourId);
        }
        List<Participant> tourParticipants = participants.get(tourId);
        tourParticipants.removeIf(participant -> participant.getId() == participantId);
    }

    @Override
    public int generateId() {
        return nextID.getAndIncrement();
    }
}
