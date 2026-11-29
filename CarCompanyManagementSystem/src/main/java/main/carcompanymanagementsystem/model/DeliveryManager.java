package main.carcompanymanagementsystem.model;

public class DeliveryManager extends User {

    public DeliveryManager(int userId, String name, String password) {
        super(userId, name, password, "Delivery Manager");
    }

    @Override
    public void showDashboard() {
        System.out.println("Delivery Manager Dashboard - User: " + name);
    }
}
