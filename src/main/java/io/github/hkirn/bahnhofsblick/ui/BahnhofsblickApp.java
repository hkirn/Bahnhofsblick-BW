package io.github.hkirn.bahnhofsblick.ui;

import atlantafx.base.theme.PrimerLight;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;

import java.io.IOException;

public class BahnhofsblickApp extends Application {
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
        // Flat, modern look for all controls (AtlantaFX theme instead of JavaFX's Modena)
        Application.setUserAgentStylesheet(new PrimerLight().getUserAgentStylesheet());
        FXMLLoader fxmlLoader = new FXMLLoader(BahnhofsblickApp.class.getResource("main-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 1500, 900);
        MainController controller = fxmlLoader.getController();
        controller.setHostServices(getHostServices());
        controller.installShortcuts(scene);
        scene.getStylesheets().add(
                BahnhofsblickApp.class.getResource("app.css").toExternalForm());
        stage.setTitle("Bahnhofsblick BW – Barrierefreiheit an BW-Bahnhöfen");
        for (String icon : new String[] {"icon-64.png", "icon-256.png"}) {
            stage.getIcons().add(new Image(
                    BahnhofsblickApp.class.getResource(icon).toExternalForm()));
        }
        stage.setMinWidth(1200);
        stage.setMinHeight(700);
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}