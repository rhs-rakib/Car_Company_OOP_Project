package main.carcompanymanagementsystem.rakib_2530696_javaFiles;

import javafx.event.Event;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.*;

public class manageCarCatalogController
{
    @javafx.fxml.FXML
    private TableColumn<displayedCar,String> availabilityCol;
    @javafx.fxml.FXML
    private TextField carCategoryTF;
    @javafx.fxml.FXML
    private TextField basePriceTF;
    @javafx.fxml.FXML
    private Label showInventoryObjectsLabel;
    @javafx.fxml.FXML
    private TextField availabilityTF;
    @javafx.fxml.FXML
    private TableColumn<displayedCar,Integer> modelYearCol;
    @javafx.fxml.FXML
    private TableColumn<displayedCar,Integer> basePriceCol;
    @javafx.fxml.FXML
    private TextField carModelTF;
    @javafx.fxml.FXML
    private TableView<displayedCar> carCatalogTableView;
    @javafx.fxml.FXML
    private TextField carIdTF;
    @javafx.fxml.FXML
    private TableColumn<displayedCar,String> carCategoryCol;
    @javafx.fxml.FXML
    private TableColumn<displayedCar,String> carModelCol;
    @javafx.fxml.FXML
    private TableColumn<displayedCar,Integer> carIdCol;
    @javafx.fxml.FXML
    private TextField modelYearTF;

    @javafx.fxml.FXML
    public void initialize() {
        carIdCol.setCellValueFactory(new PropertyValueFactory<>("carId"));
        carModelCol.setCellValueFactory(new PropertyValueFactory<>("carModel"));
        carCategoryCol.setCellValueFactory(new PropertyValueFactory<>("carCategory"));
        modelYearCol.setCellValueFactory(new PropertyValueFactory<>("modelYear"));
        basePriceCol.setCellValueFactory(new PropertyValueFactory<>("carPrice"));
        availabilityCol.setCellValueFactory(new PropertyValueFactory<>("carAvailability"));

        File f = new File("carCatalogFile.bin");
        if (f.exists()){
            try {
                FileInputStream fis = new FileInputStream(f);
                ObjectInputStream ois = new ObjectInputStream(fis);
                while(true){
                    try{
                        displayedCar car = (displayedCar) ois.readObject();
                        carCatalogTableView.getItems().add(car);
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
    public void AddCarForDisplayOMC(Event event) {
        displayedCar car = new displayedCar(
                Integer.parseInt(carIdTF.getText()), carModelTF.getText(),
                carCategoryTF.getText(), Integer.parseInt(modelYearTF.getText()),
                Integer.parseInt(basePriceTF.getText()), availabilityTF.getText()
        );

        File carCatalogFile = new File("carCatalogFile.bin");
        FileOutputStream fos;
        ObjectOutputStream oos;
        try{
            if(carCatalogFile.exists()){
                fos = new FileOutputStream(carCatalogFile,true);
                oos = new AppendableObjectOutputStream(fos);
            }
            else{
                fos = new FileOutputStream(carCatalogFile);
                oos = new ObjectOutputStream(fos);
            }
            oos.writeObject(car);
            oos.close();
            carCatalogTableView.getItems().add(car);
        }
        catch(Exception e){
            e.printStackTrace();
        }

    }

    @javafx.fxml.FXML
    public void showInventoryRecordsOMC(Event event) {
        File f = new File("inventoryCarsFile.bin");
        String records = "";

        try {
            FileInputStream fis = new FileInputStream(f);
            ObjectInputStream ois = new ObjectInputStream(fis);

            while (true) {
                try {
                    InventoryCars car = (InventoryCars) ois.readObject();
                    records += car.toString() + "\n\n";
                }
                catch (EOFException eof) {
                    break;
                }
            }
            showInventoryObjectsLabel.setText(records);

        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }
}