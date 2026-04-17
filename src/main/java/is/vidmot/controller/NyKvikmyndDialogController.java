package is.vidmot.controller;

import is.vinnsla.Kvikmynd;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;

import java.util.Optional;

public class NyKvikmyndDialogController {

    public Kvikmynd synaDialog() {
        Dialog<Kvikmynd> dialog = new Dialog<>();
        dialog.setTitle("Baeta vid kvikmynd");
        dialog.setHeaderText("Slaðu inn upplysingar um nyja kvikmynd");

        ButtonType baetaButtonType = new ButtonType("Baeta vid", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(baetaButtonType, ButtonType.CANCEL);

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20, 150, 10, 10));

        TextField titillField = new TextField();
        titillField.setPromptText("Titill");
        TextField leikstjoriField = new TextField();
        leikstjoriField.setPromptText("Leikstjori");
        Spinner<Integer> lengdSpinner = new Spinner<>(1, 300, 90);
        Spinner<Integer> arSpinner = new Spinner<>(1900, 2026, 2020);
        Spinner<Double> einkunnSpinner = new Spinner<>(1.0, 10.0, 7.0, 0.1);

        grid.add(new Label("Titill:"), 0, 0);
        grid.add(titillField, 1, 0);
        grid.add(new Label("Leikstjori:"), 0, 1);
        grid.add(leikstjoriField, 1, 1);
        grid.add(new Label("Lengd (min):"), 0, 2);
        grid.add(lengdSpinner, 1, 2);
        grid.add(new Label("Utgafuar:"), 0, 3);
        grid.add(arSpinner, 1, 3);
        grid.add(new Label("Einkunn:"), 0, 4);
        grid.add(einkunnSpinner, 1, 4);

        Node baetaButton = dialog.getDialogPane().lookupButton(baetaButtonType);
        baetaButton.setDisable(true);
        Runnable athuga = () -> baetaButton.setDisable(
            titillField.getText().trim().isEmpty() || leikstjoriField.getText().trim().isEmpty()
        );
        titillField.textProperty().addListener((o, g, n) -> athuga.run());
        leikstjoriField.textProperty().addListener((o, g, n) -> athuga.run());

        dialog.getDialogPane().setContent(grid);
        dialog.setResultConverter(b -> b == baetaButtonType ? new Kvikmynd(
            titillField.getText().trim(),
            leikstjoriField.getText().trim(),
            lengdSpinner.getValue(),
            arSpinner.getValue(),
            einkunnSpinner.getValue()
        ) : null);

        return dialog.showAndWait().orElse(null);
    }
}
