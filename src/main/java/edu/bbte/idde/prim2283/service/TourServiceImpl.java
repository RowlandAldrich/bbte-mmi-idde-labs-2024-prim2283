package edu.bbte.idde.prim2283.service;

import edu.bbte.idde.prim2283.dataacces.TourDAO;
import edu.bbte.idde.prim2283.model.Tour;
import edu.bbte.idde.prim2283.service.exceptions.TourNotFoundException;

import java.util.List;

public class TourServiceImpl implements TourService {
    private final TourDAO tourDAO;

    public TourServiceImpl(TourDAO tourDAO) {
        this.tourDAO = tourDAO;
    }

    public void createTour(Tour tour) {
        tourDAO.createTour(tour);
    }

    public Tour getTourById(int id) {
        return tourDAO.getTourById(id);
    }

    public List<Tour> getAllTours() {
        return tourDAO.getAllTours();
    }

    public void updateTour(Tour tour) {
        tourDAO.updateTour(tour);
    }

    public void deleteTour(int id) throws TourNotFoundException {
        tourDAO.deleteTour(id);
    }
}
