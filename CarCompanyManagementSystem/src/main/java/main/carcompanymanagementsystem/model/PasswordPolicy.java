package main.carcompanymanagementsystem.model;

public class PasswordPolicy {
    private int minLength;

    public PasswordPolicy(int minLength) {
        this.minLength = minLength;
    }

    public int getMinLength() {
        return minLength;
    }

    public void setMinLength(int minLength) {
        this.minLength = minLength;
    }

    public boolean isValid(String password) {
        if (password == null) {
            return false;
        }
        return password.length() >= minLength;
    }

    public String toFileString() {
        return "min_password_length=" + minLength;
    }
}
