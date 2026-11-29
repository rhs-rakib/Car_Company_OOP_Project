
package com.example.carsimulationproject;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {

    @Override
    public void start(Stage stage) throws IOException {

        // Load the login screen
        FXMLLoader fxmlLoader = new FXMLLoader(
                HelloApplication.class.getResource("login.fxml")
        );

        // Create the application window
        Scene scene = new Scene(fxmlLoader.load(), 800, 600);

        // Set window properties
        stage.setTitle("Car Manufacturing System");
        stage.setScene(scene);
        stage.setResizable(true);

        // Display the window
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}

