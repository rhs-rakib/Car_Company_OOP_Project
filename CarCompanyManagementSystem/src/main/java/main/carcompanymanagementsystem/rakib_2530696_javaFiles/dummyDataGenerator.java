package main.carcompanymanagementsystem.rakib_2530696_javaFiles;

import java.io.File;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;

public class dummyDataGenerator {

    public static void createCustomer(){
        Customer c1 = new Customer("Rakib", 2530696, "1234");
        Customer c2 = new Customer("Jihad", 2530786, "1234abc");
        File customerFile = new File("customerFile.bin");
        try{
           if (customerFile.exists()){
               return;
            }
           else{
               FileOutputStream fos = new FileOutputStream(customerFile);
               ObjectOutputStream oos = new ObjectOutputStream(fos);
               oos.writeObject(c1);
               oos.writeObject(c2);
               oos.close();
           }
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }

    public static void createSatesExecutive(){
        salesExecutive e1 = new salesExecutive("Mainul", 2530, "1234");
        salesExecutive e2 = new salesExecutive("Sabbir", 2540, "1234abc");

        File executiveFile = new File("executiveFile.bin");
        try{
            if (executiveFile.exists()){
                return;
            }
            else{
                FileOutputStream fos = new FileOutputStream(executiveFile);
                ObjectOutputStream oos = new ObjectOutputStream(fos);
                oos.writeObject(e1);
                oos.writeObject(e2);
                oos.close();
            }
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }

    public static void createInventoryRecords(){
        InventoryCars car1 = new InventoryCars(1001, "Corolla", "Sedan", 2025, 3500000, "Available");
        InventoryCars car2 = new InventoryCars(1002, "Camry", "Sedan", 2026, 6500000, "Available");
        InventoryCars car3 = new InventoryCars(1003, "Fortuner", "SUV", 2025, 8500000, "Available");
        InventoryCars car4 = new InventoryCars(1004, "Hilux", "Pickup", 2023, 7500000, "Available");
        InventoryCars car5 = new InventoryCars(1005, "Prius", "Sedan", 2026, 4500000, "Available");
        InventoryCars car6 = new InventoryCars(1006, "Yaris", "SUV", 2024, 2800000, "Available");

        File inventoryCarsFile = new File("inventoryCarsFile.bin");
        try{
            if (inventoryCarsFile.exists()){
                return;
            }
            else{
                FileOutputStream fos = new FileOutputStream(inventoryCarsFile);
                ObjectOutputStream oos = new ObjectOutputStream(fos);
                oos.writeObject(car1);
                oos.writeObject(car2);
                oos.writeObject(car3);
                oos.writeObject(car4);
                oos.writeObject(car5);
                oos.writeObject(car6);
                oos.close();
            }
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }

}
