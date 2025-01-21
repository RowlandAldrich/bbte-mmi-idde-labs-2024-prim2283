package edu.bbte.idde.prim2283.service;

import edu.bbte.idde.prim2283.dataaccess.TourDAO;
import edu.bbte.idde.prim2283.model.Participant;
import edu.bbte.idde.prim2283.model.Tour;
import edu.bbte.idde.prim2283.service.exceptions.TourCreationException;
import edu.bbte.idde.prim2283.service.exceptions.TourNotFoundException;
import edu.bbte.idde.prim2283.service.exceptions.TourRetrievalException;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Profile("memory")
public class TourServiceMemoryImpl implements TourService {

    private final TourDAO tourDAO;

    public TourServiceMemoryImpl(TourDAO tourDAO) {
        this.tourDAO = tourDAO;
    }

    @Override
    public void createTour(Tour tour) throws TourCreationException {
        tourDAO.createTour(tour);
    }

    @Override
    public Tour getTourById(int id) throws TourNotFoundException {
        return tourDAO.getTourById(id);
    }

    @Override
    public List<Tour> getAllTours() throws TourRetrievalException {
        return tourDAO.getAllTours();
    }

    @Override
    public void updateTour(Tour tour) throws TourNotFoundException {
        tourDAO.updateTour(tour);
    }

    @Override
    public void deleteTour(int id) throws TourNotFoundException {
        tourDAO.deleteTour(id);
    }

    @Override
    public List<Tour> searchByName(String name) throws TourRetrievalException {
        return tourDAO.searchByName(name);
    }

    @Override
    public List<Participant> getParticipantsByTourId(int tourId) throws TourRetrievalException {
        return tourDAO.getParticipantsByTourId(tourId);
    }

    @Override
    public Participant addParticipantToTour(int tourId, Participant participant) {
        return tourDAO.addParticipantToTour(tourId, participant);
    }

    @Override
    public void removeParticipantFromTour(int tourId, int participantId) {
        tourDAO.removeParticipantFromTour(tourId, participantId);
    }
}

