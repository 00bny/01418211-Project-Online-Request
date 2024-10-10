package ku.cs.services;

import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.ButtonType;

import java.util.Optional;

public class CustomAlert {
    private javafx.scene.control.Alert alert;

    public CustomAlert(AlertType alertType) {
        this.alert = new javafx.scene.control.Alert(alertType);
        this.alert.setTitle("Notification");
        this.alert.setHeaderText(null);
        this.alert.getDialogPane().setStyle(
                "-fx-font-family: 'Sarabun';"
        );
    }

    public void showAlert(String title, String message) {
        alert.setTitle(title);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public Optional<ButtonType> confirmAlert(String title, String message) {
        alert.setTitle(title);
        alert.setContentText(message);
        return alert.showAndWait();
    }

    public Alert getAlert() {
        return alert;
    }
}
