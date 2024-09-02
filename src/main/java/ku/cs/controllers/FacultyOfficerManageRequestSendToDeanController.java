package ku.cs.controllers;

import javafx.fxml.FXML;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;
import ku.cs.services.FXRouter;

import java.io.IOException;

public class FacultyOfficerManageRequestSendToDeanController {
    @FXML
    private ImageView KULogoView;
    @FXML
    private Circle circle;

    @FXML
    public void initialize() {
        Image image = new Image(getClass().getResource("/images/ku-white-logo.png").toString());
        KULogoView.setImage(image);

        Image profile = new Image(getClass().getResource("/images/profile.png").toString());
        circle.setFill(new ImagePattern(profile));
    }

    @FXML
    public void onBackButtonClick() {
        try {
            FXRouter.goTo("faculty-officer-manage-request-page");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void onRequestListMenuButtonClick() {
        try {
            FXRouter.goTo("faculty-officer-request-list-page");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void onApproverMenuButtonClick() {
        try {
            FXRouter.goTo("faculty-officer-manage-approver-page");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
