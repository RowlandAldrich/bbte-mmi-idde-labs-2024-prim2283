package edu.bbte.idde.prim2283.dataacces;

import edu.bbte.idde.prim2283.dataacces.exceptions.TourNotFoundException;
import edu.bbte.idde.prim2283.model.Tour;
import java.util.List;

public interface TourDAO {

    void createTour(Tour tour);

    void updateTour(Tour tour) throws TourNotFoundException;

    void deleteTour(int id) throws TourNotFoundException;

    Tour getTourById(int id) throws TourNotFoundException;

    List<Tour> getAllTours();

    int generateId();
}
