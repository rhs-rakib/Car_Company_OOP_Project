module main.carcompanymanagementsystem {
    requires javafx.controls;
    requires javafx.fxml;

    opens main.carcompanymanagementsystem to javafx.fxml;
    opens main.carcompanymanagementsystem.FairujMahmud_2431412 to javafx.base;

    exports main.carcompanymanagementsystem;
}