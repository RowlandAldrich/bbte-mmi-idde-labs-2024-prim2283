package edu.bbte.idde.prim2283.dataacces;

import edu.bbte.idde.prim2283.model.Tour;

import java.util.List;

public interface TourDAO {
    void createTour(Tour tour);
    void updateTour(Tour tour);
    void deleteTour(int id);
    Tour getTourById(int id);
    List<Tour> getAllTours();

}
