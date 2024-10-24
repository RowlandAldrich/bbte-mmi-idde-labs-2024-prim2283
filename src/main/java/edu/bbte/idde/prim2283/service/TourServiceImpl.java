package edu.bbte.idde.prim2283.service;

import edu.bbte.idde.prim2283.dataacces.TourDAO;
import edu.bbte.idde.prim2283.model.Tour;

import java.util.List;

public class TourServiceImpl implements TourService {
    private final TourDAO tourDAO;
    private int id = 1;

    public TourServiceImpl(TourDAO tourDAO) {
        this.tourDAO = tourDAO;
    }

    public void createTour(Tour tour) {
        tour.setId(id++);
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

    public void deleteTour(int id) {
        tourDAO.deleteTour(id);
    }
}
