package main.carcompanymanagementsystem.model;

public class Delivery {
    private int deliveryId;
    private String vehicleId;
    private String customerName;
    private String deliveryPerson;
    private String deliveryDate;
    private String status;

    public Delivery(int deliveryId, String vehicleId, String customerName,
                    String deliveryPerson, String deliveryDate, String status) {
        this.deliveryId = deliveryId;
        this.vehicleId = vehicleId;
        this.customerName = customerName;
        this.deliveryPerson = deliveryPerson;
        this.deliveryDate = deliveryDate;
        this.status = status;
    }

    public int getDeliveryId() {
        return deliveryId;
    }

    public String getVehicleId() {
        return vehicleId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getDeliveryPerson() {
        return deliveryPerson;
    }

    public String getDeliveryDate() {
        return deliveryDate;
    }

    public String getStatus() {
        return status;
    }

    public void setDeliveryPerson(String deliveryPerson) {
        this.deliveryPerson = deliveryPerson;
    }

    public void setDeliveryDate(String deliveryDate) {
        this.deliveryDate = deliveryDate;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String toFileString() {
        return deliveryId + "," + vehicleId + "," + customerName + ","
                + deliveryPerson + "," + deliveryDate + "," + status;
    }

    public static Delivery fromFileString(String line) {
        String[] parts = line.split(",");
        return new Delivery(Integer.parseInt(parts[0]), parts[1], parts[2],
                parts[3], parts[4], parts[5]);
    }
}
