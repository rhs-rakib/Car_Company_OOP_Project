package main.carcompanymanagementsystem;

import main.carcompanymanagementsystem.FairujMahmud_2431412.nonuser.ConveyorMotor;
import main.carcompanymanagementsystem.FairujMahmud_2431412.nonuser.PaintSprayer;
import main.carcompanymanagementsystem.FairujMahmud_2431412.nonuser.WeldingRobot;
import main.carcompanymanagementsystem.FairujMahmud_2431412.MaintenanceTechnician.MaintenanceTechnician;
import main.carcompanymanagementsystem.FairujMahmud_2431412.ProductionLineSupervisor.ProductionLineSupervisor;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.time.LocalDate;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        createSampleUsers();
        createSampleMachines();

        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("LoginView.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("Car Company Management System - Login");
        stage.setScene(scene);
        stage.show();
    }

    private void createSampleUsers() {
        try {
            File f1 = new File("MaintenanceTechnician.bin");
            if (!f1.exists()) {
                MaintenanceTechnician mt = new MaintenanceTechnician(
                        1001, 1234567, "Rafi Ahmed", "Dhaka", "Male",
                        "O+", "tech123", "BD",
                        LocalDate.of(1995, 5, 10), LocalDate.of(2022, 1, 15)
                );
                ObjectOutputStream oos1 = new ObjectOutputStream(new FileOutputStream(f1));
                oos1.writeObject(mt);
                oos1.close();
            }

            File f2 = new File("ProductionLineSupervisor.bin");
            if (!f2.exists()) {
                ProductionLineSupervisor pls = new ProductionLineSupervisor(
                        2001, 7654321, "Nadia Karim", "Chattogram", "Female",
                        "A+", "super123", "BD",
                        LocalDate.of(1992, 8, 20), LocalDate.of(2021, 3, 1)
                );
                ObjectOutputStream oos2 = new ObjectOutputStream(new FileOutputStream(f2));
                oos2.writeObject(pls);
                oos2.close();
            }
        }
        catch (Exception e) {
        }
    }

    public static void main(String[] args) {
        launch();
    }
    private void createSampleMachines() {
        try {
            File f = new File("Machine.bin");
            if (!f.exists()) {
                ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(f));
                oos.writeObject(new WeldingRobot("WR-01", LocalDate.now().minusDays(35)));
                oos.writeObject(new PaintSprayer("PS-01", LocalDate.now().minusDays(5)));
                oos.writeObject(new ConveyorMotor("CM-01", LocalDate.now().minusDays(58)));
                oos.close();
            }
        }
        catch (Exception e) {
        }
    }
}
