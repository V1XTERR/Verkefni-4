package is.vidmot.controller;

import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;

import java.util.Optional;

public class EydaDialogController {

    private final String titill;

    public EydaDialogController(String titill) {
        this.titill = titill;
    }

    public boolean synaDialog() {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Stadfesta eydingu");
        alert.setHeaderText("Ertu viss um ad þu viljir eyda þessari kvikmynd?");
        alert.setContentText("Kvikmynd: " + titill);
        Optional<ButtonType> result = alert.showAndWait();
        return result.isPresent() && result.get() == ButtonType.OK;
    }
}
