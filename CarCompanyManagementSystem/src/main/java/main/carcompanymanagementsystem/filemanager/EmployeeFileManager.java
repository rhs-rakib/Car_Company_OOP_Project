package main.carcompanymanagementsystem.filemanager;

import main.carcompanymanagementsystem.model.Employee;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class EmployeeFileManager {
    private static final String FILE_PATH = "data/employees.txt";

    public ArrayList<Employee> loadAll() {
        ArrayList<Employee> employees = new ArrayList<>();
        File file = new File(FILE_PATH);
        if (!file.exists()) {
            return employees;
        }
        try {
            BufferedReader reader = new BufferedReader(new FileReader(file));
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    employees.add(Employee.fromFileString(line));
                }
            }
            reader.close();
        } catch (IOException e) {
            System.out.println("Could not load employees: " + e.getMessage());
        }
        return employees;
    }

    public void saveAll(ArrayList<Employee> employees) {
        File dir = new File("data");
        if (!dir.exists()) {
            dir.mkdir();
        }
        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH));
            for (Employee emp : employees) {
                writer.write(emp.toFileString());
                writer.newLine();
            }
            writer.close();
        } catch (IOException e) {
            System.out.println("Could not save employees: " + e.getMessage());
        }
    }

    public int getNextId(ArrayList<Employee> employees) {
        int max = 0;
        for (Employee emp : employees) {
            if (emp.getEmployeeId() > max) {
                max = emp.getEmployeeId();
            }
        }
        return max + 1;
    }
}
