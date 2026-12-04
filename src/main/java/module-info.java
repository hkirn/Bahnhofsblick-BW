module com.example.simpleopendataviewerfx {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.web;
    requires atlantafx.base;

    opens com.example.simpleopendataviewerfx to javafx.fxml;
    exports com.example.simpleopendataviewerfx;
    exports com.prog.station;
    opens com.prog.station to javafx.fxml;
    exports com.prog.station.nvbwobjectcreator;
    opens com.prog.station.nvbwobjectcreator to javafx.fxml;
    exports com;
    opens com to javafx.fxml;
}