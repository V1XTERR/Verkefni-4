package is.vidmot;

import is.vidmot.switcher.ViewSwitcher;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

import java.io.IOException;

public class KvikmyndahusApp extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        StackPane wrapper = new StackPane();
        ViewSwitcher.setRoot(wrapper);
        ViewSwitcher.switchTo("/is/vidmot/adal-view.fxml");

        Scene scene = new Scene(wrapper, 750, 550);
        scene.getStylesheets().add(getClass().getResource("/is/vidmot/styles.css").toExternalForm());
        stage.setTitle("Kvikmyndahús");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
