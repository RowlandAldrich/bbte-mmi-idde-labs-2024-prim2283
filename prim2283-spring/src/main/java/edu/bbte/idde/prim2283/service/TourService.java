package edu.bbte.idde.prim2283.service;

import edu.bbte.idde.prim2283.model.Participant;
import edu.bbte.idde.prim2283.model.Tour;
import edu.bbte.idde.prim2283.service.exceptions.TourCreationException;
import edu.bbte.idde.prim2283.service.exceptions.TourNotFoundException;
import edu.bbte.idde.prim2283.service.exceptions.TourRetrievalException;

import java.util.List;

public interface TourService {

    void createTour(Tour tour) throws TourCreationException;

    Tour getTourById(int id) throws TourNotFoundException;

    List<Tour> getAllTours() throws TourRetrievalException;

    void updateTour(Tour tour) throws TourNotFoundException;

    void deleteTour(int id) throws TourNotFoundException;

    List<Tour> searchByName(String name) throws TourRetrievalException;

    List<Participant> getParticipantsByTourId(int tourId) throws TourRetrievalException;

    Participant addParticipantToTour(int tourId, Participant participant);

    void removeParticipantFromTour(int tourId, int participantId);
}
