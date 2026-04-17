package is.vidmot.switcher;

import javafx.fxml.FXMLLoader;
import javafx.scene.layout.Pane;

import java.io.IOException;

public class ViewSwitcher {

    private static Pane root;

    public static void setRoot(Pane p) {
        root = p;
    }

    public static void switchTo(String fxml) {
        try {
            FXMLLoader loader = new FXMLLoader(ViewSwitcher.class.getResource(fxml));
            Pane p = loader.load();
            root.getChildren().setAll(p);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
