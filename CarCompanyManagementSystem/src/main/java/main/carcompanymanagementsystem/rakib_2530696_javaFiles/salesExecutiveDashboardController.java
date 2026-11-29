package main.carcompanymanagementsystem.rakib_2530696_javaFiles;

import javafx.event.Event;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.layout.AnchorPane;

import java.io.IOException;

public class salesExecutiveDashboardController
{
    @javafx.fxml.FXML
    private AnchorPane partialPane;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void updateOrderStatusOMC(Event event) {
    }

    @javafx.fxml.FXML
    public void manageCarBookingsOMC(Event event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/main/carcompanymanagementsystem/rakib_2530696_FXML/manageCarBookings.fxml"));
        Node node = fxmlLoader.load();
        partialPane.getChildren().setAll(node);
    }

    @javafx.fxml.FXML
    public void processCarOrderOMC(Event event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/main/carcompanymanagementsystem/rakib_2530696_FXML/processCarOrders.fxml"));
        Node node = fxmlLoader.load();
        partialPane.getChildren().setAll(node);
    }

    @javafx.fxml.FXML
    public void processOrderCancelOMC(Event event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/main/carcompanymanagementsystem/rakib_2530696_FXML/processCarOrderCancellations.fxml"));
        Node node = fxmlLoader.load();
        partialPane.getChildren().setAll(node);
    }

    @javafx.fxml.FXML
    public void manageCarCatalogOMC(Event event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/main/carcompanymanagementsystem/rakib_2530696_FXML/manageCarCatalog.fxml"));
        Node node = fxmlLoader.load();
        partialPane.getChildren().setAll(node);
    }

    @javafx.fxml.FXML
    public void processBookingCancellationOMC(Event event)  throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/main/carcompanymanagementsystem/rakib_2530696_FXML/processBookingCancellation.fxml"));
        Node node = fxmlLoader.load();
        partialPane.getChildren().setAll(node);
    }

    @javafx.fxml.FXML
    public void processModifyOMC(Event event) {
    }

    @javafx.fxml.FXML
    public void manageTestDriveOMC(Event event) {
    }
}