package ku.cs.controllers;

import javafx.fxml.FXML;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import ku.cs.services.FXRouter;
import java.io.IOException;

public class AdvisorController {
    @FXML
    private ImageView kuImageView;

    @FXML
    private ImageView profileImageView;

    @FXML
    private ImageView settingImageView;

    @FXML
    public void initialize() {
        Image kuImage = new Image(getClass().getResource("/images/ku-symbol.png").toString());
        kuImageView.setImage(kuImage);

        Image profileImage = new Image(getClass().getResource("/images/user.png").toString());
        profileImageView.setImage(profileImage);

        Image settingImage = new Image(getClass().getResource("/images/settings.png").toString());
        settingImageView.setImage(settingImage);
    }

    @FXML
    private void studentpersonalprofileButton() throws IOException {
        FXRouter.goTo("student-personal");
    }
}