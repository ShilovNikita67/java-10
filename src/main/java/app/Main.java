package app;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) throws Exception {

        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/calculator.fxml")
        );

        Scene scene = new Scene(loader.load(), 350, 480);

        stage.setTitle("Калькулятор");
        stage.setScene(scene);

        stage.setMinWidth(320);
        stage.setMinHeight(420);

        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}