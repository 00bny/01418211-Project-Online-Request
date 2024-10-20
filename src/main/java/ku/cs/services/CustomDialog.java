package ku.cs.services;

import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.util.Pair;
import ku.cs.models.DialogResult;

import java.util.Optional;

public class CustomDialog {
    private String title;
    private String firstText;
    private String secondText;
    private String dropDownText;
    private String dropDownPromptText;

    public CustomDialog(String title, String firstText, String secondText, String dropDownText, String dropDownPromptText) {
        this.title = title;
        this.firstText = firstText;
        this.secondText = secondText;
        this.dropDownText = dropDownText;
        this.dropDownPromptText = dropDownPromptText;
    }

    public Optional<DialogResult> showDialog(boolean showDeleteButton, boolean showDropdown, String[] dropdownOptions) {
        Dialog<DialogResult> dialog = new Dialog<>();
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
        Label secondLabel = new Label(secondText);

        grid.add(firstLabel, 0, 0);
        grid.add(firstTextField, 1, 0);
        grid.add(secondLabel, 0, 1);
        grid.add(secondTextField, 1, 1);

        // Declare the dropdown as final
        final ComboBox<String>[] dropdown = new ComboBox[1];

        if (showDropdown && dropdownOptions != null) {
            dropdown[0] = new ComboBox<>();
            dropdown[0].getItems().addAll(dropdownOptions);
            dropdown[0].setPromptText(dropDownPromptText);
            grid.add(new Label(dropDownText), 0, 2);
            grid.add(dropdown[0], 1, 2);
        }

        Node submitButton = dialog.getDialogPane().lookupButton(submitButtonType);
        submitButton.setDisable(true);

        firstTextField.textProperty().addListener((observable, oldValue, newValue) -> {
            validateInput(submitButton, firstTextField, secondTextField, dropdown[0]);
        });

        secondTextField.textProperty().addListener((observable, oldValue, newValue) -> {
            validateInput(submitButton, firstTextField, secondTextField, dropdown[0]);
        });

        if (showDropdown && dropdownOptions != null) {
            dropdown[0].valueProperty().addListener((observable, oldValue, newValue) -> {
                validateInput(submitButton, firstTextField, secondTextField, dropdown[0]);
            });
        }

        dialog.getDialogPane().setContent(grid);

        Platform.runLater(() -> firstTextField.requestFocus());

        dialog.setResultConverter(dialogButton -> {
            if (dialogButton == submitButtonType) {
                String dropdownValue = (dropdown[0] != null) ? dropdown[0].getValue() : null;
                return new DialogResult(firstTextField.getText(), secondTextField.getText(), dropdownValue);
            } else if (dialogButton.getButtonData() == ButtonBar.ButtonData.LEFT) {
                return new DialogResult("DELETE", "DELETE", "DELETE");
            }
            return null;
        });

        return dialog.showAndWait();
    }


    private void validateInput(Node submitButton, TextField firstTextField, TextField secondTextField, ComboBox<String> dropdown) {
        boolean validInput = !firstTextField.getText().trim().isEmpty() && !secondTextField.getText().trim().isEmpty();
        if (dropdown != null) {
            validInput = validInput && dropdown.getValue() != null;
        }
        submitButton.setDisable(!validInput);
    }
}
