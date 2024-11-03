package edu.bbte.idde.prim2283.service;

import edu.bbte.idde.prim2283.model.Tour;
import edu.bbte.idde.prim2283.service.exceptions.TourNotFoundException;

import java.util.List;

public interface TourService {

    void createTour(Tour tour);

    Tour getTourById(int id);

    List<Tour> getAllTours();

    void updateTour(Tour tour);

    void deleteTour(int id) throws TourNotFoundException;
}
