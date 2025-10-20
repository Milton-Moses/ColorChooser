module farmingdale.colorchooser {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires org.kordamp.bootstrapfx.core;

    opens farmingdale.colorchooser to javafx.fxml;
    exports farmingdale.colorchooser;
}