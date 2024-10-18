package ku.cs.controllers.admin.officerTeacher;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.MenuButton;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;
import ku.cs.models.*;
import ku.cs.services.*;
import org.apache.fontbox.ttf.TrueTypeCollection;

import java.io.File;
import java.io.IOException;
import java.util.Map;
import java.util.UUID;

public class AdminEditOfficerTeacherController {
    @FXML
    private ImageView KULogoView;
    @FXML
    private Circle circle;
    @FXML
    private Label nameLabel;
    @FXML
    private Label roleLabel;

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

    private UserList userList;

    private AdminListFileDatasource adminListFileDatasource;
    private FacultyListFileDatasource facultyDatasource;
    private DepartmentListFileDatasource departmentDatasource;

    private AdminList adminList;
    private FacultyList facultyList;
    private DepartmentList departmentList;

    private UUID userUuid;
    private Admin admin;
    private User selectedUser;

    @FXML
    public void initialize() {
        facultyDatasource = new FacultyListFileDatasource("data", "faculty-and-department", "faculty.csv");
        facultyList = facultyDatasource.readData();

        departmentDatasource = new DepartmentListFileDatasource("data", "faculty-and-department", "department.csv");
        departmentList = departmentDatasource.readData();

        userList = new UserList();
        userList.readUser();

        // -------------------------------------------------- //
        adminListFileDatasource = new AdminListFileDatasource("data", "role", "admin.csv");
        adminList = adminListFileDatasource.readData();

        PassData passData = (PassData) FXRouter.getData();
        userUuid = passData.getUserUuid();
        admin = adminList.findAdminByUuid(userUuid);

        MenuUtil menuUtil = new MenuUtil(userUuid);
        menuUtil.setKULogo(KULogoView);
        menuUtil.setUserInfo(circle, nameLabel, roleLabel, admin);
        menuUtil.createContextMenu(circle);
        // --------------------------------------------------- //

        UUID selectedUserUuid = (UUID) passData.getData();
        selectedUser = userList.findUserByUuid(selectedUserUuid);

        if (selectedUser != null) {
            displaySelectedUserData();
        }
    }

    private void displaySelectedUserData() {
        String name = selectedUser.getName().split(" ")[0];
        String surName = selectedUser.getName().split(" ")[1];
        nameField.setText(name);
        surnameField.setText(surName);
        userNameField.setText(selectedUser.getUsername());

        String profilePicturePath;
        if (selectedUser.getProfile() == null) {
            profilePicturePath = "data/image/profile.png";
        } else {
            profilePicturePath = selectedUser.getProfile();
        }
        File profilePictureFile = new File(profilePicturePath);
        Image userPicture = new Image(profilePictureFile.toURI().toString());
        profileOldUserCircle.setFill(new ImagePattern(userPicture));

        if (selectedUser instanceof Advisor) {
            Advisor advisor = (Advisor) selectedUser;
            Faculty faculty = facultyList.findFacultyByUuid(advisor.getFacultyUuid());
            Department department = departmentList.findDepartmentByUuid(advisor.getDepartmentUuid());
            idField.setText(advisor.getId());
            emailField.setText(advisor.getEmail());
            facultyMenuButton.setText(faculty.getFacultyName());
            departmentMenuButton.setText(department.getDepartmentName());
            roleMenuButton.setText("อาจารย์ที่ปรึกษา");
        } else if (selectedUser instanceof FacultyOfficer) {
            FacultyOfficer facultyOfficer = (FacultyOfficer) selectedUser;
            idField.setDisable(true);
            emailField.setText(facultyOfficer.getEmail());
            Faculty faculty = facultyList.findFacultyByUuid(facultyOfficer.getFacultyUuid());

            facultyMenuButton.setText(faculty.getFacultyName());
            departmentMenuButton.setText("-");
            roleMenuButton.setText("เจ้าหน้าที่คณะ");
        } else if (selectedUser instanceof DepartmentOfficer) {
            DepartmentOfficer departmentOfficer = (DepartmentOfficer) selectedUser;
            idField.setDisable(true);
            emailField.setText(departmentOfficer.getEmail());
            Faculty faculty = facultyList.findFacultyByUuid(departmentOfficer.getFacultyUuid());
            Department department = departmentList.findDepartmentByUuid(departmentOfficer.getDepartmentUuid());

            facultyMenuButton.setText(faculty.getFacultyName());
            departmentMenuButton.setText(department.getDepartmentName());
            roleMenuButton.setText("เจ้าหน้าที่ภาควิชา");
        }

    }

    @FXML
    public void onSaveButtonClick() {}

    //Navigation Bar
    @FXML
    public void onButtonDashboardClick() {
        try {
            FXRouter.goTo("dashboard",new PassData(userUuid));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void onButtonManageUserClick() {
        try {
            FXRouter.goTo("admin-manage-user",new PassData(userUuid));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void onButtonAddFacultyClick() {
        try {
            FXRouter.goTo("admin-add-faculty",new PassData(userUuid));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void onButtonAddDepartmentClick() {
        try {
            FXRouter.goTo("admin-add-department",new PassData(userUuid));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void onButtonManageOfficerTeacherClick() {
        try {
            FXRouter.goTo("admin-manage-officer-teacher",new PassData(userUuid));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void onButtonBackClick() {
        try {
            FXRouter.goTo("admin-manage-officer-teacher",new PassData(userUuid));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

}
