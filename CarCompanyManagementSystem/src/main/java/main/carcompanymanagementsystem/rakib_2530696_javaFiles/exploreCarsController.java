package main.carcompanymanagementsystem.rakib_2530696_javaFiles;

import javafx.event.Event;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.*;
import java.util.ArrayList;

public class exploreCarsController
{
    @javafx.fxml.FXML
    private TableView<displayedCar> allCarsTableView;
    @javafx.fxml.FXML
    private TableColumn<displayedCar,Integer> modelYearCol;
    @javafx.fxml.FXML
    private TableColumn<displayedCar,Integer> basePriceCol;
    @javafx.fxml.FXML
    private TableColumn<displayedCar,String> availabilityCol;
    @javafx.fxml.FXML
    private ComboBox<String> carCategoryComboBox;
    @javafx.fxml.FXML
    private CheckBox isAvailableCheckBox;
    @javafx.fxml.FXML
    private TextField maxPriceTF;
    @javafx.fxml.FXML
    private ComboBox<Integer> modelYearComboBox;
    @javafx.fxml.FXML
    private TableColumn<displayedCar,String> carCategoryCol;
    @javafx.fxml.FXML
    private TableColumn<displayedCar,String> carModelCol;
    @javafx.fxml.FXML
    private ComboBox<String> carModelComboBox;
    @javafx.fxml.FXML
    private TextField basePriceTF;

    @javafx.fxml.FXML
    public void initialize() {
        carModelCol.setCellValueFactory(new PropertyValueFactory<>("carModel"));
        carCategoryCol.setCellValueFactory(new PropertyValueFactory<>("carCategory"));
        modelYearCol.setCellValueFactory(new PropertyValueFactory<>("modelYear"));
        basePriceCol.setCellValueFactory(new PropertyValueFactory<>("carPrice"));
        availabilityCol.setCellValueFactory(new PropertyValueFactory<>("carAvailability"));

        carModelComboBox.getItems().addAll("Corolla","Prius","Camry","Hilux","Fortuner");
        carCategoryComboBox.getItems().addAll("SUV","Sedan","Pickup");
        modelYearComboBox.getItems().addAll(2023,2034,2025,2026);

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

    @javafx.fxml.FXML
    public void filterAndLoadOMC(Event event) {
        String carModel = carModelComboBox.getValue();
        String carCategory = carCategoryComboBox.getValue();
        int modelYear = modelYearComboBox.getValue();
        int minPrice = Integer.parseInt(basePriceTF.getText());
        int maxPrice = Integer.parseInt(maxPriceTF.getText());
        boolean isAvailable = isAvailableCheckBox.isSelected();

        allCarsTableView.getItems().clear();

        ArrayList<displayedCar> cars = new ArrayList<>();
        File f = new File("carCatalogFile.bin");
        try{
            FileInputStream fis = new FileInputStream(f);
            ObjectInputStream ois = new ObjectInputStream(fis);
            while(true){
                try {
                    displayedCar car = (displayedCar) ois.readObject();
                    cars.add(car);
                }
                catch(EOFException e){
                    break;
                }
            }
        }
        catch (Exception e){
            e.printStackTrace();
        }

        for(displayedCar car: cars){
            if (car.getCarModel().equals(carModel)
                && car.getCarCategory().equals(carCategory)
                && car.getModelYear() == modelYear
                && car.getCarPrice() >= minPrice
                && car.getCarPrice() <= maxPrice
                && (!isAvailable || car.getCarAvailability().equals("Available"))){

                allCarsTableView.getItems().add(car);
            }
        }
    }
}