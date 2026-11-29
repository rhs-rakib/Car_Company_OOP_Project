package main.carcompanymanagementsystem.controller;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import main.carcompanymanagementsystem.filemanager.DeliveryFileManager;
import main.carcompanymanagementsystem.model.Delivery;
import main.carcompanymanagementsystem.model.DeliveryReceipt;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class DeliveryDashboardController {

    @FXML
    private TextField vehicleIdField;
    @FXML
    private TextField customerNameField;
    @FXML
    private TextField deliveryPersonField;
    @FXML
    private TextField deliveryDateField;
    @FXML
    private TextField rescheduleIdField;
    @FXML
    private TextField newDateField;
    @FXML
    private Label scheduleStatusLabel;

    @FXML
    private TableView<Delivery> deliveryTable;
    @FXML
    private TableColumn<Delivery, Integer> deliveryIdColumn;
    @FXML
    private TableColumn<Delivery, String> vehicleIdColumn;
    @FXML
    private TableColumn<Delivery, String> customerNameColumn;
    @FXML
    private TableColumn<Delivery, String> deliveryPersonColumn;
    @FXML
    private TableColumn<Delivery, String> deliveryDateColumn;
    @FXML
    private TableColumn<Delivery, String> statusColumn;
    @FXML
    private TextField manageIdField;
    @FXML
    private ComboBox<String> statusCombo;
    @FXML
    private Label manageStatusLabel;

    @FXML
    private TableView<Delivery> searchTable;
    @FXML
    private TableColumn<Delivery, Integer> searchIdColumn;
    @FXML
    private TableColumn<Delivery, String> searchVehicleColumn;
    @FXML
    private TableColumn<Delivery, String> searchCustomerColumn;
    @FXML
    private TableColumn<Delivery, String> searchPersonColumn;
    @FXML
    private TableColumn<Delivery, String> searchDateColumn;
    @FXML
    private TableColumn<Delivery, String> searchStatusColumn;
    @FXML
    private TextField searchField;
    @FXML
    private Label resultLabel;

    private DeliveryFileManager fileManager;
    private ArrayList<Delivery> deliveries;

    @FXML
    public void initialize() {
        fileManager = new DeliveryFileManager();
        deliveries = fileManager.loadAll();

        deliveryIdColumn.setCellValueFactory(new PropertyValueFactory<>("deliveryId"));
        vehicleIdColumn.setCellValueFactory(new PropertyValueFactory<>("vehicleId"));
        customerNameColumn.setCellValueFactory(new PropertyValueFactory<>("customerName"));
        deliveryPersonColumn.setCellValueFactory(new PropertyValueFactory<>("deliveryPerson"));
        deliveryDateColumn.setCellValueFactory(new PropertyValueFactory<>("deliveryDate"));
        statusColumn.setCellValueFactory(new PropertyValueFactory<>("status"));

        searchIdColumn.setCellValueFactory(new PropertyValueFactory<>("deliveryId"));
        searchVehicleColumn.setCellValueFactory(new PropertyValueFactory<>("vehicleId"));
        searchCustomerColumn.setCellValueFactory(new PropertyValueFactory<>("customerName"));
        searchPersonColumn.setCellValueFactory(new PropertyValueFactory<>("deliveryPerson"));
        searchDateColumn.setCellValueFactory(new PropertyValueFactory<>("deliveryDate"));
        searchStatusColumn.setCellValueFactory(new PropertyValueFactory<>("status"));

        statusCombo.setItems(FXCollections.observableArrayList("Pending", "In Transit", "Delivered", "Cancelled"));

        refreshDeliveryTable();
    }

    private void refreshDeliveryTable() {
        deliveryTable.setItems(FXCollections.observableArrayList(deliveries));
    }

    @FXML
    private void scheduleDelivery() {
        String vehicleId = vehicleIdField.getText().trim();
        String customer = customerNameField.getText().trim();
        String person = deliveryPersonField.getText().trim();
        String date = deliveryDateField.getText().trim();

        if (vehicleId.isEmpty() || customer.isEmpty() || person.isEmpty() || date.isEmpty()) {
            scheduleStatusLabel.setText("All fields are required.");
            return;
        }

        int newId = fileManager.getNextId(deliveries);
        Delivery delivery = new Delivery(newId, vehicleId, customer, person, date, "Pending");
        deliveries.add(delivery);
        fileManager.saveAll(deliveries);
        refreshDeliveryTable();
        clearScheduleForm();
        scheduleStatusLabel.setText("Delivery scheduled. ID: " + newId);
    }

    private void clearScheduleForm() {
        vehicleIdField.clear();
        customerNameField.clear();
        deliveryPersonField.clear();
        deliveryDateField.clear();
    }

    @FXML
    private void rescheduleDelivery() {
        String idText = rescheduleIdField.getText().trim();
        String newDate = newDateField.getText().trim();

        if (idText.isEmpty() || newDate.isEmpty()) {
            scheduleStatusLabel.setText("Enter delivery ID and new date.");
            return;
        }

        try {
            int id = Integer.parseInt(idText);
            for (Delivery d : deliveries) {
                if (d.getDeliveryId() == id) {
                    d.setDeliveryDate(newDate);
                    fileManager.saveAll(deliveries);
                    refreshDeliveryTable();
                    scheduleStatusLabel.setText("Delivery " + id + " rescheduled to " + newDate);
                    return;
                }
            }
            scheduleStatusLabel.setText("Delivery ID not found.");
        } catch (NumberFormatException e) {
            scheduleStatusLabel.setText("Enter a valid delivery ID.");
        }
    }

    @FXML
    private void updateStatus() {
        String idText = manageIdField.getText().trim();
        String newStatus = statusCombo.getValue();

        if (idText.isEmpty()) {
            manageStatusLabel.setText("Enter a delivery ID.");
            return;
        }
        if (newStatus == null) {
            manageStatusLabel.setText("Select a new status.");
            return;
        }

        try {
            int id = Integer.parseInt(idText);
            for (Delivery d : deliveries) {
                if (d.getDeliveryId() == id) {
                    d.setStatus(newStatus);
                    fileManager.saveAll(deliveries);
                    refreshDeliveryTable();
                    manageStatusLabel.setText("Status updated for Delivery " + id + " -> " + newStatus);
                    return;
                }
            }
            manageStatusLabel.setText("Delivery ID not found.");
        } catch (NumberFormatException e) {
            manageStatusLabel.setText("Enter a valid delivery ID.");
        }
    }

    @FXML
    private void markCompleted() {
        Delivery selected = deliveryTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            manageStatusLabel.setText("Select a delivery from the table.");
            return;
        }
        if (selected.getStatus().equals("Delivered")) {
            manageStatusLabel.setText("This delivery is already completed.");
            return;
        }
        if (selected.getStatus().equals("Cancelled")) {
            manageStatusLabel.setText("A cancelled delivery cannot be completed.");
            return;
        }
        selected.setStatus("Delivered");
        fileManager.saveAll(deliveries);
        refreshDeliveryTable();

        DeliveryReceipt receipt = new DeliveryReceipt(selected.getDeliveryId(), selected.getDeliveryId(), selected.getCustomerName());
        receipt.confirmReceipt();
        File dir = new File("data");
        if (!dir.exists()) {
            dir.mkdir();
        }
        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter("data/receipts.txt", true));
            writer.write(receipt.toFileString());
            writer.newLine();
            writer.close();
            manageStatusLabel.setText("Delivery " + selected.getDeliveryId() + " completed. Receipt confirmed by "
                    + receipt.getReceivedBy() + " on " + receipt.getReceivedDate());
        } catch (IOException e) {
            manageStatusLabel.setText("Delivery completed but receipt could not be saved.");
        }
    }

    @FXML
    private void cancelDelivery() {
        Delivery selected = deliveryTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            manageStatusLabel.setText("Select a delivery from the table.");
            return;
        }
        selected.setStatus("Cancelled");
        fileManager.saveAll(deliveries);
        refreshDeliveryTable();
        manageStatusLabel.setText("Delivery " + selected.getDeliveryId() + " cancelled.");
    }

    @FXML
    private void viewPending() {
        ArrayList<Delivery> pending = new ArrayList<>();
        for (Delivery d : deliveries) {
            if (d.getStatus().equals("Pending") || d.getStatus().equals("In Transit")) {
                pending.add(d);
            }
        }
        searchTable.setItems(FXCollections.observableArrayList(pending));
        resultLabel.setText("Pending/Upcoming: " + pending.size() + " delivery(s)");
    }

    @FXML
    private void viewCompleted() {
        ArrayList<Delivery> completed = new ArrayList<>();
        for (Delivery d : deliveries) {
            if (d.getStatus().equals("Delivered")) {
                completed.add(d);
            }
        }
        searchTable.setItems(FXCollections.observableArrayList(completed));
        resultLabel.setText("Completed: " + completed.size() + " delivery(s)");
    }

    @FXML
    private void viewAll() {
        searchTable.setItems(FXCollections.observableArrayList(deliveries));
        resultLabel.setText("All deliveries: " + deliveries.size());
    }

    @FXML
    private void searchDelivery() {
        String query = searchField.getText().trim().toLowerCase();
        if (query.isEmpty()) {
            searchTable.setItems(FXCollections.observableArrayList(deliveries));
            resultLabel.setText("Showing all deliveries.");
            return;
        }

        ArrayList<Delivery> results = new ArrayList<>();
        for (Delivery d : deliveries) {
            if (d.getCustomerName().toLowerCase().contains(query)
                    || d.getVehicleId().toLowerCase().contains(query)) {
                results.add(d);
            }
        }
        searchTable.setItems(FXCollections.observableArrayList(results));
        resultLabel.setText("Found: " + results.size() + " result(s)");
    }
}
