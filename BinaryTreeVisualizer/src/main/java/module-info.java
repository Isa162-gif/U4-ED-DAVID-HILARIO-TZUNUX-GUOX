module com.amilcarsystems.binarytreevisualizer {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.amilcarsystems.binarytreevisualizer to javafx.fxml;
    exports com.amilcarsystems.binarytreevisualizer;
    exports com.amilcarsystems.binarytreevisualizer.controller;
    opens com.amilcarsystems.binarytreevisualizer.controller to javafx.fxml;
}