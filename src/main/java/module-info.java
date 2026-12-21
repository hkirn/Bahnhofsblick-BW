module io.github.hkirn.bahnhofsblick {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.web;
    requires java.net.http; // update check
    requires java.prefs;    // settings
    requires atlantafx.base;

    // start class (Main) and JavaFX application
    exports io.github.hkirn.bahnhofsblick;
    exports io.github.hkirn.bahnhofsblick.ui;
    opens io.github.hkirn.bahnhofsblick.ui to javafx.fxml;
    // table rows: PropertyValueFactory reads their getters
    exports io.github.hkirn.bahnhofsblick.model;
    // reading the NVBW datasets
    exports io.github.hkirn.bahnhofsblick.data;
}
