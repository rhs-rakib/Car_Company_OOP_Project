package main.carcompanymanagementsystem;

import main.carcompanymanagementsystem.FairujMahmud_2431412.nonuser.VehicleBuild;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.time.LocalDate;
import java.util.ArrayList;

public class SupervisorDashboardController
{
    @javafx.fxml.FXML
    private TableView<VehicleBuild> buildTableView;
    @javafx.fxml.FXML
    private TableColumn<VehicleBuild, Integer> buildIdTableColumn;
    @javafx.fxml.FXML
    private TableColumn<VehicleBuild, Integer> orderIdTableColumn;
    @javafx.fxml.FXML
    private TableColumn<VehicleBuild, String> typeTableColumn;
    @javafx.fxml.FXML
    private TableColumn<VehicleBuild, String> lineTableColumn;
    @javafx.fxml.FXML
    private TableColumn<VehicleBuild, String> stageTableColumn;
    @javafx.fxml.FXML
    private TableColumn<VehicleBuild, LocalDate> dateTableColumn;

    private ArrayList<VehicleBuild> buildList = new ArrayList<VehicleBuild>();

    @javafx.fxml.FXML
    public void initialize() {
        buildIdTableColumn.setCellValueFactory(new PropertyValueFactory<VehicleBuild, Integer>("buildId"));
        orderIdTableColumn.setCellValueFactory(new PropertyValueFactory<VehicleBuild, Integer>("orderId"));
        typeTableColumn.setCellValueFactory(new PropertyValueFactory<VehicleBuild, String>("vehicleType"));
        lineTableColumn.setCellValueFactory(new PropertyValueFactory<VehicleBuild, String>("lineId"));
        stageTableColumn.setCellValueFactory(new PropertyValueFactory<VehicleBuild, String>("currentStage"));
        dateTableColumn.setCellValueFactory(new PropertyValueFactory<VehicleBuild, LocalDate>("dateAssigned"));

        loadFromFile();
    }

    private void loadFromFile() {
        buildList.clear();
        buildTableView.getItems().clear();

        ObjectInputStream ois = null;
        File f = new File("VehicleBuild.bin");
        try {
            if (f.exists()) {
                ois = new ObjectInputStream(new FileInputStream(f));
                VehicleBuild aBuild = null;
                while (true) {
                    aBuild = (VehicleBuild) ois.readObject();
                    buildList.add(aBuild);
                    buildTableView.getItems().add(aBuild);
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
    public void moveStageButtonOnAction(ActionEvent actionEvent) {
        VehicleBuild selected = buildTableView.getSelectionModel().getSelectedItem();
        if (selected == null) {
            Alert a = new Alert(Alert.AlertType.ERROR);
            a.setContentText("Please select a vehicle from the table first.");
            a.showAndWait();
            return;
        }

        String current = selected.getCurrentStage();
        String next = "";
        if (current.equals("Body Shop")) next = "Paint";
        else if (current.equals("Paint")) next = "Assembly";
        else if (current.equals("Assembly")) next = "QC";
        else {
            Alert a = new Alert(Alert.AlertType.ERROR);
            a.setContentText("Vehicle already at final stage.");
            a.showAndWait();
            return;
        }

        selected.setCurrentStage(next);

        try {
            FileOutputStream fos = new FileOutputStream("VehicleBuild.bin");
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            for (VehicleBuild b : buildList) {
                oos.writeObject(b);
            }
            oos.close();
        }
        catch (Exception e) {
            Alert a = new Alert(Alert.AlertType.ERROR);
            a.setContentText("Could not save the new stage.");
            a.showAndWait();
        }

        loadFromFile();
    }

    @javafx.fxml.FXML
    public void backButtonOnAction(ActionEvent actionEvent) {
        try {
            FXMLLoader myFxmlLoader =
                    new FXMLLoader(HelloApplication.class.getResource("AssignOrderFormView.fxml"));
            Scene nextScene = new Scene(myFxmlLoader.load());
            Stage currentStage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
            currentStage.setScene(nextScene);
            currentStage.show();
        }
        catch (Exception e) {
        }
    }
    @javafx.fxml.FXML
    public void viewSummaryButtonOnAction(ActionEvent actionEvent) {
        try {
            FXMLLoader myFxmlLoader =
                    new FXMLLoader(HelloApplication.class.getResource("ProductionSummaryView.fxml"));
            Scene nextScene = new Scene(myFxmlLoader.load());
            Stage currentStage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
            currentStage.setScene(nextScene);
            currentStage.show();
        }
        catch (Exception e) {
        }
    }
}
