package main.carcompanymanagementsystem;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloController {

    @FXML
    private void openAdminDashboard() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("admin-dashboard.fxml"));
            Scene scene = new Scene(loader.load(), 900, 620);
            Stage stage = new Stage();
            stage.setTitle("Admin Manager - Toyota Car Manufacturing");
            stage.setScene(scene);
            stage.show();
        } catch (IOException e) {
            System.out.println("Failed to open Admin Dashboard: " + e.getMessage());
        }
    }

    @FXML
    private void openDeliveryDashboard() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("delivery-dashboard.fxml"));
            Scene scene = new Scene(loader.load(), 1000, 650);
            Stage stage = new Stage();
            stage.setTitle("Delivery Manager - Toyota Car Manufacturing");
            stage.setScene(scene);
            stage.show();
        } catch (IOException e) {
            System.out.println("Failed to open Delivery Dashboard: " + e.getMessage());
        }
    }
}
