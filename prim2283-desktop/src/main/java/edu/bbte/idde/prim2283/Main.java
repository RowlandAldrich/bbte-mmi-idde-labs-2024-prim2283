package edu.bbte.idde.prim2283;

import edu.bbte.idde.prim2283.service.TourServiceImpl;
import edu.bbte.idde.prim2283.ui.TourUI;

public class Main {
    public static void main(String[] args) {
        TourServiceImpl tourServiceImpl = new TourServiceImpl();
        TourUI tourUI = new TourUI(tourServiceImpl);
        tourUI.loadTours();
    }
}