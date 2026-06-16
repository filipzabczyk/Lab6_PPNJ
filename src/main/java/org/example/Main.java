package org.example;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) {

        ImageController controller = new ImageController(stage);

        Scene scene = new Scene(
                controller.createView(),
                1100,
                700
        );

        stage.setTitle("Edytor obrazów JPG");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}