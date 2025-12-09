module com.amilcarsystems.tree {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;
    requires java.desktop;

    opens com.amilcarsystems.tree to javafx.fxml;
    exports com.amilcarsystems.tree;
    exports com.amilcarsystems.tree.controller;
    opens com.amilcarsystems.tree.controller to javafx.fxml;
}