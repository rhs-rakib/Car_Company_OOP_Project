package main.carcompanymanagementsystem;

import main.carcompanymanagementsystem.FairujMahmud_2431412.nonuser.VehicleBuild;
import main.carcompanymanagementsystem.FairujMahmud_2431412.utility.AppendableObjectOutputStream;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.File;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.time.LocalDate;

public class AssignOrderFormController
{
    @javafx.fxml.FXML
    private TextField buildIdTextField;
    @javafx.fxml.FXML
    private TextField orderIdTextField;
    @javafx.fxml.FXML
    private ComboBox<String> vehicleTypeComboBox;
    @javafx.fxml.FXML
    private ComboBox<String> lineComboBox;

    @javafx.fxml.FXML
    public void initialize() {
        vehicleTypeComboBox.getItems().addAll("Sedan", "SUV", "Truck");
        lineComboBox.getItems().addAll("Line 1", "Line 2", "Line 3 (Under Maintenance)");
    }

    private boolean isValid() {
        if (buildIdTextField.getText().isEmpty()) return false;
        if (orderIdTextField.getText().isEmpty()) return false;
        if (vehicleTypeComboBox.getValue() == null) return false;
        if (lineComboBox.getValue() == null) return false;
        return true;
    }

    @javafx.fxml.FXML
    public void assignButtonOnAction(ActionEvent actionEvent) {
        if (!isValid()) {
            Alert a = new Alert(Alert.AlertType.ERROR);
            a.setContentText("Please complete all fields.");
            a.showAndWait();
            return;
        }

        if (lineComboBox.getValue().contains("Maintenance")) {
            Alert a = new Alert(Alert.AlertType.ERROR);
            a.setContentText("Line unavailable, select another.");
            a.showAndWait();
            return;
        }

        try {
            VehicleBuild newBuild = new VehicleBuild(
                    Integer.parseInt(buildIdTextField.getText()),
                    Integer.parseInt(orderIdTextField.getText()),
                    vehicleTypeComboBox.getValue(),
                    lineComboBox.getValue(),
                    "Body Shop",
                    LocalDate.now()
            );

            File f = new File("VehicleBuild.bin");
            FileOutputStream fos = null;
            ObjectOutputStream oos = null;

            if (f.exists()) {
                fos = new FileOutputStream(f, true);
                oos = new AppendableObjectOutputStream(fos);
            } else {
                fos = new FileOutputStream(f);
                oos = new ObjectOutputStream(fos);
            }

            oos.writeObject(newBuild);
            oos.close();

            Alert a = new Alert(Alert.AlertType.INFORMATION);
            a.setContentText("Order #" + newBuild.getOrderId() + " assigned to " + newBuild.getLineId() + ", Stage: Body Shop");
            a.showAndWait();

            buildIdTextField.clear();
            orderIdTextField.clear();
            vehicleTypeComboBox.setValue(null);
            lineComboBox.setValue(null);
        }
        catch (Exception e) {
            Alert a = new Alert(Alert.AlertType.ERROR);
            a.setContentText("Could not save. Are Build ID and Order ID numbers?");
            a.showAndWait();
        }
    }

    @javafx.fxml.FXML
    public void viewDashboardButtonOnAction(ActionEvent actionEvent) {
        try {
            FXMLLoader myFxmlLoader =
                    new FXMLLoader(HelloApplication.class.getResource("SupervisorDashboardView.fxml"));
            Scene nextScene = new Scene(myFxmlLoader.load());
            Stage currentStage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
            currentStage.setScene(nextScene);
            currentStage.show();
        }
        catch (Exception e) {
        }
    }
}
