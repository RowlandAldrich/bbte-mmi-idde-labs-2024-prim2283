package edu.bbte.idde.prim2283.ui;

import edu.bbte.idde.prim2283.service.TourService;

import javax.swing.*;
import java.awt.*;

public class TourUI extends JFrame {
    private TourService tourService;

    public TourUI(TourService tourService) {
        this.tourService = tourService;
        this.setTitle("Tour UI");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1200, 800);
        setLocation(225, 75);

        setLayout(new BorderLayout());



        setVisible(true);
    }
}
