package ku.cs.controllers.admin.officerTeacher;

import javafx.fxml.FXML;
import javafx.scene.control.MenuButton;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;
import ku.cs.models.User;
import ku.cs.services.FXRouter;

import java.io.IOException;
import java.time.LocalDateTime;

public class AdminManageOfficerTeacherController {
    @FXML
    private ImageView KULogoImageView;
    @FXML
    private Circle profileCircle;
    @FXML
    private Circle profileUserCircle;
    @FXML
    private MenuButton facultyMenuButton;

    @FXML
    private TableView<User> officerTeacherTableView;
    @FXML
    TableColumn<User, String> userNameColumn;
    @FXML
    TableColumn<User, String> nameColumn;
    @FXML
    TableColumn<User, String> roleColumn;
    @FXML
    TableColumn<User, String> facultyColumn;
    @FXML
    TableColumn<User, String> departmentColumn;

    @FXML
    private TextField searchfield;

    @FXML
    public void initialize() {
        Image image = new Image(getClass().getResource("/images/ku-white-logo.png").toString());
        KULogoImageView.setImage(image);

        Image profile = new Image(getClass().getResource("/images/profile.png").toString());
        profileCircle.setFill(new ImagePattern(profile));
        profileUserCircle.setFill(new ImagePattern(profile));
    }

    @FXML
    private void handleSciFaculty() {
        facultyMenuButton.setText("คณะวิทยาศาสตร์");
    }

    @FXML
    private void handleVetFaculty() {
        facultyMenuButton.setText("คณะสัตวแพทยศาสตร์");
    }

    @FXML
    private void handleEngFaculty() {
        facultyMenuButton.setText("คณะวิศวกรรมศาสตร์");
    }

    @FXML
    private void handleHumFaculty() {
        facultyMenuButton.setText("คณะมนุษยศาสตร์");
    }

    @FXML
    public void onButtonDashboardClick() {
        try {
            FXRouter.goTo("dashboard");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void onButtonManageUserClick() {
        try {
            FXRouter.goTo("admin-manage-user");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void onButtonAddFacultyClick() {
        try {
            FXRouter.goTo("admin-add-faculty");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void onButtonAddDepartmentClick() {
        try {
            FXRouter.goTo("admin-add-department");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void onButtonManageOfficerTeacherClick() {
        try {
            FXRouter.goTo("admin-manage-officer-teacher");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void onButtonGoToAddOfficerTeacherPageClick() {
        try {
            FXRouter.goTo("admin-add-officer-teacher");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void onButtonGoToEditOfficerTeacherPageClick() {
        try {
            FXRouter.goTo("admin-edit-officer-teacher");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void onButtonSettingClick() {
        try {
            FXRouter.goTo("setting");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
