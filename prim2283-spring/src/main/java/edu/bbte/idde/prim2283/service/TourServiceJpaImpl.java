package edu.bbte.idde.prim2283.service;

import edu.bbte.idde.prim2283.dataaccess.ParticipantRepository;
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
    private final ParticipantRepository participantRepository;

    @Autowired
    public TourServiceJpaImpl(TourRepository tourRepository, ParticipantRepository participantRepository) {
        this.tourRepository = tourRepository;
        this.participantRepository = participantRepository;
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

        Participant savedParticipant = participantRepository.save(participant);

        tour.getParticipants().add(savedParticipant);
        tourRepository.save(tour);

        return savedParticipant;
    }

    @Override
    public void removeParticipantFromTour(int tourId, int participantId) {
        Participant participant = participantRepository.findById(participantId)
                .orElseThrow(() -> new TourRetrievalException("Participant not found with ID: " + participantId));

        if (participant.getTour() == null || participant.getTour().getId() != tourId) {
            throw new TourRetrievalException("Participant does not belong to the specified tour.");
        }

        participantRepository.deleteById(participantId);
    }
}