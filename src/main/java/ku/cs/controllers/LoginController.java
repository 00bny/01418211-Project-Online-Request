package ku.cs.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import ku.cs.services.FXRouter;

import java.io.IOException;

public class LoginController {
    @FXML
    private ImageView kuLogoView;

    @FXML
    public void initialize() {
        Image image = new Image(getClass().getResource("/images/ku-logo-full.png").toString());
        kuLogoView.setImage(image);

    }

    @FXML
    public void onRegisterButtonClick() {
        try {
            FXRouter.goTo("register");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }


}
