package edu.bbte.idde.prim2283.service;

import edu.bbte.idde.prim2283.dataacces.TourDAO;
import edu.bbte.idde.prim2283.dataacces.factory.DAOFactory;
import edu.bbte.idde.prim2283.model.Tour;
import edu.bbte.idde.prim2283.service.exceptions.TourCreationException;
import edu.bbte.idde.prim2283.service.exceptions.TourNotFoundException;
import edu.bbte.idde.prim2283.service.exceptions.TourRetrievalException;

import java.util.List;

public class TourServiceImpl implements TourService {
    private final transient TourDAO tourDAO;

    public TourServiceImpl() {
        this.tourDAO = DAOFactory.getDAOFactory().getTourDAO();
    }

    @Override
    public void createTour(Tour tour) {
        try {
            tourDAO.createTour(tour);
        } catch (TourCreationException e) {
            throw new TourCreationException("Tour creation failed", e);
        }
    }

    @Override
    public Tour getTourById(int id) {
        try {
            return tourDAO.getTourById(id);
        } catch (TourNotFoundException e) {
            throw new TourNotFoundException("Tour not found with ID" + id, e);
        }
    }

    @Override
    public List<Tour> getAllTours() throws TourRetrievalException {
        try {
            return tourDAO.getAllTours();
        } catch (TourRetrievalException e) {
            throw new TourRetrievalException("Error in getting all tours!", e);
        }
    }

    @Override
    public void updateTour(Tour tour) {
        try {
            tourDAO.updateTour(tour);
        } catch (TourNotFoundException e) {
            throw new TourNotFoundException("Tour not found to update!", e);
        }
    }

    @Override
    public void deleteTour(int id) {
        try {
            tourDAO.deleteTour(id);
        } catch (TourNotFoundException e) {
            throw new TourNotFoundException("Tour not found to delete!", e);
        }
    }
}
