package main.carcompanymanagementsystem.rakib_2530696_javaFiles;

import java.io.Serializable;

public class InventoryCars implements Serializable {
    private final int carId;
    private final String carModel;
    private final String carCategory;
    private final int modelYear;
    private int carPrice;
    private String carAvailability;

    public InventoryCars(int carId, String carModel, String carCategory, int modelYear, int carPrice, String carAvailability) {
        this.carId = carId;
        this.carModel = carModel;
        this.carCategory = carCategory;
        this.modelYear = modelYear;
        this.carPrice = carPrice;
        this.carAvailability = carAvailability;
    }

    public int getCarId() {
        return carId;
    }

    public String getCarModel() {
        return carModel;
    }

    public String getCarCategory() {
        return carCategory;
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

    public String getCarAvailability() {
        return carAvailability;
    }

    public void setCarAvailability(String carAvailability) {
        this.carAvailability = carAvailability;
    }

    @Override
    public String toString() {
        return "InventoryCars{" +
                "carId=" + carId +
                ", carModel='" + carModel + '\'' +
                ", carCategory='" + carCategory + '\'' +
                ", modelYear=" + modelYear +
                ", carPrice=" + carPrice +
                ", carAvailability='" + carAvailability + '\'' +
                '}';
    }
}
