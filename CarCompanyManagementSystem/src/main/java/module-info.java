module main.carcompanymanagementsystem {
    requires javafx.controls;
    requires javafx.fxml;


    opens main.carcompanymanagementsystem to javafx.fxml;
    exports main.carcompanymanagementsystem;
}