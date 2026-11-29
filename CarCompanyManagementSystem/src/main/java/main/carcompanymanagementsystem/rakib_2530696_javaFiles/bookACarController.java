package main.carcompanymanagementsystem.rakib_2530696_javaFiles;

import javafx.event.Event;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.*;
import java.time.LocalDate;

import static main.carcompanymanagementsystem.rakib_2530696_javaFiles.displayedCar.checkCarInCatalog;

public class bookACarController
{
    @javafx.fxml.FXML
    private TableColumn<BookingList,Integer> modelYearCol;
    @javafx.fxml.FXML
    private TableView<BookingList> bookingListTableView;
    @javafx.fxml.FXML
    private ComboBox<String> carCategoryComboBox;
    @javafx.fxml.FXML
    private ComboBox<Integer> modelYearComboBox;
    @javafx.fxml.FXML
    private TableColumn<BookingList,String> carModelCol;
    @javafx.fxml.FXML
    private TableColumn<BookingList,String> approvalStatusCol;
    @javafx.fxml.FXML
    private ComboBox<String> carModelComboBox;
    @javafx.fxml.FXML
    private ComboBox<String> colorComboBox;
    @javafx.fxml.FXML
    private TableColumn<BookingList, LocalDate> bookingDateCol;
    @javafx.fxml.FXML
    private DatePicker bookingDatePicker;
    @javafx.fxml.FXML
    private TextField bookingIdTF;
    @javafx.fxml.FXML
    private TableColumn<BookingList,Integer> bookingIdCol;

    @javafx.fxml.FXML
    public void initialize() {
        bookingDateCol.setCellValueFactory(new PropertyValueFactory<>("bookingDate"));
        carModelCol.setCellValueFactory(new PropertyValueFactory<>("carModel"));
        bookingIdCol.setCellValueFactory(new PropertyValueFactory<>("bookingId"));
        modelYearCol.setCellValueFactory(new PropertyValueFactory<>("modelYear"));
        approvalStatusCol.setCellValueFactory(new PropertyValueFactory<>("approvalStatus"));


        carModelComboBox.getItems().addAll("Corolla","Prius","Camry","Hilux","Fortuner");
        carCategoryComboBox.getItems().addAll("SUV","Sedan","Pickup");
        modelYearComboBox.getItems().addAll(2023,2034,2025,2026);
        colorComboBox.getItems().addAll("Black","White","Silver");

        File f = new File("BookingListFile.bin");
        if (f.exists()){
            try {
                FileInputStream fis = new FileInputStream(f);
                ObjectInputStream ois = new ObjectInputStream(fis);
                while(true){
                    try{
                        BookingList aBooking = (BookingList) ois.readObject();
                        bookingListTableView.getItems().add(aBooking);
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
    public void bookNowOMC(Event event) {
        int bookingId = Integer.parseInt(bookingIdTF.getText());
        String carCategory = carCategoryComboBox.getValue();
        String carModel = carModelComboBox.getValue();
        int modelYear = modelYearComboBox.getValue();
        LocalDate bookingDate = bookingDatePicker.getValue();
        String color = colorComboBox.getValue();

        if (bookingDate == null) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Invalid Booking Date");
            alert.setHeaderText("No Date Selected");
            alert.setContentText("Please select a booking date.");
            alert.showAndWait();
            return;
        }

        if (bookingDate.isBefore(LocalDate.now())) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Invalid Booking Date");
            alert.setHeaderText("Past Date Selected");
            alert.setContentText("Please select today or a future date.");
            alert.showAndWait();
            return;
        }

        if (!checkCarInCatalog(carModel, carCategory, modelYear)) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Car Not Found");
            alert.setHeaderText("Invalid Car Configuration");
            alert.setContentText("The selected car configuration does not exist in our catalog.");
            alert.showAndWait();
            return;
        }

        //booking list checking functionality to be added

        BookingList aBooking = new BookingList(
                carCategoryComboBox.getValue(),
                carModelComboBox.getValue(),
                modelYearComboBox.getValue(),
                bookingDatePicker.getValue(),
                colorComboBox.getValue(),
                Integer.parseInt(bookingIdTF.getText())
        );

        File BookingListFile = new File("BookingListFile.bin");
        FileOutputStream fos;
        ObjectOutputStream oos;

        try {
            if (BookingListFile.exists()) {
                fos = new FileOutputStream(BookingListFile, true);
                oos = new AppendableObjectOutputStream(fos);
            } else {
                fos = new FileOutputStream(BookingListFile);
                oos = new ObjectOutputStream(fos);
            }

            oos.writeObject(aBooking);
            oos.close();
            bookingListTableView.getItems().add(aBooking);

            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Booking Successful");
            alert.setHeaderText("Your Booking Has Been Created");
            alert.setContentText("Your booking approval status is Pending.");
            alert.showAndWait();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}