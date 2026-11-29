package main.carcompanymanagementsystem.rakib_2530696_javaFiles;

import java.io.*;

public class displayedCar implements Serializable {
    private final int carId;
    private final String carModel;
    private final String carCategory;
    private final int modelYear;
    private int carPrice;
    private String carAvailability;

    public displayedCar(int carId, String carModel, String carCategory, int modelYear, int carPrice, String carAvailability) {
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

    public static boolean checkCarInCatalog(String carModel, String carCategory, int modelYear) {

        File f = new File("carCatalogFile.bin");

        try {
            FileInputStream fis = new FileInputStream(f);
            ObjectInputStream ois = new ObjectInputStream(fis);

            while (true) {
                try {
                    displayedCar car = (displayedCar) ois.readObject();

                    if (car.getCarModel().equals(carModel)
                            && car.getCarCategory().equals(carCategory)
                            && car.getModelYear() == modelYear) {

                        ois.close();
                        fis.close();
                        return true;
                    }

                } catch (EOFException e) {
                    break;
                }
            }

            ois.close();
            fis.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
}
