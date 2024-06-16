module gui_module {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.logging;
    requires java.base;
    requires org.controlsfx.controls;

    requires businesslogic_module;
    requires datarecords_module;
    requires persistence_module;

    opens gui to javafx.fxml;

    exports gui;
}
