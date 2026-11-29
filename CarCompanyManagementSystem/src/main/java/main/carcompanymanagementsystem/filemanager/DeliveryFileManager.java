package main.carcompanymanagementsystem.filemanager;

import main.carcompanymanagementsystem.model.Delivery;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class DeliveryFileManager {
    private static final String FILE_PATH = "data/deliveries.txt";

    public ArrayList<Delivery> loadAll() {
        ArrayList<Delivery> deliveries = new ArrayList<>();
        File file = new File(FILE_PATH);
        if (!file.exists()) {
            return deliveries;
        }
        try {
            BufferedReader reader = new BufferedReader(new FileReader(file));
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    deliveries.add(Delivery.fromFileString(line));
                }
            }
            reader.close();
        } catch (IOException e) {
            System.out.println("Could not load deliveries: " + e.getMessage());
        }
        return deliveries;
    }

    public void saveAll(ArrayList<Delivery> deliveries) {
        File dir = new File("data");
        if (!dir.exists()) {
            dir.mkdir();
        }
        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH));
            for (Delivery d : deliveries) {
                writer.write(d.toFileString());
                writer.newLine();
            }
            writer.close();
        } catch (IOException e) {
            System.out.println("Could not save deliveries: " + e.getMessage());
        }
    }

    public int getNextId(ArrayList<Delivery> deliveries) {
        int max = 0;
        for (Delivery d : deliveries) {
            if (d.getDeliveryId() > max) {
                max = d.getDeliveryId();
            }
        }
        return max + 1;
    }
}
