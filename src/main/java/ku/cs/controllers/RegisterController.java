package ku.cs.controllers;

import javafx.fxml.FXML;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;

public class RegisterController {

    @FXML
    private Circle circle;

    @FXML
    public void initialize() {
        Image image = new Image(getClass().getResource("/images/user.png").toString());
        circle.setFill(new ImagePattern(image));
    }
}
