package edu.bbte.idde.prim2283.ui;

import edu.bbte.idde.prim2283.model.Tour;
import edu.bbte.idde.prim2283.service.TourService;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TourUI extends JFrame {
    private TourService tourService;
    private JTable tourTable;
    private DefaultTableModel tableModel;

    public TourUI(TourService tourService) {
        this.tourService = tourService;
        this.setTitle("Tour UI");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1200, 800);
        setLocation(225, 75);
        setLayout(new BorderLayout());

        String[] columns = {"ID", "Tour Name", "StartPlace", "EndPlace", "StartTime", "Price"};
        tableModel = new DefaultTableModel(columns, 0);
        tableModel.removeTableModelListener(tourTable);
        tourTable = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(tourTable);

        JPanel toursPanel = new JPanel(new BorderLayout());
        toursPanel.add(scrollPane, BorderLayout.CENTER);
        toursPanel.setBorder(new EmptyBorder(30, 0, 0, 0));

        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER,30,5));
        buttonPanel.setBorder(new EmptyBorder(20,0,0,0));

        JButton addButton = new JButton("New Tour");
        JButton updateButton = new JButton("Update tour");
        JButton deleteButton = new JButton("Delete tour");
        JButton exitButton = new JButton("Exit");

        setButtonSizes(addButton, updateButton, deleteButton, exitButton);
        disableButtonFocus(addButton, updateButton, deleteButton, exitButton);
        addButtonsToPanel(buttonPanel, updateButton, deleteButton, addButton, exitButton);

        addButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                addTour();
            }
        });

        updateButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                updateTour();
            }
        });

        deleteButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                deleteTour();
            }
        });

        exitButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });

        this.add(toursPanel, BorderLayout.CENTER);
        this.add(buttonPanel, BorderLayout.NORTH);
        setVisible(true);
    }

    private static void addButtonsToPanel(JPanel buttonPanel, JButton updateButton, JButton deleteButton, JButton addButton, JButton exitButton) {
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(addButton);
        buttonPanel.add(exitButton);
    }

    private static void setButtonSizes(JButton addButton, JButton updateButton, JButton deleteButton, JButton exitButton) {
        Dimension buttonSize = new Dimension(150, 40);  // width: 150, height: 50
        addButton.setPreferredSize(buttonSize);
        updateButton.setPreferredSize(buttonSize);
        deleteButton.setPreferredSize(buttonSize);
        exitButton.setPreferredSize(buttonSize);
    }

    private static void disableButtonFocus(JButton addButton, JButton updateButton, JButton deleteButton, JButton exitButton) {
        addButton.setFocusable(false);
        updateButton.setFocusable(false);
        deleteButton.setFocusable(false);
        exitButton.setFocusable(false);
    }

    private void addTour() {
        JTextField nameField = new JTextField();
        JTextField startPlaceField = new JTextField();
        JTextField endPlaceField = new JTextField();
        JTextField startTimeField = new JTextField();
        JTextField priceField = new JTextField();

        Object[] fields = {
                "Tour Name:", nameField,
                "Start Place:", startPlaceField,
                "End Place:", endPlaceField,
                "Start Time:", startTimeField,
                "Price:", priceField
        };

        int result = JOptionPane.showConfirmDialog(this, fields,
                "Add New Tour", JOptionPane.OK_CANCEL_OPTION);

        if (result == JOptionPane.OK_OPTION) {
            String name = nameField.getText();
            String startPlace = startPlaceField.getText();
            String endPlace = endPlaceField.getText();
            String startTime = startTimeField.getText();
            String priceText = priceField.getText();
            double price = Double.parseDouble(priceText);
            Tour tour = new Tour(0,name, startPlace, endPlace, startTime, price);
            tourService.createTour(tour);
            int id = tour.getId();
            tableModel.addRow(new Object[]{id, name, startPlace, endPlace, startTime, price});
        }
    }

    private void updateTour() {
        int selectedRow = tourTable.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this,
                    "Please select a tour to update.", "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }
        JTextField idField = new JTextField();
        JTextField nameField = new JTextField();
        JTextField startPlaceField = new JTextField();
        JTextField endPlaceField = new JTextField();
        JTextField startTimeField = new JTextField();
        JTextField priceField = new JTextField();

        Object[] fields = {
                "Tour Name:", nameField,
                "Start Place:", startPlaceField,
                "End Place:", endPlaceField,
                "Start Time:", startTimeField,
                "Price:", priceField
        };
        int result = JOptionPane.showConfirmDialog(this, fields,
                "Update Tour", JOptionPane.OK_CANCEL_OPTION);

        if (result == JOptionPane.OK_OPTION) {
            int id = (int) tableModel.getValueAt(selectedRow, 0);
            String newName = nameField.getText();
            String newStartPlace = startPlaceField.getText();
            String newEndPlace = endPlaceField.getText();
            String newStartTime = startTimeField.getText();
            double newPrice = Double.parseDouble(priceField.getText());

            Tour updatedTour = new Tour(id, newName, newStartPlace, newEndPlace, newStartTime, newPrice);
            tourService.updateTour(updatedTour);
            tableModel.setValueAt(newName, selectedRow, 1);
            tableModel.setValueAt(newStartPlace, selectedRow, 2);
            tableModel.setValueAt(newEndPlace, selectedRow, 3);
            tableModel.setValueAt(newStartTime, selectedRow, 4);
            tableModel.setValueAt(newPrice, selectedRow, 5);
        }
    }

    private void deleteTour() {
        int selectedRow = tourTable.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this,
                    "Please select a tour to delete.", "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to delete the selected tour?", "Confirm Deletion", JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            int id = (int) tableModel.getValueAt(selectedRow, 0);
            tourService.deleteTour(id);
            tableModel.removeRow(selectedRow);

            JOptionPane.showMessageDialog(this,
                    "Tour deleted successfully.", "Deletion Success", JOptionPane.INFORMATION_MESSAGE);
        }

    }
}