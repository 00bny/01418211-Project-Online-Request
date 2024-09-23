package ku.cs.controllers.advisor;

import javafx.fxml.FXML;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;
import ku.cs.services.FXRouter;

import java.io.IOException;

public class ProtestGeneralChangeSurnameController {
    @FXML
    private Circle circle;

    @FXML
    private ImageView KULogoView;

    @FXML
    private void initialize() {
        Image user = new Image(getClass().getResource("/images/user.png").toString());
        Image logo = new Image(getClass().getResource("/images/ku-white-logo.png").toString());
        circle.setFill(new ImagePattern(user));
        KULogoView.setImage(logo);
    }

    @FXML
    public void onApproveProtestButtonClick() {
        try {
            FXRouter.goTo("protest-approve-page");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void onRejectProtestButtonClick() {
        try {
            FXRouter.goTo("protest-reject-page");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
