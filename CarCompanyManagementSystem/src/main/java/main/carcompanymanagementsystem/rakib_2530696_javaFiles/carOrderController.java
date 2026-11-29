package main.carcompanymanagementsystem.rakib_2530696_javaFiles;

import javafx.event.Event;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class carOrderController
{
    @javafx.fxml.FXML
    private TextField nameTF;
    @javafx.fxml.FXML
    private TableColumn<displayedCar,String> availabilityCol;
    @javafx.fxml.FXML
    private TableColumn<CarOrder,Integer> orderIdCol;
    @javafx.fxml.FXML
    private TableColumn<CarOrder,Integer> priceCol;
    @javafx.fxml.FXML
    private TableView<displayedCar> allCarsTableView;
    @javafx.fxml.FXML
    private TableColumn<displayedCar,Integer> modelYearCol;
    @javafx.fxml.FXML
    private TableColumn<displayedCar,Integer> basePriceCol;
    @javafx.fxml.FXML
    private TableView<CarOrder> allOrdersTableView;
    @javafx.fxml.FXML
    private TableColumn<CarOrder,String> nameCol;
    @javafx.fxml.FXML
    private TextField orderIdTF;
    @javafx.fxml.FXML
    private TableColumn<displayedCar,String> carCategoryCol;
    @javafx.fxml.FXML
    private TableColumn<displayedCar,String> carModelCol;
    @javafx.fxml.FXML
    private TableColumn<CarOrder,String> orderCarModelCol;
    @javafx.fxml.FXML
    private DatePicker orderDatePicker;
    @javafx.fxml.FXML
    private TableColumn<CarOrder,String> statusCol1;
    @javafx.fxml.FXML
    private TableColumn<CarOrder, LocalDate> dateCol;

    @javafx.fxml.FXML
    public void initialize() {
        carModelCol.setCellValueFactory(new PropertyValueFactory<>("carModel"));
        carCategoryCol.setCellValueFactory(new PropertyValueFactory<>("carCategory"));
        modelYearCol.setCellValueFactory(new PropertyValueFactory<>("modelYear"));
        basePriceCol.setCellValueFactory(new PropertyValueFactory<>("carPrice"));
        availabilityCol.setCellValueFactory(new PropertyValueFactory<>("carAvailability"));

        orderIdCol.setCellValueFactory(new PropertyValueFactory<>("orderId"));
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));
        orderCarModelCol.setCellValueFactory(new PropertyValueFactory<>("carModel"));
        priceCol.setCellValueFactory(new PropertyValueFactory<>("carPrice"));
        dateCol.setCellValueFactory(new PropertyValueFactory<>("orderDate"));
        statusCol1.setCellValueFactory(new PropertyValueFactory<>("approvalStatus"));

        loadCarCatalog();
        loadCarOrders();
    }

    private void loadCarCatalog() {
        allCarsTableView.getItems().clear();

        File f = new File("carCatalogFile.bin");
        if (f.exists()){
            try {
                FileInputStream fis = new FileInputStream(f);
                ObjectInputStream ois = new ObjectInputStream(fis);
                while(true){
                    try{
                        displayedCar car = (displayedCar) ois.readObject();
                        allCarsTableView.getItems().add(car);
                    }
                    catch(EOFException e){
                        break;
                    }
                }
            }
            catch(Exception e){
                e.printStackTrace();
            }
        }
    }

    private void loadCarOrders() {
        allOrdersTableView.getItems().clear();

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

    private void saveCarOrder(CarOrder newOrder) {

        File CarOrdersFile = new File("CarOrdersFile.bin");
        FileOutputStream fos;
        ObjectOutputStream oos;
        try{
            if(CarOrdersFile.exists()){
                fos = new FileOutputStream(CarOrdersFile,true);
                oos = new AppendableObjectOutputStream(fos);
            }
            else{
                fos = new FileOutputStream(CarOrdersFile);
                oos = new ObjectOutputStream(fos);
            }
            oos.writeObject(newOrder);
            oos.close();
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }

    private void updateCarAvailabilityInCarCatalog(displayedCar selectedCar) {

        File f = new File("carCatalogFile.bin");

        ArrayList<displayedCar> cars = new ArrayList<>();

        try{
            FileInputStream fis = new FileInputStream(f);
            ObjectInputStream ois = new ObjectInputStream(fis);
            while(true) {
                try{
                    displayedCar car = (displayedCar) ois.readObject();
                    cars.add(car);
                }
                catch (EOFException e) {
                    break;
                }
            }

        }
        catch (Exception e) {
            e.printStackTrace();
        }

        for (displayedCar car : cars) {

            if (car.getCarModel().equals(selectedCar.getCarModel())
                    && car.getCarCategory().equals(selectedCar.getCarCategory())
                    && car.getModelYear() == selectedCar.getModelYear()) {

                car.setCarAvailability("Ordered");
                break;
            }
        }

        try{
            FileOutputStream fos = new FileOutputStream(f);
            ObjectOutputStream oos = new ObjectOutputStream(fos);

            for (displayedCar car : cars) {
                oos.writeObject(car);
            }
            oos.close();
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }

    @javafx.fxml.FXML
    public void placeAnOrderOMC(Event event) {
        displayedCar selectedCar = allCarsTableView.getSelectionModel().getSelectedItem();

        if (selectedCar == null) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("No Car Selected");
            alert.setHeaderText(null);
            alert.setContentText("Please select a car from the table.");
            alert.showAndWait();
            return;
        }

        if (nameTF.getText().isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Missing Information");
            alert.setHeaderText(null);
            alert.setContentText("Please enter your name.");
            alert.showAndWait();
            return;
        }

        if (orderIdTF.getText().isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Missing Information");
            alert.setHeaderText(null);
            alert.setContentText("Please enter an Order ID.");
            alert.showAndWait();
            return;
        }

        if ((orderDatePicker.getValue() == null) || orderDatePicker.getValue().isBefore(LocalDate.now())) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Invalid Date");
            alert.setHeaderText(null);
            alert.setContentText("Please select a valid order date.");
            alert.showAndWait();
            return;
        }

        if (!selectedCar.getCarAvailability().equals("Available")) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Car Not Available");
            alert.setHeaderText(null);
            alert.setContentText("This car is no longer available for ordering.");
            alert.showAndWait();
            return;
        }

        CarOrder aCarOrder = new CarOrder(
                nameTF.getText(),
                Integer.parseInt(orderIdTF.getText()),
                orderDatePicker.getValue(),
                selectedCar.getCarCategory(),
                selectedCar.getCarModel(),
                selectedCar.getModelYear(),
                selectedCar.getCarPrice()

        );

        saveCarOrder(aCarOrder);

        updateCarAvailabilityInCarCatalog(selectedCar);

        loadCarOrders();
        loadCarCatalog();

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Order Placed");
        alert.setHeaderText(null);
        alert.setContentText("Your car order has been placed successfully!" + "\n" + "You have to wait for the Sales Executive to Confirm your Order.");
        alert.showAndWait();

        nameTF.clear();
        orderIdTF.clear();
        orderDatePicker.setValue(null);
    }
}