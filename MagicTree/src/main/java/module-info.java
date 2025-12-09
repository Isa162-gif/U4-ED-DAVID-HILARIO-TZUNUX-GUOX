module com.amilcarsystems.magictree {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.amilcarsystems.magictree to javafx.fxml;
    exports com.amilcarsystems.magictree;
    exports com.amilcarsystems.magictree.controller;
    opens com.amilcarsystems.magictree.controller to javafx.fxml;
}