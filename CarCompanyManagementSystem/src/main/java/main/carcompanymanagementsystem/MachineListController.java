package main.carcompanymanagementsystem;

import main.carcompanymanagementsystem.FairujMahmud_2431412.nonuser.Machine;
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

public class MachineListController
{
    @javafx.fxml.FXML
    private TableView<Machine> machineTableView;
    @javafx.fxml.FXML
    private TableColumn<Machine, String> idTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Machine, String> typeTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Machine, String> statusTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Machine, LocalDate> lastTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Machine, Integer> daysTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Machine, Integer> intervalTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Machine, String> flagTableColumn;

    private ArrayList<Machine> machineList = new ArrayList<Machine>();

    @javafx.fxml.FXML
    public void initialize() {
        idTableColumn.setCellValueFactory(new PropertyValueFactory<Machine, String>("machineId"));
        typeTableColumn.setCellValueFactory(new PropertyValueFactory<Machine, String>("machineType"));
        statusTableColumn.setCellValueFactory(new PropertyValueFactory<Machine, String>("status"));
        lastTableColumn.setCellValueFactory(new PropertyValueFactory<Machine, LocalDate>("lastMaintenanceDate"));
        daysTableColumn.setCellValueFactory(new PropertyValueFactory<Machine, Integer>("daysSinceMaintenance"));
        intervalTableColumn.setCellValueFactory(new PropertyValueFactory<Machine, Integer>("maintenanceIntervalDays"));
        flagTableColumn.setCellValueFactory(new PropertyValueFactory<Machine, String>("maintenanceFlag"));

        loadFromFile();
    }

    private void loadFromFile() {
        machineList.clear();
        machineTableView.getItems().clear();

        ObjectInputStream ois = null;
        File f = new File("Machine.bin");
        try {
            if (f.exists()) {
                ois = new ObjectInputStream(new FileInputStream(f));
                Machine aMachine = null;
                while (true) {
                    aMachine = (Machine) ois.readObject();
                    machineList.add(aMachine);
                    machineTableView.getItems().add(aMachine);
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

    private void saveToFile() {
        try {
            ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("Machine.bin"));
            for (Machine m : machineList) {
                oos.writeObject(m);
            }
            oos.close();
        }
        catch (Exception e) {
            Alert a = new Alert(Alert.AlertType.ERROR);
            a.setContentText("Could not save changes.");
            a.showAndWait();
        }
    }

    @javafx.fxml.FXML
    public void runDiagnosticsButtonOnAction(ActionEvent actionEvent) {
        Machine selected = machineTableView.getSelectionModel().getSelectedItem();
        if (selected == null) {
            Alert a = new Alert(Alert.AlertType.ERROR);
            a.setContentText("Please select a machine first.");
            a.showAndWait();
            return;
        }

        if (selected.getStatus().equals("Out of Service")) {
            Alert a = new Alert(Alert.AlertType.ERROR);
            a.setContentText("Machine is out of service, diagnostics skipped.");
            a.showAndWait();
            return;
        }

        String result = selected.runDiagnostics();
        selected.setLastMaintenanceDate(LocalDate.now());
        saveToFile();
        loadFromFile();

        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setContentText(selected.getMachineType() + " " + selected.getMachineId() + ": " + result);
        a.showAndWait();
    }

    @javafx.fxml.FXML
    public void outOfServiceButtonOnAction(ActionEvent actionEvent) {
        Machine selected = machineTableView.getSelectionModel().getSelectedItem();
        if (selected == null) {
            Alert a = new Alert(Alert.AlertType.ERROR);
            a.setContentText("Please select a machine first.");
            a.showAndWait();
            return;
        }
        selected.setStatus("Out of Service");
        saveToFile();
        loadFromFile();
    }

    @javafx.fxml.FXML
    public void backInServiceButtonOnAction(ActionEvent actionEvent) {
        Machine selected = machineTableView.getSelectionModel().getSelectedItem();
        if (selected == null) {
            Alert a = new Alert(Alert.AlertType.ERROR);
            a.setContentText("Please select a machine first.");
            a.showAndWait();
            return;
        }
        selected.setStatus("OK");
        saveToFile();
        loadFromFile();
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
}
