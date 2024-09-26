package ku.cs.controllers.departmentOfficer.manageStudent;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;
import ku.cs.models.StudentList;
import ku.cs.services.FXRouter;

import java.io.IOException;

public class DepartmentOfficerEditStudentController {
    @FXML
    private ImageView KULogoView;
    @FXML
    private Circle circle;
    @FXML private Label nameLabel;
    @FXML private Label roleLabel;

    @FXML
    public void initialize() {
        Image image = new Image(getClass().getResource("/images/ku-white-logo.png").toString());
        KULogoView.setImage(image);

        Image profile = new Image(getClass().getResource("/images/profile.png").toString());
        circle.setFill(new ImagePattern(profile));

//        showStudent(studentList);
    }

    @FXML
    public void onRequestListMenuButtonClick() {
        try {
            FXRouter.goTo("department-officer-request-list-page");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void onApproverMenuButtonClick() {
        try {
            FXRouter.goTo("department-officer-manage-approver-page");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void onManageStudentMenuButtonClick() {
        try {
            FXRouter.goTo("department-officer-manage-student-page");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void onBackButtonClick() {
        try {
            FXRouter.goTo("department-officer-manage-student-page");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
