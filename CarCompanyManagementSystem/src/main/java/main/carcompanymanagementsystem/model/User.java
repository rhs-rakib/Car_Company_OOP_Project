package main.carcompanymanagementsystem.model;

public abstract class User {
    protected int userId;
    protected String name;
    protected String password;
    protected String role;

    public User(int userId, String name, String password, String role) {
        this.userId = userId;
        this.name = name;
        this.password = password;
        this.role = role;
    }

    public int getUserId() {
        return userId;
    }

    public String getName() {
        return name;
    }

    public String getRole() {
        return role;
    }

    public boolean login(String enteredPassword) {
        return this.password.equals(enteredPassword);
    }

    public abstract void showDashboard();
}
