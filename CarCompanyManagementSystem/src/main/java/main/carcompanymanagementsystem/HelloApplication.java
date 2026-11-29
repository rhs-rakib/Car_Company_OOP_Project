package main.carcompanymanagementsystem;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import main.carcompanymanagementsystem.rakib_2530696_javaFiles.dummyDataGenerator;

import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        dummyDataGenerator.createCustomer();
        dummyDataGenerator.createSatesExecutive();
        dummyDataGenerator.createInventoryRecords();
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("/main/carcompanymanagementsystem/rakib_2530696_FXML/loginView.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("Toyota Car Company");
        stage.setScene(scene);
        stage.show();
    }
}
