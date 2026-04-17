package is.vidmot.controller;

import is.vidmot.switcher.ViewSwitcher;
import is.vinnsla.Kvikmynd;
import is.vinnsla.Pantun;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;

public class FerdController {

    @FXML private Label titillLabel;
    @FXML private Label leikstjoriLabel;
    @FXML private Label lengdLabel;
    @FXML private Label utgafuarLabel;
    @FXML private Label einkunnLabel;

    private static Kvikmynd kvikmynd;

    public static void setKvikmynd(Kvikmynd k) {
        kvikmynd = k;
    }

    @FXML
    public void initialize() {
        if (kvikmynd != null) {
            titillLabel.setText(kvikmynd.getTitill());
            leikstjoriLabel.setText(kvikmynd.getLeikstjori());
            lengdLabel.setText(kvikmynd.getLengd() + " minutur");
            utgafuarLabel.setText(String.valueOf(kvikmynd.getUtgafuar()));
            einkunnLabel.setText("* " + kvikmynd.getEinkunn() + " / 10");
        }
    }

    @FXML
    private void onTilbaka() {
        ViewSwitcher.switchTo("/is/vidmot/adal-view.fxml");
    }

    @FXML
    private void onPanta() {
        PantunDialogController dialog = new PantunDialogController(kvikmynd);
        Pantun p = dialog.synaDialog();
        if (p != null) {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Pontun stadfest");
            alert.setHeaderText("Takk fyrir pontunina!");
            alert.setContentText(p.toString());
            alert.showAndWait();
        }
    }
}
