package main.carcompanymanagementsystem;

import main.carcompanymanagementsystem.FairujMahmud_2431412.nonuser.PartOrder;
import main.carcompanymanagementsystem.FairujMahmud_2431412.utility.AppendableObjectOutputStream;
import javafx.event.ActionEvent;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.time.LocalDate;

public class PartOrderFormController
{
    @javafx.fxml.FXML
    private Label requestLabel;
    @javafx.fxml.FXML
    private TextField partOrderIdTextField;
    @javafx.fxml.FXML
    private ComboBox<String> partComboBox;
    @javafx.fxml.FXML
    private TextField quantityTextField;

    private int receivedRequestId;

    @javafx.fxml.FXML
    public void initialize() {
        partComboBox.getItems().addAll("Welding Tip", "Spray Nozzle", "Conveyor Belt", "Motor Bearing");
    }

    public void receiveRequestId(int id) {
        receivedRequestId = id;
        requestLabel.setText("Order Replacement Part for Request #" + id);
    }

    private boolean isValid() {
        if (partOrderIdTextField.getText().isEmpty()) return false;
        if (partComboBox.getValue() == null) return false;
        if (quantityTextField.getText().isEmpty()) return false;
        return true;
    }

    private boolean isDuplicate(String partName) {
        boolean found = false;
        File f = new File("PartOrder.bin");
        ObjectInputStream ois = null;
        try {
            if (f.exists()) {
                ois = new ObjectInputStream(new FileInputStream(f));
                while (true) {
                    PartOrder p = (PartOrder) ois.readObject();
                    if (p.getRequestId() == receivedRequestId && p.getPartName().equals(partName)) {
                        found = true;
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
        return found;
    }

    @javafx.fxml.FXML
    public void submitOrderButtonOnAction(ActionEvent actionEvent) {
        if (!isValid()) {
            Alert a = new Alert(Alert.AlertType.ERROR);
            a.setContentText("Please select a part and enter all fields.");
            a.showAndWait();
            return;
        }

        try {
            int qty = Integer.parseInt(quantityTextField.getText());
            if (qty <= 0) {
                Alert a = new Alert(Alert.AlertType.ERROR);
                a.setContentText("Quantity must be greater than 0.");
                a.showAndWait();
                return;
            }

            String partName = partComboBox.getValue();
            if (isDuplicate(partName)) {
                Alert a = new Alert(Alert.AlertType.WARNING);
                a.setContentText("A part order for this request is already pending.");
                a.showAndWait();
                return;
            }

            PartOrder newOrder = new PartOrder(
                    Integer.parseInt(partOrderIdTextField.getText()),
                    receivedRequestId,
                    partName,
                    qty,
                    "Ordered",
                    LocalDate.now()
            );

            File f = new File("PartOrder.bin");
            FileOutputStream fos = null;
            ObjectOutputStream oos = null;

            if (f.exists()) {
                fos = new FileOutputStream(f, true);
                oos = new AppendableObjectOutputStream(fos);
            } else {
                fos = new FileOutputStream(f);
                oos = new ObjectOutputStream(fos);
            }

            oos.writeObject(newOrder);
            oos.close();

            Alert a = new Alert(Alert.AlertType.INFORMATION);
            a.setContentText("Order placed: " + partName + " x" + qty + " for Request #" + receivedRequestId);
            a.showAndWait();

            Stage thisStage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
            thisStage.close();
        }
        catch (Exception e) {
            Alert a = new Alert(Alert.AlertType.ERROR);
            a.setContentText("Could not save. Are Part Order ID and Quantity numbers?");
            a.showAndWait();
        }
    }
}
