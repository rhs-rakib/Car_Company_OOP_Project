package main.carcompanymanagementsystem;

import main.carcompanymanagementsystem.FairujMahmud_2431412.nonuser.VehicleBuild;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextArea;
import javafx.stage.Stage;

import java.io.File;
import java.io.FileInputStream;
import java.io.ObjectInputStream;
import java.time.LocalDate;

public class ProductionSummaryController
{
    @javafx.fxml.FXML
    private ComboBox<String> periodComboBox;
    @javafx.fxml.FXML
    private DatePicker datePicker;
    @javafx.fxml.FXML
    private TextArea resultTextArea;

    @javafx.fxml.FXML
    public void initialize() {
        periodComboBox.getItems().addAll("Daily", "Weekly");
        periodComboBox.setValue("Daily");
        datePicker.setValue(LocalDate.now());
    }

    @javafx.fxml.FXML
    public void generateButtonOnAction(ActionEvent actionEvent) {
        if (periodComboBox.getValue() == null || datePicker.getValue() == null) {
            Alert a = new Alert(Alert.AlertType.ERROR);
            a.setContentText("Please select a period and a date.");
            a.showAndWait();
            return;
        }

        LocalDate picked = datePicker.getValue();
        if (picked.isAfter(LocalDate.now())) {
            Alert a = new Alert(Alert.AlertType.ERROR);
            a.setContentText("Cannot generate report for a future date.");
            a.showAndWait();
            return;
        }

        LocalDate start = picked;
        if (periodComboBox.getValue().equals("Weekly")) {
            start = picked.minusDays(6);
        }

        int total = 0;
        int completed = 0;
        int line1 = 0;
        int line2 = 0;

        ObjectInputStream ois = null;
        File f = new File("VehicleBuild.bin");
        try {
            if (f.exists()) {
                ois = new ObjectInputStream(new FileInputStream(f));
                VehicleBuild aBuild = null;
                while (true) {
                    aBuild = (VehicleBuild) ois.readObject();
                    LocalDate d = aBuild.getDateAssigned();
                    if (!d.isBefore(start) && !d.isAfter(picked)) {
                        total++;
                        if (aBuild.getCurrentStage().equals("QC")) {
                            completed++;
                        }
                        if (aBuild.getLineId().equals("Line 1")) {
                            line1++;
                        }
                        else if (aBuild.getLineId().equals("Line 2")) {
                            line2++;
                        }
                    }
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

        if (total == 0) {
            resultTextArea.setText("No vehicles found for this period.");
            return;
        }

        double rate = completed * 100.0 / total;

        String report = "Period: " + periodComboBox.getValue() + "\n"
                + "From: " + start + "   To: " + picked + "\n\n"
                + "Total vehicles assigned: " + total + "\n"
                + "Completed (reached QC): " + completed + "\n"
                + "Completion rate: " + String.format("%.1f", rate) + "%\n\n"
                + "Vehicles per line:\n"
                + "Line 1: " + line1 + "\n"
                + "Line 2: " + line2;

        resultTextArea.setText(report);
    }

    @javafx.fxml.FXML
    public void backButtonOnAction(ActionEvent actionEvent) {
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
