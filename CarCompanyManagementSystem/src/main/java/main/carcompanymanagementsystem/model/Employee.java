package main.carcompanymanagementsystem.model;

public class Employee {
    private int employeeId;
    private String name;
    private String role;
    private String department;

    public Employee(int employeeId, String name, String role, String department) {
        this.employeeId = employeeId;
        this.name = name;
        this.role = role;
        this.department = department;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public String getName() {
        return name;
    }

    public String getRole() {
        return role;
    }

    public String getDepartment() {
        return department;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String toFileString() {
        return employeeId + "," + name + "," + role + "," + department;
    }

    public static Employee fromFileString(String line) {
        String[] parts = line.split(",");
        return new Employee(Integer.parseInt(parts[0]), parts[1], parts[2], parts[3]);
    }
}
