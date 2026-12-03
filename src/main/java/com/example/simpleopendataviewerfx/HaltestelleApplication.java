package com.example.simpleopendataviewerfx;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HaltestelleApplication extends Application {
    static {
        // The HTTP/2 loader of the JavaFX WebView stalls after page loads were cancelled (e.g. the
        // user selects the next object while a map is still loading): the remaining map tiles never
        // arrive and the map stays partly grey. The HTTP/1.1 loader does not have this problem.
        // Must be set before the first WebView is created; an explicit -D option still wins.
        if (System.getProperty("com.sun.webkit.useHTTP2Loader") == null) {
            System.setProperty("com.sun.webkit.useHTTP2Loader", "false");
        }
    }

    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HaltestelleApplication.class.getResource("haltestelle-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 1320, 720);
        stage.setTitle("SimpleOpenDataViewer1");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}