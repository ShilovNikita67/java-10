
package figures;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class FiguresMain extends Application {

    @Override
    public void start(Stage stage) throws Exception {

        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/figures.fxml")
        );

        Scene scene = new Scene(loader.load(), 800, 600);

        stage.setTitle("Геометрические фигуры");
        stage.setScene(scene);

        stage.setMinWidth(500);
        stage.setMinHeight(400);

        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
