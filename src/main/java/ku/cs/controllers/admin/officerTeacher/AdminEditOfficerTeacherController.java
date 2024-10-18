package ku.cs.controllers.admin.officerTeacher;

import javafx.fxml.FXML;
import javafx.scene.control.MenuButton;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;
import ku.cs.models.DepartmentList;
import ku.cs.models.FacultyList;
import ku.cs.models.Student;
import ku.cs.models.User;
import ku.cs.services.FXRouter;

import java.io.IOException;
import java.util.Map;

public class AdminEditOfficerTeacherController {
    @FXML
    private ImageView KULogoView;
    @FXML
    private Circle circle;

    @FXML
    private TextField nameField;
    @FXML
    private TextField surnameField;
    @FXML
    private TextField userNameField;
    @FXML
    private TextField emailField;
    @FXML
    private TextField idField;
    @FXML
    private MenuButton departmentMenuButton;
    @FXML
    private MenuButton facultyMenuButton;
    @FXML
    private MenuButton roleMenuButton;
    @FXML
    private Circle profileOldUserCircle;

    private FacultyList facultyList;
    private DepartmentList departmentList;

    @FXML
    public void initialize() {
        Image image = new Image(getClass().getResource("/images/ku-white-logo.png").toString());
        KULogoView.setImage(image);

        Image profile = new Image(getClass().getResource("/images/profile.png").toString());
        circle.setFill(new ImagePattern(profile));
        profileOldUserCircle.setFill(new ImagePattern(profile));

        // Get the passed user data from the previous controller
        User selectedUser = (User) FXRouter.getData();

        if (selectedUser != null) {
            // Fill the fields with the selected user's data
            nameField.setText(selectedUser.getName());
            userNameField.setText(selectedUser.getUsername());

            // Assuming you have a method to split the name into first and last name
            String[] nameParts = selectedUser.getName().split(" ");
            if (nameParts.length > 1) {
                surnameField.setText(nameParts[1]);
            }

            if (selectedUser instanceof Student) {
                emailField.setText(((Student) selectedUser).getEmail());
                facultyMenuButton.setText(facultyList.findFacultyByUuid(((Student) selectedUser).getFacultyUuid()).getFacultyName());
                departmentMenuButton.setText(departmentList.findDepartmentByUuid(((Student) selectedUser).getDepartmentUuid()).getDepartmentName());
            }
            // Similarly, handle other roles like Advisor, DepartmentOfficer, etc.
        }
    }

    //Navigation Bar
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
    public void onButtonBackClick() {
        try {
            FXRouter.goTo("admin-manage-officer-teacher");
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
