package main.carcompanymanagementsystem.controller;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import main.carcompanymanagementsystem.filemanager.EmployeeFileManager;
import main.carcompanymanagementsystem.model.Employee;
import main.carcompanymanagementsystem.model.PasswordPolicy;
import main.carcompanymanagementsystem.model.PerformanceReport;
import main.carcompanymanagementsystem.model.Permission;
import main.carcompanymanagementsystem.model.SalesSummary;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class AdminDashboardController {

    @FXML
    private TableView<Employee> employeeTable;
    @FXML
    private TableColumn<Employee, Integer> idColumn;
    @FXML
    private TableColumn<Employee, String> nameColumn;
    @FXML
    private TableColumn<Employee, String> roleColumn;
    @FXML
    private TableColumn<Employee, String> departmentColumn;

    @FXML
    private TextField nameField;
    @FXML
    private TextField roleField;
    @FXML
    private TextField departmentField;
    @FXML
    private Label employeeStatusLabel;

    @FXML
    private TextField userRoleField;
    @FXML
    private ComboBox<String> permissionCombo;
    @FXML
    private Label permissionStatusLabel;

    @FXML
    private TextField minPasswordField;
    @FXML
    private Label passwordPolicyLabel;

    @FXML
    private TextArea reportArea;

    private EmployeeFileManager fileManager;
    private ArrayList<Employee> employees;

    @FXML
    public void initialize() {
        fileManager = new EmployeeFileManager();
        employees = fileManager.loadAll();

        idColumn.setCellValueFactory(new PropertyValueFactory<>("employeeId"));
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        roleColumn.setCellValueFactory(new PropertyValueFactory<>("role"));
        departmentColumn.setCellValueFactory(new PropertyValueFactory<>("department"));

        permissionCombo.setItems(FXCollections.observableArrayList("Read Only", "Read Write", "Full Access"));

        refreshTable();
    }

    private void refreshTable() {
        employeeTable.setItems(FXCollections.observableArrayList(employees));
    }

    @FXML
    private void addEmployee() {
        String name = nameField.getText().trim();
        String role = roleField.getText().trim();
        String dept = departmentField.getText().trim();

        if (name.isEmpty() || role.isEmpty() || dept.isEmpty()) {
            employeeStatusLabel.setText("All fields are required.");
            return;
        }

        int newId = fileManager.getNextId(employees);
        Employee emp = new Employee(newId, name, role, dept);
        employees.add(emp);
        fileManager.saveAll(employees);
        refreshTable();
        clearForm();
        employeeStatusLabel.setText("Employee added with ID: " + newId);
    }

    @FXML
    private void loadEmployeeToForm() {
        Employee selected = employeeTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            employeeStatusLabel.setText("Select an employee from the table first.");
            return;
        }
        nameField.setText(selected.getName());
        roleField.setText(selected.getRole());
        departmentField.setText(selected.getDepartment());
        employeeStatusLabel.setText("Employee loaded. Edit fields then click Update.");
    }

    @FXML
    private void updateEmployee() {
        Employee selected = employeeTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            employeeStatusLabel.setText("Select an employee and load them first.");
            return;
        }
        String name = nameField.getText().trim();
        String role = roleField.getText().trim();
        String dept = departmentField.getText().trim();

        if (!name.isEmpty()) {
            selected.setName(name);
        }
        if (!role.isEmpty()) {
            selected.setRole(role);
        }
        if (!dept.isEmpty()) {
            selected.setDepartment(dept);
        }

        fileManager.saveAll(employees);
        refreshTable();
        clearForm();
        employeeStatusLabel.setText("Employee updated successfully.");
    }

    @FXML
    private void removeEmployee() {
        Employee selected = employeeTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            employeeStatusLabel.setText("Select an employee to remove.");
            return;
        }
        employees.remove(selected);
        fileManager.saveAll(employees);
        refreshTable();
        employeeStatusLabel.setText("Employee removed.");
    }

    private void clearForm() {
        nameField.clear();
        roleField.clear();
        departmentField.clear();
    }

    @FXML
    private void updatePermissions() {
        String userRole = userRoleField.getText().trim();
        String permission = permissionCombo.getValue();

        if (userRole.isEmpty()) {
            permissionStatusLabel.setText("Enter a role name.");
            return;
        }
        if (permission == null) {
            permissionStatusLabel.setText("Select a permission level.");
            return;
        }

        Permission p = new Permission(userRole, permission);
        File dir = new File("data");
        if (!dir.exists()) {
            dir.mkdir();
        }
        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter("data/permissions.txt", true));
            writer.write(p.toFileString());
            writer.newLine();
            writer.close();
            permissionStatusLabel.setText("Permission updated: " + p.getRole() + " -> " + p.getPermissionLevel());
        } catch (IOException e) {
            permissionStatusLabel.setText("Error saving permission.");
        }
    }

    @FXML
    private void setPasswordPolicy() {
        String input = minPasswordField.getText().trim();
        if (input.isEmpty()) {
            passwordPolicyLabel.setText("Enter a minimum password length.");
            return;
        }
        try {
            int minLen = Integer.parseInt(input);
            if (minLen < 1) {
                passwordPolicyLabel.setText("Length must be at least 1.");
                return;
            }
            PasswordPolicy policy = new PasswordPolicy(minLen);
            File dir = new File("data");
            if (!dir.exists()) {
                dir.mkdir();
            }
            BufferedWriter writer = new BufferedWriter(new FileWriter("data/settings.txt"));
            writer.write(policy.toFileString());
            writer.newLine();
            writer.close();
            passwordPolicyLabel.setText("Policy saved: minimum " + policy.getMinLength() + " characters.");
        } catch (NumberFormatException e) {
            passwordPolicyLabel.setText("Enter a valid number.");
        } catch (IOException e) {
            passwordPolicyLabel.setText("Error saving policy.");
        }
    }

    @FXML
    private void showSalesSummary() {
        SalesSummary summary = new SalesSummary(1);
        String sales = "";
        File file = new File("data/sales.txt");
        if (file.exists()) {
            try {
                BufferedReader reader = new BufferedReader(new FileReader(file));
                String line;
                while ((line = reader.readLine()) != null) {
                    if (!line.trim().isEmpty()) {
                        String[] parts = line.split(",");
                        double amount = Double.parseDouble(parts[2]);
                        summary.addSale(amount);
                        sales = sales + "  Booking " + parts[0] + " - " + parts[1] + ": "
                                + String.format("%.2f", amount) + " BDT\n";
                    }
                }
                reader.close();
            } catch (IOException e) {
                reportArea.setText("Could not read sales data.");
                return;
            } catch (NumberFormatException e) {
                reportArea.setText("Sales data has an invalid amount.");
                return;
            }
        }

        String report = "===== SALES SUMMARY =====\n\n";
        report = report + "Total Bookings: " + summary.getTotalBookings() + "\n";
        report = report + "Total Revenue: " + String.format("%.2f", summary.calculateTotal()) + " BDT\n";
        report = report + "Average Sale: " + String.format("%.2f", summary.getAverageSale()) + " BDT\n\n";
        report = report + "Sales List:\n" + sales;
        reportArea.setText(report);
    }

    @FXML
    private void generatePerformanceReport() {
        PerformanceReport report = new PerformanceReport(1, employees);
        reportArea.setText(report.generate());
    }
}
