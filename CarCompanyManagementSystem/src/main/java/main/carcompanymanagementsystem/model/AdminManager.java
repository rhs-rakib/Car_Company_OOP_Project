package main.carcompanymanagementsystem.model;

public class AdminManager extends User {

    public AdminManager(int userId, String name, String password) {
        super(userId, name, password, "Admin Manager");
    }

    @Override
    public void showDashboard() {
        System.out.println("Admin Manager Dashboard - User: " + name);
    }
}
