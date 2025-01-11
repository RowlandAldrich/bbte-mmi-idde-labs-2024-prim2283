package edu.bbte.idde.prim2283.service;

import edu.bbte.idde.prim2283.dataaccess.TourDAO;
import edu.bbte.idde.prim2283.model.Participant;
import edu.bbte.idde.prim2283.model.Tour;
import edu.bbte.idde.prim2283.service.exceptions.TourRetrievalException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Profile("jdbc")
public class TourServiceImpl implements TourService {
    private final transient TourDAO tourDAO;

    @Autowired
    public TourServiceImpl(TourDAO tourDAO) {
        this.tourDAO = tourDAO;
    }

    @Override
    public void createTour(Tour tour) {
        tourDAO.createTour(tour);
    }

    @Override
    public Tour getTourById(int id) {
        return tourDAO.getTourById(id);
    }

    @Override
    public List<Tour> getAllTours() throws TourRetrievalException {
        return tourDAO.getAllTours();
    }

    @Override
    public void updateTour(Tour tour) {
        tourDAO.updateTour(tour);
    }

    @Override
    public void deleteTour(int id) {
        tourDAO.deleteTour(id);
    }

    @Override
    public List<Tour> searchByName(String name) {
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
