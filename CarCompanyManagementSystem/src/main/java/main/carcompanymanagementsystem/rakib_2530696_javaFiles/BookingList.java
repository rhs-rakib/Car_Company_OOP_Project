package main.carcompanymanagementsystem.rakib_2530696_javaFiles;

import java.io.Serializable;
import java.time.LocalDate;

public class BookingList implements Serializable {
    private final String carCategory;
    private final String carModel;
    private final int modelYear;
    private final LocalDate bookingDate;
    private String approvalStatus;
    private String carColor;
    private final int bookingId;

    public BookingList(String carCategory, String carModel, int modelYear, LocalDate bookingDate, String carColor, int bookingId) {
        this.carCategory = carCategory;
        this.carModel = carModel;
        this.modelYear = modelYear;
        this.bookingDate = bookingDate;
        this.approvalStatus = "Pending";
        this.carColor = carColor;
        this.bookingId = bookingId;
    }

    public String getCarCategory() {
        return carCategory;
    }

    public String getCarModel() {
        return carModel;
    }

    public int getModelYear() {
        return modelYear;
    }

    public LocalDate getBookingDate() {
        return bookingDate;
    }

    public String getApprovalStatus() {
        return approvalStatus;
    }

    public void setApprovalStatus(String approvalStatus) {
        this.approvalStatus = approvalStatus;
    }

    public String getCarColor() {
        return carColor;
    }

    public void setCarColor(String carColor) {
        this.carColor = carColor;
    }

    public int getBookingId() {
        return bookingId;
    }
}
