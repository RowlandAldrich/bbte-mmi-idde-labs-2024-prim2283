package edu.bbte.idde.prim2283.service;

import edu.bbte.idde.prim2283.dataaccess.TourRepository;
import edu.bbte.idde.prim2283.model.Participant;
import edu.bbte.idde.prim2283.model.Tour;
import edu.bbte.idde.prim2283.service.exceptions.TourRetrievalException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Profile("jpa")
public class TourServiceJpaImpl implements TourService {
    private final TourRepository tourRepository;

    @Autowired
    public TourServiceJpaImpl(TourRepository tourRepository) {
        this.tourRepository = tourRepository;
    }

    @Override
    public void createTour(Tour tour) {
        tourRepository.save(tour);
    }

    @Override
    public Tour getTourById(int id) {
        return tourRepository.findById(id)
                .orElseThrow(() -> new TourRetrievalException("Tour not found with ID: " + id));
    }

    @Override
    public List<Tour> getAllTours() throws TourRetrievalException {
        return tourRepository.findAll();
    }

    @Override
    public void updateTour(Tour tour) {
        if (!tourRepository.existsById(tour.getId())) {
            throw new TourRetrievalException("Tour not found with ID: " + tour.getId());
        }
        tourRepository.save(tour);
    }

    @Override
    public void deleteTour(int id) {
        if (!tourRepository.existsById(id)) {
            throw new TourRetrievalException("Tour not found with ID: " + id);
        }
        tourRepository.deleteById(id);
    }

    @Override
    public List<Tour> searchByName(String name) {
        return tourRepository.findByName(name);
    }

    @Override
    public List<Participant> getParticipantsByTourId(int tourId) throws TourRetrievalException {
        Tour tour = tourRepository.findById(tourId)
                .orElseThrow(() -> new TourRetrievalException("Tour not found with ID: " + tourId));
        return tour.getParticipants();
    }

    @Override
    public Participant addParticipantToTour(int tourId, Participant participant) {
        Tour tour = tourRepository.findById(tourId)
                .orElseThrow(() -> new TourRetrievalException("Tour not found with ID: " + tourId));
        participant.setTour(tour);

        tour.getParticipants().add(participant);
        tourRepository.save(tour);
        return participant;
    }

    @Override
    public void removeParticipantFromTour(int tourId, int participantId) {
        Tour tour = tourRepository.findById(tourId)
                .orElseThrow(() -> new TourRetrievalException("Tour not found with ID: " + tourId));

        Participant participantToRemove = tour.getParticipants().stream()
                .filter(participant -> participant.getId() == participantId)
                .findFirst()
                .orElseThrow(() -> new TourRetrievalException("Participant not found with ID: " + participantId));

        tour.getParticipants().remove(participantToRemove);
        tourRepository.save(tour);
    }
}