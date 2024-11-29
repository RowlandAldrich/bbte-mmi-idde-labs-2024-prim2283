package edu.bbte.idde.prim2283.dataacces;

import edu.bbte.idde.prim2283.dataacces.exceptions.TourCreationException;
import edu.bbte.idde.prim2283.dataacces.exceptions.TourNotFoundException;
import edu.bbte.idde.prim2283.dataacces.exceptions.TourRetrievalException;
import edu.bbte.idde.prim2283.model.Tour;
import java.util.List;

public interface TourDAO {

    void createTour(Tour tour) throws TourCreationException;

    void updateTour(Tour tour) throws TourNotFoundException;

    void deleteTour(int id) throws TourNotFoundException;

    Tour getTourById(int id) throws TourNotFoundException;

    List<Tour> getAllTours() throws TourRetrievalException;

    int generateId();
}
