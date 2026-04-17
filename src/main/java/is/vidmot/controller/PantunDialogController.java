package is.vidmot.controller;

import is.vinnsla.Kvikmynd;
import is.vinnsla.Pantun;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;

import java.util.Optional;

public class PantunDialogController {

    private final Kvikmynd kvikmynd;

    public PantunDialogController(Kvikmynd kvikmynd) {
        this.kvikmynd = kvikmynd;
    }

    public Pantun synaDialog() {
        Dialog<Pantun> dialog = new Dialog<>();
        dialog.setTitle("Panta mida");
        dialog.setHeaderText("Panta mida a: " + kvikmynd.getTitill());

        ButtonType pantaButtonType = new ButtonType("Panta", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(pantaButtonType, ButtonType.CANCEL);

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new javafx.geometry.Insets(20, 150, 10, 10));

        TextField dagsetningField = new TextField();
        dagsetningField.setPromptText("dd.mm.yyyy");
        Spinner<Integer> fjoldiSpinner = new Spinner<>(1, 10, 1);

        grid.add(new Label("Dagsetning syningar:"), 0, 0);
        grid.add(dagsetningField, 1, 0);
        grid.add(new Label("Fjoldi mida:"), 0, 1);
        grid.add(fjoldiSpinner, 1, 1);

        Node pantaButton = dialog.getDialogPane().lookupButton(pantaButtonType);
        pantaButton.setDisable(true);
        dagsetningField.textProperty().addListener((obs, old, nytt) ->
            pantaButton.setDisable(nytt.trim().isEmpty())
        );

        dialog.getDialogPane().setContent(grid);
        dialog.setResultConverter(b -> {
            if (b == pantaButtonType && !dagsetningField.getText().trim().isEmpty()) {
                return new Pantun(kvikmynd, dagsetningField.getText().trim(), fjoldiSpinner.getValue());
            }
            return null;
        });

        return dialog.showAndWait().orElse(null);
    }
}
