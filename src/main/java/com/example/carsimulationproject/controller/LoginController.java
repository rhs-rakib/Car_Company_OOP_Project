
package com.example.carsimulationproject.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.event.ActionEvent;
import javafx.stage.Stage;

import java.io.IOException;

public class LoginController {

    @FXML
    public TextField usernameField;

    @FXML
    private Label titleLabel;

    @FXML
    private Button loginButton;

    @FXML
    private PasswordField passwordField;

    @FXML
    private Label errorLabel;

    @FXML
    private Label secondtitleLabel;

    @FXML
    public void handleLogin(ActionEvent actionEvent) {

        String username = usernameField.getText();
        String password = passwordField.getText();

        String dashboard = "";

        if (username.equals("qc") && password.equals("1234")) {

            dashboard = "qc-dashboard.fxml";

        } else if (username.equals("inventory") && password.equals("1234")) {

            dashboard = "inventory-dashboard.fxml";

        } else {

            errorLabel.setText("Invalid username or password.");
            return;
        }

        try {

            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/com/example/carsimulationproject/" + dashboard)
            );

            Parent root = loader.load();

            Stage stage = (Stage) ((Node) actionEvent.getSource())
                    .getScene().getWindow();

            stage.setScene(new Scene(root));
            stage.show();

        } catch (IOException exception) {

            errorLabel.setText("Unable to open dashboard.");
            exception.printStackTrace();

        }
    }
}
