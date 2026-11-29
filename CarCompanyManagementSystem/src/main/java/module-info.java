module main.carcompanymanagementsystem {
    requires javafx.controls;
    requires javafx.fxml;

    opens main.carcompanymanagementsystem to javafx.fxml;
    opens main.carcompanymanagementsystem.controller to javafx.fxml;
    opens main.carcompanymanagementsystem.model to javafx.base;

    exports main.carcompanymanagementsystem;
    exports main.carcompanymanagementsystem.model;
}
