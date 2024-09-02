package ku.cs.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ChoiceBox;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;
import ku.cs.services.FXRouter;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class FacultyOfficerManageRequestController implements Initializable {
    @FXML
    private ImageView KULogoView;
    @FXML
    private Circle circle;

//    @FXML
//    public void initialize() {
//        Image image = new Image(getClass().getResource("/images/ku-white-logo.png").toString());
//        KULogoView.setImage(image);
//
//        Image profile = new Image(getClass().getResource("/images/profile.png").toString());
//        circle.setFill(new ImagePattern(profile));
//    }

    @FXML
    private ChoiceBox<String> operationChoiceBox;

    private String[] operation = {"อนุมัติโดยคณบดี", "คำร้องถูกปฏิเสธ"};

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        operationChoiceBox.getItems().addAll(operation);
        operationChoiceBox.setOnAction(this::onOperationChoice);

        Image image = new Image(getClass().getResource("/images/ku-white-logo.png").toString());
        KULogoView.setImage(image);

        Image profile = new Image(getClass().getResource("/images/profile.png").toString());
        circle.setFill(new ImagePattern(profile));
    }

    public void onOperationChoice(ActionEvent actionEvent) {
        String operation = operationChoiceBox.getValue();
        if (operation.equals("อนุมัติโดยคณบดี")) {
            try {
                FXRouter.goTo("faculty-officer-manage-request-send-to-dean-page");
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        } else if (operation.equals("คำร้องถูกปฏิเสธ")) {
            try {
                FXRouter.goTo("faculty-officer-manage-request-reject-page");
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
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
