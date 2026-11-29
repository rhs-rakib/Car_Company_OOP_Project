package main.carcompanymanagementsystem;

import main.carcompanymanagementsystem.FairujMahmud_2431412.User;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.FileInputStream;
import java.io.ObjectInputStream;

public class LoginViewController
{
    @javafx.fxml.FXML
    private TextField idTextField;
    @javafx.fxml.FXML
    private PasswordField pwPasswordField;
    @javafx.fxml.FXML
    private ComboBox<String> userTypeComboBox;

    @javafx.fxml.FXML
    public void initialize() {
        userTypeComboBox.getItems().addAll("Maintenance Technician", "Production Line Supervisor");
    }

    private boolean isValid() {
        if (idTextField.getText().isEmpty()) return false;
        if (pwPasswordField.getText().isEmpty()) return false;
        if (userTypeComboBox.getValue() == null) return false;
        return true;
    }

    @javafx.fxml.FXML
    public void loginButtonOnAction(ActionEvent actionEvent) {
        if (!isValid()) {
            Alert a = new Alert(Alert.AlertType.ERROR);
            a.setContentText("Please enter ID, password and select a user type.");
            a.showAndWait();
            return;
        }

        int givenId = 0;
        try {
            givenId = Integer.parseInt(idTextField.getText());
        }
        catch (Exception e) {
            Alert a = new Alert(Alert.AlertType.ERROR);
            a.setContentText("ID must be a number.");
            a.showAndWait();
            return;
        }

        String fileName = "";
        String nextFxml = "";
        if (userTypeComboBox.getValue().equals("Maintenance Technician")) {
            fileName = "MaintenanceTechnician.bin";
            nextFxml = "MaintenanceRequestFormView.fxml";
        }
        else {
            fileName = "ProductionLineSupervisor.bin";
            nextFxml = "AssignOrderFormView.fxml";
        }

        boolean matched = false;
        ObjectInputStream ois = null;
        try {
            ois = new ObjectInputStream(new FileInputStream(fileName));
            User aUser = null;
            while (true) {
                aUser = (User) ois.readObject();
                if (aUser.getId() == givenId && aUser.getPw().equals(pwPasswordField.getText())) {
                    matched = true;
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

        if (!matched) {
            Alert a = new Alert(Alert.AlertType.ERROR);
            a.setContentText("Oops! ID or password mismatch. Login failed.");
            a.showAndWait();
            return;
        }

        try {
            FXMLLoader myFxmlLoader = new FXMLLoader(HelloApplication.class.getResource(nextFxml));
            Scene nextScene = new Scene(myFxmlLoader.load());
            Stage nextStage = new Stage();
            nextStage.setTitle(userTypeComboBox.getValue());
            nextStage.setScene(nextScene);
            nextStage.show();

            Stage loginStage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
            loginStage.close();
        }
        catch (Exception e) {
        }
    }
}
