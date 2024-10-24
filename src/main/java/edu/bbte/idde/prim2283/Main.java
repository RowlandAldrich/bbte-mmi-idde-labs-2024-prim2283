package edu.bbte.idde.prim2283;

import edu.bbte.idde.prim2283.dataacces.TourDAOImpl;
import edu.bbte.idde.prim2283.service.TourServiceImpl;
import edu.bbte.idde.prim2283.ui.TourUI;

public class Main {
    public static void main(String[] args) {
        TourDAOImpl tourDAO = new TourDAOImpl();
        TourServiceImpl tourServiceImpl = new TourServiceImpl(tourDAO);
        new TourUI(tourServiceImpl);
    }
}