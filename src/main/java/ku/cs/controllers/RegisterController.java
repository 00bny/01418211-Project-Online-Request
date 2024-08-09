package ku.cs.controllers;

import javafx.fxml.FXML;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class RegisterController {
    @FXML
    private ImageView kuLogoView;

    @FXML
    public void initialize() {
        Image image = new Image(getClass().getResource("/images/ku-logo-full.png").toString());
        kuLogoView.setImage(image);
    }
}
