package ku.cs.services;

import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.util.Pair;

import java.util.Optional;

public class CustomDialog {

    private String title;
    private String firstText;
    private String secondText;

    public CustomDialog(String title, String firstText, String secondText) {
        this.title = title;
        this.firstText = firstText;
        this.secondText = secondText;
    }

    public Optional<Pair<String, String>> showDialog(boolean showDeleteButton) {
        Dialog<Pair<String, String>> dialog = new Dialog<>();
        dialog.setTitle(title);
        dialog.setHeaderText(null);

        ButtonType submitButtonType = new ButtonType("OK", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(submitButtonType, ButtonType.CANCEL);

        if (showDeleteButton) {
            ButtonType deleteButtonType = new ButtonType("Delete", ButtonBar.ButtonData.LEFT);
            dialog.getDialogPane().getButtonTypes().add(deleteButtonType);
        }

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20, 150, 10, 10));

        TextField firstTextField = new TextField();
        TextField secondTextField = new TextField();

        Label firstLabel = new Label(firstText);
        firstLabel.setStyle("-fx-font-family: Sarabun;");
        Label secondLabel = new Label(secondText);
        secondLabel.setStyle("-fx-font-family: Sarabun;");

        grid.add(firstLabel, 0, 0);
        grid.add(firstTextField, 1, 0);
        grid.add(secondLabel, 0, 1);
        grid.add(secondTextField, 1, 1);

        Node submitButton = dialog.getDialogPane().lookupButton(submitButtonType);
        submitButton.setDisable(true);

        firstTextField.textProperty().addListener((observable, oldValue, newValue) -> {
            submitButton.setDisable(firstTextField.getText().trim().isEmpty() || secondTextField.getText().trim().isEmpty());
        });

        secondTextField.textProperty().addListener((observable, oldValue, newValue) -> {
            submitButton.setDisable(firstTextField.getText().trim().isEmpty() || secondTextField.getText().trim().isEmpty());
        });

        dialog.getDialogPane().setContent(grid);

        Platform.runLater(() -> firstTextField.requestFocus());

        dialog.setResultConverter(dialogButton -> {
            if (dialogButton == submitButtonType) {
                return new Pair<>(firstTextField.getText(), secondTextField.getText());
            } else if (dialogButton.getButtonData() == ButtonBar.ButtonData.LEFT) {
                return new Pair<>("DELETE", "DELETE");
            }
            return null;
        });

        Optional<Pair<String, String>> result = dialog.showAndWait();
        return result;
    }
}
