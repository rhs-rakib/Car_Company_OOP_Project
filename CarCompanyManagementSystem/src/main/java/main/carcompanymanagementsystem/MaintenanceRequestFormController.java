package main.carcompanymanagementsystem;

import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.stage.Stage;
import main.carcompanymanagementsystem.FairujMahmud_2431412.nonuser.MaintenanceRequest;
import main.carcompanymanagementsystem.FairujMahmud_2431412.utility.AppendableObjectOutputStream;
import javafx.event.ActionEvent;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

import java.io.File;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.time.LocalDate;

public class MaintenanceRequestFormController
{
    @javafx.fxml.FXML
    private TextField requestIdTextField;
    @javafx.fxml.FXML
    private ComboBox<String> machineComboBox;
    @javafx.fxml.FXML
    private ComboBox<String> severityComboBox;
    @javafx.fxml.FXML
    private TextArea descriptionTextArea;

    @javafx.fxml.FXML
    public void initialize() {
        machineComboBox.getItems().addAll("WeldingRobot-01", "PaintSprayer-01", "ConveyorMotor-01");
        severityComboBox.getItems().addAll("Low", "Medium", "Critical");
    }

    private boolean isValid() {
        if (requestIdTextField.getText().isEmpty()) return false;
        if (machineComboBox.getValue() == null) return false;
        if (severityComboBox.getValue() == null) return false;
        if (descriptionTextArea.getText().isEmpty()) return false;
        return true;
    }

    @javafx.fxml.FXML
    public void submitButtonOnAction(ActionEvent actionEvent) {
        if (!isValid()) {
            Alert a = new Alert(Alert.AlertType.ERROR);
            a.setContentText("Please complete all fields.");
            a.showAndWait();
            return;
        }

        try {
            MaintenanceRequest newRequest = new MaintenanceRequest(
                    Integer.parseInt(requestIdTextField.getText()),
                    machineComboBox.getValue(),
                    descriptionTextArea.getText(),
                    severityComboBox.getValue(),
                    "Pending",
                    LocalDate.now()
            );

            File f = new File("MaintenanceRequest.bin");
            FileOutputStream fos = null;
            ObjectOutputStream oos = null;

            if (f.exists()) {
                fos = new FileOutputStream(f, true);
                oos = new AppendableObjectOutputStream(fos);
            } else {
                fos = new FileOutputStream(f);
                oos = new ObjectOutputStream(fos);
            }

            oos.writeObject(newRequest);
            oos.close();

            Alert a = new Alert(Alert.AlertType.INFORMATION);
            a.setContentText("Request #" + newRequest.getRequestId() + " logged for " + newRequest.getMachineId());
            a.showAndWait();

            requestIdTextField.clear();
            descriptionTextArea.clear();
            machineComboBox.setValue(null);
            severityComboBox.setValue(null);
        }
        catch (Exception e) {
            Alert a = new Alert(Alert.AlertType.ERROR);
            a.setContentText("Could not save. Is the Request ID a number?");
            a.showAndWait();
        }
    }
    @javafx.fxml.FXML
    public void viewRequestsButtonOnAction(ActionEvent actionEvent) {
        try {
            FXMLLoader myFxmlLoader =
                    new FXMLLoader(HelloApplication.class.getResource("MaintenanceDashboardView.fxml"));
            Scene nextScene = new Scene(myFxmlLoader.load());
            Stage currentStage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
            currentStage.setScene(nextScene);
            currentStage.show();
        }
        catch (Exception e) {
        }
    }
    @javafx.fxml.FXML
    public void viewMachinesButtonOnAction(ActionEvent actionEvent) {
        try {
            FXMLLoader myFxmlLoader =
                    new FXMLLoader(HelloApplication.class.getResource("MachineListView.fxml"));
            Scene nextScene = new Scene(myFxmlLoader.load());
            Stage currentStage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
            currentStage.setScene(nextScene);
            currentStage.show();
        }
        catch (Exception e) {
        }
    }
}
