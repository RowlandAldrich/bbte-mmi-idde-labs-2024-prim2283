package edu.bbte.idde.prim2283.dataaccess;

import edu.bbte.idde.prim2283.dataaccess.exceptions.TourCreationException;
import edu.bbte.idde.prim2283.dataaccess.exceptions.TourNotFoundException;
import edu.bbte.idde.prim2283.dataaccess.exceptions.TourRetrievalException;
import edu.bbte.idde.prim2283.model.Participant;
import edu.bbte.idde.prim2283.model.Tour;

import java.util.List;

public interface TourDAO {

    void createTour(Tour tour) throws TourCreationException;

    void updateTour(Tour tour) throws TourNotFoundException;

    void deleteTour(int id) throws TourNotFoundException;

    Tour getTourById(int id) throws TourNotFoundException;

    List<Tour> getAllTours() throws TourRetrievalException;

    List<Tour> searchByName(String name) throws TourRetrievalException;

    List<Participant> getParticipantsByTourId(int tourId) throws TourRetrievalException;

    Participant addParticipantToTour(int tourId, Participant participant);

    void removeParticipantFromTour(int tourId, int participantId);

    int generateId();
}
