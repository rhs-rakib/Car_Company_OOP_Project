package main.carcompanymanagementsystem.rakib_2530696_javaFiles;
import javafx.event.Event;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class cancelCarBookingController
{
    @javafx.fxml.FXML
    private TableColumn<BookingList,Integer> modelYearCol;
    @javafx.fxml.FXML
    private TableView<BookingList> bookingListTableView;
    @javafx.fxml.FXML
    private TableColumn<BookingList,String>carModelCol;
    @javafx.fxml.FXML
    private TableColumn<BookingList, String> approvalStatusCol;
    @javafx.fxml.FXML
    private TableColumn<BookingList, LocalDate> bookingDateCol;
    @javafx.fxml.FXML
    private TableColumn<BookingList, Integer> bookingIdCol;

    @javafx.fxml.FXML
    public void initialize() {
        bookingDateCol.setCellValueFactory(new PropertyValueFactory<>("bookingDate"));
        carModelCol.setCellValueFactory(new PropertyValueFactory<>("carModel"));
        bookingIdCol.setCellValueFactory(new PropertyValueFactory<>("bookingId"));
        modelYearCol.setCellValueFactory(new PropertyValueFactory<>("modelYear"));
        approvalStatusCol.setCellValueFactory(new PropertyValueFactory<>("approvalStatus"));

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

    public void updateBookingFile(BookingList selectedBooking) {

        File f = new File("BookingListFile.bin");
        ArrayList<BookingList> bookings = new ArrayList<>();

        try {
            FileInputStream fis = new FileInputStream(f);
            ObjectInputStream ois = new ObjectInputStream(fis);

            while (true) {
                try {
                    BookingList booking = (BookingList) ois.readObject();
                    bookings.add(booking);

                } catch (EOFException e) {
                    break;
                }
            }

            ois.close();
            fis.close();

        } catch (Exception e) {
            e.printStackTrace();
            return;
        }

        for (BookingList booking : bookings) {

            if (booking.getBookingId()==(selectedBooking.getBookingId())) {
                booking.setApprovalStatus(selectedBooking.getApprovalStatus());
                break;
            }
        }

        try {
            FileOutputStream fos = new FileOutputStream(f);
            ObjectOutputStream oos = new ObjectOutputStream(fos);

            for (BookingList booking : bookings) {
                oos.writeObject(booking);
            }

            oos.close();
            fos.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @javafx.fxml.FXML
    public void cancelBookingButtonOMC(Event event) {
        BookingList selectedBooking =
                bookingListTableView.getSelectionModel().getSelectedItem();

        if (selectedBooking == null) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("No Booking Selected");
            alert.setHeaderText("Please Select a Booking");
            alert.setContentText("Select a booking from the table first.");
            alert.showAndWait();
            return;
        }


        if (selectedBooking.getApprovalStatus().equals("Approved")) {

            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Cancellation Not Allowed");
            alert.setHeaderText("Cannot Request Cancellation");
            alert.setContentText(
                    "You cannot request cancellation for an Approved booking."
            );
            alert.showAndWait();

            return;
        }

        selectedBooking.setApprovalStatus("Requested for Cancellation");

        updateBookingFile(selectedBooking);

        bookingListTableView.refresh();

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Cancellation Request Submitted");
        alert.setHeaderText("Request Submitted Successfully");
        alert.setContentText("Your cancellation request has been sent to the Sales Executive for approval.");
        alert.showAndWait();
    }
}