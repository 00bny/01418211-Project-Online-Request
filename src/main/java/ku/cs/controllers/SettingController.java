package ku.cs.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;
import ku.cs.services.FXRouter;

import java.io.IOException;
import java.util.Stack;


public class SettingController {
    @FXML
    private Circle circle;

    @FXML
    private ImageView KULogoView;

    @FXML
    public void initialize() {
        Image user = new Image(getClass().getResource("/images/user.png").toString());
        Image logo = new Image(getClass().getResource("/images/ku-white-logo.png").toString());
        circle.setFill(new ImagePattern(user));
        KULogoView.setImage(logo);
    }

    @FXML
    public void onAboutUsButtonClick() {
        try {
            FXRouter.goTo("aboutus");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void onBackButtonClick() {
        try {
            FXRouter.back();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

}


