package edu.bbte.idde.prim2283.ui;

import edu.bbte.idde.prim2283.dataacces.exceptions.TourNotFoundException;
import edu.bbte.idde.prim2283.model.Tour;
import edu.bbte.idde.prim2283.service.TourServiceImpl;
import java.util.List;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TourUI extends JFrame {
    private final TourServiceImpl tourServiceImpl;
    private JTable tourTable;
    private final DefaultTableModel tableModel;

    public TourUI(TourServiceImpl tourServiceImpl) {
        this.tourServiceImpl = tourServiceImpl;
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
        buttonPanel.setLayout(new FlowLayout(FlowLayout.LEFT,30,5));
        buttonPanel.setBorder(new EmptyBorder(20,0,0,0));

        JButton searchButton = new JButton("Search");
        JButton addButton = new JButton("New Tour");
        JButton updateButton = new JButton("Update tour");
        JButton deleteButton = new JButton("Delete tour");
        JButton deleteWithIDButton = new JButton("Delete w ID");


        JLabel searchLabel = new JLabel("Search tours by name...");
        buttonPanel.add(searchLabel);
        JTextField searchField = new JTextField(10);
        buttonPanel.add(searchField);
        setButtonSizes(searchButton, addButton, updateButton, deleteButton, deleteWithIDButton);
        disableButtonFocus(searchButton, addButton, updateButton, deleteButton, deleteWithIDButton);
        addButtonsToPanel(buttonPanel, searchButton, updateButton, deleteButton, addButton, deleteWithIDButton);


        searchButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String query = searchField.getText().trim();
                searchTours(query);
            }
        });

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

        deleteWithIDButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                deleteTourWithID();
            }
        });

        this.add(toursPanel, BorderLayout.CENTER);
        this.add(buttonPanel, BorderLayout.NORTH);
        setVisible(true);
    }

    private static void addButtonsToPanel(JPanel buttonPanel, JButton searchButton, JButton updateButton, JButton deleteButton, JButton addButton, JButton deleteWithIDButton) {
        buttonPanel.add(searchButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(deleteWithIDButton);
        buttonPanel.add(addButton);

    }

    private static void setButtonSizes(JButton searchButton, JButton addButton, JButton updateButton, JButton deleteButton, JButton deleteWithIDButton) {
        Dimension buttonSize = new Dimension(140, 40);
        searchButton.setPreferredSize(buttonSize);
        addButton.setPreferredSize(buttonSize);
        updateButton.setPreferredSize(buttonSize);
        deleteButton.setPreferredSize(buttonSize);
        deleteWithIDButton.setPreferredSize(buttonSize);
    }

    private static void disableButtonFocus(JButton searchButton,JButton addButton, JButton updateButton, JButton deleteButton, JButton deleteWithIDButton) {
        searchButton.setFocusable(false);
        addButton.setFocusable(false);
        updateButton.setFocusable(false);
        deleteButton.setFocusable(false);
        deleteWithIDButton.setFocusable(false);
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

            if (name.isEmpty() || startPlace.isEmpty() || endPlace.isEmpty() || startTime.isEmpty() || priceText.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Please fill in all fields.", "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            try {
                double price = Double.parseDouble(priceText);
                if (price < 0)
                {
                    JOptionPane.showMessageDialog(this,
                            "Price must be positive!", "Input Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                Tour tour = new Tour(0,name, startPlace, endPlace, startTime, price);
                tourServiceImpl.createTour(tour);
                int id = tour.getID();
                tableModel.addRow(new Object[]{id, name, startPlace, endPlace, startTime, price});
            }catch(NumberFormatException e) {
                JOptionPane.showMessageDialog(this,
                        "Price must be a number!", "Input Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void updateTour() {
        int selectedRow = tourTable.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this,
                    "Please select a tour to update.", "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String currentName = (String) tableModel.getValueAt(selectedRow, 1);
        String currentStartPlace = (String) tableModel.getValueAt(selectedRow, 2);
        String currentEndPlace = (String) tableModel.getValueAt(selectedRow, 3);
        String currentStartTime = (String) tableModel.getValueAt(selectedRow, 4);
        double currentPrice = (double) tableModel.getValueAt(selectedRow, 5);

        JTextField nameField = new JTextField(currentName);
        JTextField startPlaceField = new JTextField(currentStartPlace);
        JTextField endPlaceField = new JTextField(currentEndPlace);
        JTextField startTimeField = new JTextField(currentStartTime);
        JTextField priceField = new JTextField(String.valueOf(currentPrice));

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

            String newName = nameField.getText().trim().isEmpty() ? currentName : nameField.getText().trim();
            String newStartPlace = startPlaceField.getText().trim().isEmpty() ? currentStartPlace : startPlaceField.getText().trim();
            String newEndPlace = endPlaceField.getText().trim().isEmpty() ? currentEndPlace : endPlaceField.getText().trim();
            String newStartTime = startTimeField.getText().trim().isEmpty() ? currentStartTime : startTimeField.getText().trim();
            String priceText = priceField.getText().trim();

            double newPrice;

            try {
                newPrice = priceText.isEmpty() ? currentPrice : Double.parseDouble(priceText);
                if (newPrice < 0)
                {
                    JOptionPane.showMessageDialog(this,
                            "Price must be positive!", "Input Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }catch(NumberFormatException e)
            {
                JOptionPane.showMessageDialog(this,
                        "Price must be a number!", "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            Tour updatedTour = new Tour(id, newName, newStartPlace, newEndPlace, newStartTime, newPrice);

            tourServiceImpl.updateTour(updatedTour);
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
            tourServiceImpl.deleteTour(id);
            tableModel.removeRow(selectedRow);

            JOptionPane.showMessageDialog(this,
                    "Tour deleted successfully.", "Deletion Success", JOptionPane.INFORMATION_MESSAGE);
        }

    }

    private void deleteTourWithID(){
        String idInput = JOptionPane.showInputDialog(this, "Enter the ID of the tour to delete:");
        if (idInput == null || idInput.trim().isEmpty() || Integer.parseInt(idInput) < 0) {
            JOptionPane.showMessageDialog(this,
                    "Please enter a valid ID.", "Input Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            int id = Integer.parseInt(idInput);
            int confirm = JOptionPane.showConfirmDialog(this,
                    "Are you sure you want to delete the tour with ID:" + id,
                    "Confirm Deletion", JOptionPane.YES_NO_OPTION);

            if (confirm == JOptionPane.YES_OPTION) {
                tourServiceImpl.deleteTour(id);

                for (int i = 0; i < tableModel.getRowCount(); i++) {
                    int tableId = (int) tableModel.getValueAt(i, 0);
                    if (tableId == id) {
                        tableModel.removeRow(i);
                        break;
                    }
                }
                JOptionPane.showMessageDialog(this,
                        "Tour deleted successfully.", "Deletion Success", JOptionPane.INFORMATION_MESSAGE);
            }

        } catch(TourNotFoundException e)
        {
            JOptionPane.showMessageDialog(this,
                    "No tour found with ID:" + idInput);
        }
    }

    private void searchTours(String query){
        tableModel.setRowCount(0);
        List<Tour> allTours = tourServiceImpl.getAllTours();

        for (Tour tour : allTours) {
            if (tour.getName().toLowerCase().contains(query.toLowerCase())) {
                tableModel.addRow(new Object[]{
                        tour.getID(),
                        tour.getName(),
                        tour.getStartPlace(),
                        tour.getEndPlace(),
                        tour.getStartTime(),
                        tour.getPrice()
                });
            }
        }

        if (tableModel.getRowCount() == 0) {
            JOptionPane.showMessageDialog(this,
                    "No tours were found matching the search query.", "No Results", JOptionPane.INFORMATION_MESSAGE);
        }
    }
}