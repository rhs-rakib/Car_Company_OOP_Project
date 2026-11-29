package main.carcompanymanagementsystem.rakib_2530696_javaFiles;

import javafx.event.Event;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.layout.AnchorPane;

import java.io.IOException;

public class customerDashboardController
{
    @javafx.fxml.FXML
    private AnchorPane partialPane;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void placeOrderOMC(Event event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/main/carcompanymanagementsystem/rakib_2530696_FXML/carOrder.fxml"));
        Node node = fxmlLoader.load();
        partialPane.getChildren().setAll(node);
    }

    @javafx.fxml.FXML
    public void modifyCarOMC(Event event) {
    }

    @javafx.fxml.FXML
    public void exploreVehiclesOMC(Event event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/main/carcompanymanagementsystem/rakib_2530696_FXML/exploreCars.fxml"));
        Node node = fxmlLoader.load();
        partialPane.getChildren().setAll(node);
    }

    @javafx.fxml.FXML
    public void cancelOrderOMC(Event event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/main/carcompanymanagementsystem/rakib_2530696_FXML/cancelCarOrder.fxml"));
        Node node = fxmlLoader.load();
        partialPane.getChildren().setAll(node);
    }

    @javafx.fxml.FXML
    public void bookTestDriveOMC(Event event) {
    }

    @javafx.fxml.FXML
    public void trackOrderOMC(Event event) {
    }

    @javafx.fxml.FXML
    public void bookCarOMC(Event event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/main/carcompanymanagementsystem/rakib_2530696_FXML/bookACar.fxml"));
        Node node = fxmlLoader.load();
        partialPane.getChildren().setAll(node);
    }

    @javafx.fxml.FXML
    public void cancelCarBookingOMC(Event event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/main/carcompanymanagementsystem/rakib_2530696_FXML/cancelCarBooking.fxml"));
        Node node = fxmlLoader.load();
        partialPane.getChildren().setAll(node);
    }
}