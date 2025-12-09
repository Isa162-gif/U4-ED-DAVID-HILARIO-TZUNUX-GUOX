module com.amilcarsystems.binarytreeapp {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.isaiassytems.binarytreeapp to javafx.fxml;
    exports com.isaiassytems.binarytreeapp;
    exports com.isaiassytems.binarytreeapp.controller;
    opens com.isaiassytems.binarytreeapp.controller to javafx.fxml;
}