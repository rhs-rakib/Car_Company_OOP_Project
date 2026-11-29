package main.carcompanymanagementsystem.rakib_2530696_javaFiles;

import java.io.Serializable;
import java.time.LocalDate;

public class CarOrder implements Serializable {
    private final String name;
    private final int orderId;
    private final LocalDate orderDate;
    private final String carCategory;
    private final String carModel;
    private final int modelYear;
    private int carPrice;
    private String approvalStatus;

    public CarOrder(String name, int orderId, LocalDate orderDate, String carCategory, String carModel, int modelYear, int carPrice) {
        this.name = name;
        this.orderId = orderId;
        this.orderDate = orderDate;
        this.carCategory = carCategory;
        this.carModel = carModel;
        this.modelYear = modelYear;
        this.carPrice = carPrice;
        this.approvalStatus = "Pending";
    }

    public String getName() {
        return name;
    }

    public int getOrderId() {
        return orderId;
    }

    public LocalDate getOrderDate() {
        return orderDate;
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

    public int getCarPrice() {
        return carPrice;
    }

    public void setCarPrice(int carPrice) {
        this.carPrice = carPrice;
    }

    public String getApprovalStatus() {
        return approvalStatus;
    }

    public void setApprovalStatus(String approvalStatus) {
        this.approvalStatus = approvalStatus;
    }
}
