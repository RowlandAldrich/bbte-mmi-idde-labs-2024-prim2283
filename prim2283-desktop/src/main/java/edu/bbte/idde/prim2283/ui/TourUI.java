package edu.bbte.idde.prim2283.ui;

import edu.bbte.idde.prim2283.dataacces.exceptions.TourNotFoundException;
import edu.bbte.idde.prim2283.model.Tour;
import edu.bbte.idde.prim2283.service.TourServiceImpl;

import java.sql.Date;
import java.sql.Timestamp;
import java.util.List;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Locale;

public class TourUI extends JFrame {
    private final transient TourServiceImpl tourServiceImpl;
    private final transient JTable tourTable;
    private final transient DefaultTableModel tableModel;

    public TourUI(TourServiceImpl tourServiceImpl) {
        super();
        this.tourServiceImpl = tourServiceImpl;
        this.setTitle("Tour UI");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1200, 800);
        setLocation(225, 75);
        setLayout(new BorderLayout());

        String[] columns = {"ID", "Tour Name", "StartPlace", "EndPlace", "StartTime", "Price", "lastUpdatedAt"};
        tableModel = new DefaultTableModel(columns, 0);
        tourTable = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(tourTable);

        JPanel toursPanel = new JPanel(new BorderLayout());
        toursPanel.add(scrollPane, BorderLayout.CENTER);
        toursPanel.setBorder(new EmptyBorder(30, 0, 0, 0));

        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout(FlowLayout.LEFT, 30, 5));
        buttonPanel.setBorder(new EmptyBorder(20, 0, 0, 0));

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
        buttonPanel.add(searchButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(deleteWithIDButton);
        buttonPanel.add(addButton);


        searchButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String query = searchField.getText().trim();
                searchTours(query);
            }
        });

        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addTour();
            }
        });

        updateButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateTour();
            }
        });

        deleteButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                deleteTour();
            }
        });

        deleteWithIDButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                deleteTourWithID();
            }
        });

        this.add(toursPanel, BorderLayout.CENTER);
        this.add(buttonPanel, BorderLayout.NORTH);
        setVisible(true);
    }

    private static void setButtonSizes(JButton searchButton, JButton addButton, JButton updateButton,
                                       JButton deleteButton, JButton deleteWithIDButton) {
        Dimension buttonSize = new Dimension(140, 40);
        searchButton.setPreferredSize(buttonSize);
        addButton.setPreferredSize(buttonSize);
        updateButton.setPreferredSize(buttonSize);
        deleteButton.setPreferredSize(buttonSize);
        deleteWithIDButton.setPreferredSize(buttonSize);
    }

    private static void disableButtonFocus(JButton searchButton, JButton addButton, JButton updateButton,
                                           JButton deleteButton, JButton deleteWithIDButton) {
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
            "Price:", priceField,
        };

        int result = JOptionPane.showConfirmDialog(this, fields,
                "Add New Tour", JOptionPane.OK_CANCEL_OPTION);

        if (result == JOptionPane.OK_OPTION) {
            String name = nameField.getText();
            String startPlace = startPlaceField.getText();
            String endPlace = endPlaceField.getText();
            String startTime = startTimeField.getText();
            String priceText = priceField.getText();

            if (name.isBlank() || startPlace.isBlank() || endPlace.isBlank()
                    || startTime.isBlank() || priceText.isBlank()) {
                JOptionPane.showMessageDialog(this,
                        "Please fill in all fields.", "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            try {
                double price = Double.parseDouble(priceText);
                if (price < 0) {
                    JOptionPane.showMessageDialog(this,
                            "Price must be positive!", "Input Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                Tour tour = new Tour(name, startPlace, endPlace, startTime, price, new Timestamp(System.currentTimeMillis()));
                tourServiceImpl.createTour(tour);
                int id = tour.getId();
                tableModel.addRow(new Object[]{id, name, startPlace, endPlace, startTime, price});
            } catch (NumberFormatException e) {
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

        Tour currentTour = getCurrentTour(selectedRow);
        JTextField[] inputFields = createInputFields(currentTour);
        int result = showUpdateDialog(inputFields);

        if (result == JOptionPane.OK_OPTION) {
            Tour updatedTour = getUpdatedTour(currentTour, inputFields, selectedRow);
            if (updatedTour != null) {
                tourServiceImpl.updateTour(updatedTour);
                updateTableModel(updatedTour, selectedRow);
            }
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

    private void deleteTourWithID() {
        String idInput = JOptionPane.showInputDialog(this, "Enter the ID of the tour to delete:");
        if (idInput == null || idInput.isBlank() || Integer.parseInt(idInput) < 0) {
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

        } catch (TourNotFoundException e) {
            JOptionPane.showMessageDialog(this,
                    "No tour found with ID:" + idInput);
        }
    }

    private void searchTours(String query) {
        tableModel.setRowCount(0);
        List<Tour> allTours = tourServiceImpl.getAllTours();

        for (Tour tour : allTours) {
            if (tour.getName().toLowerCase(Locale.ENGLISH).contains(query.toLowerCase(Locale.ENGLISH))) {
                tableModel.addRow(new Object[]{
                        tour.getId(),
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

    private Tour getCurrentTour(int selectedRow) {
        int id = (int) tableModel.getValueAt(selectedRow, 0);
        String name = (String) tableModel.getValueAt(selectedRow, 1);
        String startPlace = (String) tableModel.getValueAt(selectedRow, 2);
        String endPlace = (String) tableModel.getValueAt(selectedRow, 3);
        String startTime = (String) tableModel.getValueAt(selectedRow, 4);
        double price = (double) tableModel.getValueAt(selectedRow, 5);
        Timestamp dt = (Timestamp) tableModel.getValueAt(selectedRow,6);
        return new Tour(id, name, startPlace, endPlace, startTime, price, dt);
    }

    private String getFieldText(JTextField field, String defaultValue) {
        String text = field.getText().trim();
        return text.isBlank() ? defaultValue : text;
    }

    private double getValidatedPrice(String priceText, double currentPrice) {
        if (priceText.isEmpty()) {
            return currentPrice;
        }
        try {
            double newPrice = Double.parseDouble(priceText);
            if (newPrice < 0) {
                JOptionPane.showMessageDialog(this, "Price must be positive!",
                        "Input Error", JOptionPane.ERROR_MESSAGE);
            }
            return newPrice;
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Price must be a number!",
                    "Input Error", JOptionPane.ERROR_MESSAGE);
            return -1;
        }
    }

    private Tour getUpdatedTour(Tour currentTour, JTextField[] fields, int selectedRow) {
        double newPrice = getValidatedPrice(fields[4].getText(), currentTour.getPrice());
        if (newPrice < 0) {
            JOptionPane.showMessageDialog(this, "Price must be positive!",
                    "Input Error", JOptionPane.ERROR_MESSAGE);
        }

        String newName = getFieldText(fields[0], currentTour.getName());
        String newStartPlace = getFieldText(fields[1], currentTour.getStartPlace());
        String newEndPlace = getFieldText(fields[2], currentTour.getEndPlace());
        String newStartTime = getFieldText(fields[3], currentTour.getStartTime());

        return new Tour((int) tableModel.getValueAt(selectedRow, 0), newName,
                newStartPlace, newEndPlace, newStartTime, newPrice, new Timestamp(System.currentTimeMillis()));
    }

    private JTextField[] createInputFields(Tour currentTour) {
        return new JTextField[]{
            new JTextField(currentTour.getName()),
            new JTextField(currentTour.getStartPlace()),
            new JTextField(currentTour.getEndPlace()),
            new JTextField(currentTour.getStartTime()),
            new JTextField(String.valueOf(currentTour.getPrice())),
        };
    }

    private int showUpdateDialog(JTextField... fields) {
        Object[] dialogFields = new Object[fields.length * 2];
        String[] labels = {"Tour Name:", "Start Place:", "End Place:", "Start Time:", "Price:"};

        for (int i = 0; i < fields.length; i++) {
            dialogFields[i * 2] = labels[i];
            dialogFields[i * 2 + 1] = fields[i];
        }

        return JOptionPane.showConfirmDialog(this, dialogFields, "Update Tour", JOptionPane.OK_CANCEL_OPTION);
    }

    private void updateTableModel(Tour updatedTour, int selectedRow) {
        tableModel.setValueAt(updatedTour.getName(), selectedRow, 1);
        tableModel.setValueAt(updatedTour.getStartPlace(), selectedRow, 2);
        tableModel.setValueAt(updatedTour.getEndPlace(), selectedRow, 3);
        tableModel.setValueAt(updatedTour.getStartTime(), selectedRow, 4);
        tableModel.setValueAt(updatedTour.getPrice(), selectedRow, 5);
        tableModel.setValueAt(updatedTour.getId(), selectedRow, 6);
        tableModel.setValueAt(updatedTour.getName(), selectedRow, 7);
    }

    public void loadTours() {
        List<Tour> tours = tourServiceImpl.getAllTours();
        tableModel.setRowCount(0);
        for (Tour tour : tours) {
            tableModel.addRow(new Object[]{tour.getId(), tour.getName(), tour.getStartPlace(),
                    tour.getEndPlace(), tour.getStartTime(), tour.getPrice(), tour.getLastUpdatedAt()});
        }
    }
}