module com.amilcarsystems.colortree {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.amilcarsystems.colortree to javafx.fxml;
    exports com.amilcarsystems.colortree;
    exports com.amilcarsystems.colortree.controller;
    opens com.amilcarsystems.colortree.controller to javafx.fxml;
}