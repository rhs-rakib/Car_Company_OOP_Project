package main.carcompanymanagementsystem;

import javafx.scene.control.Alert;
import main.carcompanymanagementsystem.FairujMahmud_2431412.nonuser.MaintenanceRequest;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.File;
import java.io.FileInputStream;
import java.io.ObjectInputStream;
import java.time.LocalDate;

public class MaintenanceDashboardController
{
    @javafx.fxml.FXML
    private TableView<MaintenanceRequest> requestTableView;
    @javafx.fxml.FXML
    private TableColumn<MaintenanceRequest, Integer> idTableColumn;
    @javafx.fxml.FXML
    private TableColumn<MaintenanceRequest, String> machineTableColumn;
    @javafx.fxml.FXML
    private TableColumn<MaintenanceRequest, String> severityTableColumn;
    @javafx.fxml.FXML
    private TableColumn<MaintenanceRequest, String> statusTableColumn;
    @javafx.fxml.FXML
    private TableColumn<MaintenanceRequest, LocalDate> dateTableColumn;
    @javafx.fxml.FXML
    private TableColumn<MaintenanceRequest, String> descTableColumn;

    @javafx.fxml.FXML
    public void initialize() {

        idTableColumn.setCellValueFactory(new PropertyValueFactory<MaintenanceRequest, Integer>("requestId"));
        machineTableColumn.setCellValueFactory(new PropertyValueFactory<MaintenanceRequest, String>("machineId"));
        severityTableColumn.setCellValueFactory(new PropertyValueFactory<MaintenanceRequest, String>("severity"));
        statusTableColumn.setCellValueFactory(new PropertyValueFactory<MaintenanceRequest, String>("status"));
        dateTableColumn.setCellValueFactory(new PropertyValueFactory<MaintenanceRequest, LocalDate>("dateLogged"));
        descTableColumn.setCellValueFactory(new PropertyValueFactory<MaintenanceRequest, String>("description"));

        FileInputStream fis = null;
        ObjectInputStream ois = null;
        File f = new File("MaintenanceRequest.bin");
        try {
            if (f.exists()) {
                fis = new FileInputStream(f);
                ois = new ObjectInputStream(fis);
                MaintenanceRequest aRequest = null;
                while (true) {
                    aRequest = (MaintenanceRequest) ois.readObject();
                    requestTableView.getItems().add(aRequest);
                }
            }
        }
        catch (Exception e) {
            if (ois != null) {
                try {
                    ois.close();
                }
                catch (Exception e2) {
                }
            }
        }
    }

    @javafx.fxml.FXML
    public void backButtonOnAction(ActionEvent actionEvent) {
        try {
            FXMLLoader myFxmlLoader =
                    new FXMLLoader(HelloApplication.class.getResource("MaintenanceRequestFormView.fxml"));
            Scene nextScene = new Scene(myFxmlLoader.load());
            Stage currentStage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
            currentStage.setScene(nextScene);
            currentStage.show();
        }
        catch (Exception e) {
        }
    }
    @javafx.fxml.FXML
    public void orderPartButtonOnAction(ActionEvent actionEvent) {
        MaintenanceRequest selected = requestTableView.getSelectionModel().getSelectedItem();
        if (selected == null) {
            Alert a = new Alert(Alert.AlertType.ERROR);
            a.setContentText("Please select a request from the table first.");
            a.showAndWait();
            return;
        }

        try {
            FXMLLoader myFxmlLoader =
                    new FXMLLoader(HelloApplication.class.getResource("PartOrderFormView.fxml"));
            Scene nextScene = new Scene(myFxmlLoader.load());
            Stage nextStage = new Stage();
            nextStage.setTitle("Order Replacement Part");
            nextStage.setScene(nextScene);
            nextStage.show();

            PartOrderFormController nextController = myFxmlLoader.getController();
            nextController.receiveRequestId(selected.getRequestId());
        }
        catch (Exception e) {
        }
    }
}