package edu.bbte.idde.prim2283;

import edu.bbte.idde.prim2283.dataacces.TourDAOImpl;
import edu.bbte.idde.prim2283.service.TourService;
import edu.bbte.idde.prim2283.ui.TourUI;

public class Main {
    public static void main(String[] args) {
        TourDAOImpl tourDAO = new TourDAOImpl();
        TourService tourService = new TourService(tourDAO);
        new TourUI(tourService);
    }
}
