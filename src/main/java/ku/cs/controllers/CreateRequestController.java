package ku.cs.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.TableView;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;
import ku.cs.services.FXRouter;

import java.io.IOException;

public class CreateRequestController {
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
    public void onSettingButtonClick() {
        try {
            FXRouter.goTo("setting");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void onTrackRequestButtonClick() {
        try {
            FXRouter.goTo("track-request");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void onAddReplaceCertificateRequestButtonClick() {
        try {
            FXRouter.goTo("replace-certificate-request");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void onAddChangeNameRequestButtonClick() {
        try {
            FXRouter.goTo("change-name-request");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void onAddChangeSurnameRequestButtonClick() {
        try {
            FXRouter.goTo("change-surname-request");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void onAddOtherRequestButtonClick() {
        try {
            FXRouter.goTo("other-request");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void onAddLeaveOfAbsenceButtonClick() {
        try {
            FXRouter.goTo("leave-of-absence-request");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void onAddResignButtonClick() {
        try {
            FXRouter.goTo("resign-request");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }


}
