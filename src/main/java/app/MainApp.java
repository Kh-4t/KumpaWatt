package app;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.net.URL;

public class MainApp extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        URL fxml = getClass().getResource("/fxml/menu.fxml");
        if (fxml == null) {
            throw new IllegalStateException("menu.fxml introuvable dans /fxml/");
        }
        Parent root = FXMLLoader.load(fxml);
        Scene scene = new Scene(root, 1100, 700);

        URL css = getClass().getResource("/css/style.css");
        if (css == null) {
            css = getClass().getResource("/css/css/style.css");
        }
        if (css != null) {
            System.out.println("CSS trouve : " + css);
            scene.getStylesheets().add(css.toExternalForm());
        } else {
            System.out.println("ATTENTION : style.css introuvable.");
        }

        stage.setTitle("KumpaWatt - Gestion de la consommation électrique");
        stage.setMinWidth(950);
        stage.setMinHeight(600);
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}