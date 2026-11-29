package main.carcompanymanagementsystem.rakib_2530696_javaFiles;

import javafx.event.Event;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class cancelCarOrderController
{
    @javafx.fxml.FXML
    private TableView<CarOrder> allOrdersTableView;
    @javafx.fxml.FXML
    private TableColumn<CarOrder,String> nameCol;
    @javafx.fxml.FXML
    private TableColumn<CarOrder,String> orderCarModelCol;
    @javafx.fxml.FXML
    private TableColumn<CarOrder,Integer> orderIdCol;
    @javafx.fxml.FXML
    private TableColumn<CarOrder,Integer> priceCol;
    @javafx.fxml.FXML
    private TableColumn<CarOrder,String> statusCol1;
    @javafx.fxml.FXML
    private TableColumn<CarOrder, LocalDate> dateCol;

    @javafx.fxml.FXML
    public void initialize() {
        orderIdCol.setCellValueFactory(new PropertyValueFactory<>("orderId"));
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));
        orderCarModelCol.setCellValueFactory(new PropertyValueFactory<>("carModel"));
        priceCol.setCellValueFactory(new PropertyValueFactory<>("carPrice"));
        dateCol.setCellValueFactory(new PropertyValueFactory<>("orderDate"));
        statusCol1.setCellValueFactory(new PropertyValueFactory<>("approvalStatus"));

        loadCarOrders();
    }

    private void loadCarOrders() {
        //allOrdersTableView.getItems().clear();

        File f = new File("CarOrdersFile.bin");
        if (f.exists()) {

            try {
                FileInputStream fis = new FileInputStream(f);
                ObjectInputStream ois = new ObjectInputStream(fis);

                while(true) {
                    try {
                        CarOrder order = (CarOrder) ois.readObject();
                        allOrdersTableView.getItems().add(order);
                    }
                    catch (EOFException e) {
                        break;
                    }
                }

            }
            catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private void updateCarOrderFile(CarOrder selectedOrder) {

        File f = new File("CarOrdersFile.bin");
        ArrayList<CarOrder> orders = new ArrayList<>();

        try {
            FileInputStream fis = new FileInputStream(f);
            ObjectInputStream ois = new ObjectInputStream(fis);

            while(true) {
                try {
                    CarOrder order = (CarOrder) ois.readObject();
                    orders.add(order);
                }
                catch (EOFException e) {
                    break;
                }
            }
            ois.close();
            fis.close();
        }
        catch (Exception e) {
            e.printStackTrace();
        }

        for (CarOrder order : orders) {
            if (order.getOrderId() == selectedOrder.getOrderId()) {
                order.setApprovalStatus(selectedOrder.getApprovalStatus());
                break;
            }
        }

        try {
            FileOutputStream fos = new FileOutputStream(f);
            ObjectOutputStream oos = new ObjectOutputStream(fos);

            for (CarOrder order : orders) {
                oos.writeObject(order);
            }
            oos.close();
            fos.close();
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }

    @javafx.fxml.FXML
    public void orderCancelButtonOMC(Event event) {
        CarOrder selectedOrder =
                allOrdersTableView.getSelectionModel().getSelectedItem();

        if (selectedOrder == null) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setContentText("Please select an order first.");
            alert.showAndWait();
            return;
        }

        if (!selectedOrder.getApprovalStatus().equals("Pending")) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setHeaderText("Invalid Cancellation");
            alert.setContentText("You can only cancel orders that are Pending.");
            alert.showAndWait();
            return;
        }

        selectedOrder.setApprovalStatus("Cancellation Requested");

        updateCarOrderFile(selectedOrder);

        allOrdersTableView.refresh();

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setHeaderText("Cancellation Requested");
        alert.setContentText("Your order has been requested for cancellation successfully.");
        alert.showAndWait();
    }
}