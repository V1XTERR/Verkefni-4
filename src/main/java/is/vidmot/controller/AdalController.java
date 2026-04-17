package is.vidmot.controller;

import is.vidmot.switcher.ViewSwitcher;
import is.vinnsla.Kvikmynd;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;

public class AdalController {

    @FXML private ListView<Kvikmynd> kvikmyndaListi;
    @FXML private Button skoðaTakki;
    @FXML private Button eydaTakki;

    public static ObservableList<Kvikmynd> kvikmyndir = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        if (kvikmyndir.isEmpty()) {
            kvikmyndir.addAll(
                new Kvikmynd("Inception", "Christopher Nolan", 148, 2010, 8.8),
                new Kvikmynd("The Godfather", "Francis Ford Coppola", 175, 1972, 9.2),
                new Kvikmynd("Interstellar", "Christopher Nolan", 169, 2014, 8.6),
                new Kvikmynd("Parasite", "Bong Joon-ho", 132, 2019, 8.5),
                new Kvikmynd("The Dark Knight", "Christopher Nolan", 152, 2008, 9.0)
            );
        }
        kvikmyndaListi.setItems(kvikmyndir);
        kvikmyndaListi.setCellFactory(lv -> new ListCell<>() {
            @Override
            protected void updateItem(Kvikmynd k, boolean empty) {
                super.updateItem(k, empty);
                setText(empty || k == null ? null : k.getTitill() + "  (" + k.getUtgafuar() + ")  * " + k.getEinkunn());
            }
        });

        skoðaTakki.setDisable(true);
        eydaTakki.setDisable(true);
        kvikmyndaListi.getSelectionModel().selectedItemProperty().addListener(
            (obs, gamalt, nytt) -> {
                boolean valid = nytt != null;
                skoðaTakki.setDisable(!valid);
                eydaTakki.setDisable(!valid);
            }
        );
    }

    @FXML
    private void onSkoða() {
        Kvikmynd valin = kvikmyndaListi.getSelectionModel().getSelectedItem();
        if (valin == null) return;
        FerdController.setKvikmynd(valin);
        ViewSwitcher.switchTo("/is/vidmot/ferd-view.fxml");
    }

    @FXML
    private void onEyda() {
        Kvikmynd valin = kvikmyndaListi.getSelectionModel().getSelectedItem();
        if (valin == null) return;
        EydaDialogController dialog = new EydaDialogController(valin.getTitill());
        if (dialog.synaDialog()) {
            kvikmyndir.remove(valin);
        }
    }

    @FXML
    private void onBaetaVid() {
        NyKvikmyndDialogController dialog = new NyKvikmyndDialogController();
        Kvikmynd ny = dialog.synaDialog();
        if (ny != null) {
            kvikmyndir.add(ny);
        }
    }
}
