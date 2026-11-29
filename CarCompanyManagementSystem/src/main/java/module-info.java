module main.carcompanymanagementsystem {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;
    requires java.desktop;

    opens main.carcompanymanagementsystem to javafx.fxml;
    opens main.carcompanymanagementsystem.FairujMahmud_2431412.nonuser to javafx.base;

    exports main.carcompanymanagementsystem;

    opens main.carcompanymanagementsystem.rakib_2530696_javaFiles to javafx.fxml, javafx.base;
}