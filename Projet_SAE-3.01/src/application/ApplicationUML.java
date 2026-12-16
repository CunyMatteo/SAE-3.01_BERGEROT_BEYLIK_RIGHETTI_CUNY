package application;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import vue.FenetrePrincipale;

public class ApplicationUML extends Application {

    @Override
    public void start(Stage stage) {
        FenetrePrincipale fenetre = new FenetrePrincipale();
        Scene scene = new Scene(fenetre.getRoot(), 1100, 680);

        stage.setTitle("Analyseur UML");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}

