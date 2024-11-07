package edu.bbte.idde.prim2283;

import edu.bbte.idde.prim2283.dataacces.TourDAO;
import edu.bbte.idde.prim2283.dataacces.factory.DAOFactory;
import edu.bbte.idde.prim2283.service.TourServiceImpl;
import edu.bbte.idde.prim2283.ui.TourUI;

public class Main {
    public static void main(String[] args) {
        TourDAO tourDAO = DAOFactory.getDAOFactory().getTourDAO();
        TourServiceImpl tourServiceImpl = new TourServiceImpl(tourDAO);
        TourUI tourUI = new TourUI(tourServiceImpl);
        tourUI.loadTours();
    }
}