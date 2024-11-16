package ku.cs.controllers.admin.officerTeacher;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;
import ku.cs.models.*;
import ku.cs.services.*;
import org.apache.fontbox.ttf.TrueTypeCollection;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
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
    private Label selectedRoleLabel;
    @FXML
    private Label id;
    @FXML
    private Circle profileOldUserCircle;
    @FXML
    private Label departmentLabel;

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
    private Faculty selectedFaculty;
    private Department selectedDepartment;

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
        // --------------------------------------------------- //

        UUID selectedUserUuid = (UUID) passData.getData();
        selectedUser = userList.findUserByUuid(selectedUserUuid);

        MenuUtil menuUtil = new MenuUtil(userUuid, selectedUserUuid);
        menuUtil.setKULogo(KULogoView);
        menuUtil.setUserInfo(circle, nameLabel, roleLabel, admin);
        menuUtil.createContextMenu(circle);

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
            selectedFaculty = facultyList.findFacultyByUuid(advisor.getFacultyUuid());
            selectedDepartment = departmentList.findDepartmentByUuid(advisor.getDepartmentUuid());
            idField.setText(advisor.getId());
            emailField.setText(advisor.getEmail());
            facultyMenuButton.setText(selectedFaculty.getFacultyName());
            departmentMenuButton.setText(selectedDepartment.getDepartmentName());
            selectedRoleLabel.setText("อาจารย์ที่ปรึกษา");
        } else if (selectedUser instanceof FacultyOfficer) {
            FacultyOfficer facultyOfficer = (FacultyOfficer) selectedUser;
            id.setVisible(false);
            idField.setVisible(false);
            departmentLabel.setVisible(false);
            departmentMenuButton.setVisible(false);
            emailField.setText(facultyOfficer.getEmail());
            selectedFaculty = facultyList.findFacultyByUuid(facultyOfficer.getFacultyUuid());

            facultyMenuButton.setText(selectedFaculty.getFacultyName());
            departmentMenuButton.setText("-");
            selectedRoleLabel.setText("เจ้าหน้าที่คณะ");
        } else if (selectedUser instanceof DepartmentOfficer) {
            DepartmentOfficer departmentOfficer = (DepartmentOfficer) selectedUser;
            id.setVisible(false);
            idField.setVisible(false);
            emailField.setText(departmentOfficer.getEmail());
            selectedFaculty = facultyList.findFacultyByUuid(departmentOfficer.getFacultyUuid());
            selectedDepartment = departmentList.findDepartmentByUuid(departmentOfficer.getDepartmentUuid());

            facultyMenuButton.setText(selectedFaculty.getFacultyName());
            departmentMenuButton.setText(selectedDepartment.getDepartmentName());
            selectedRoleLabel.setText("เจ้าหน้าที่ภาควิชา");
        }
        setupFacultyMenuButton();
        setupDepartmentMenuButton(selectedFaculty);
    }

    @FXML
    public void onSaveButtonClick() {

        if(selectedUser instanceof Advisor) {
            if (nameField.getText().isEmpty() || surnameField.getText().isEmpty() || userNameField.getText().isEmpty() || emailField.getText().isEmpty() || idField.getText().isEmpty()  || departmentMenuButton.getText().isEmpty() || facultyMenuButton.getText().isEmpty()) {
                CustomAlert errorAlert = new CustomAlert(Alert.AlertType.ERROR);
                errorAlert.showAlert("Error", "กรุณากรอกข้อมูลให้ครบทุกช่อง");
                return;
            }

            String name = nameField.getText() + " " + surnameField.getText();
            String username = userNameField.getText();
            String email = emailField.getText();
            String id = idField.getText();

            selectedUser.setName(name);
            selectedUser.setUsername(username);
            ((Advisor)selectedUser).setEmail(email);
            ((Advisor)selectedUser).setId(id);
            if (selectedFaculty != null) {
                ((Advisor) selectedUser).setFacultyUuid(selectedFaculty.getFacultyUuid());
            }
            if (selectedDepartment != null) {
                ((Advisor) selectedUser).setDepartmentUuid(selectedDepartment.getDepartmentUuid());
            }
        }
        else if(selectedUser instanceof DepartmentOfficer) {
            if (nameField.getText().isEmpty() || surnameField.getText().isEmpty() || userNameField.getText().isEmpty() || emailField.getText().isEmpty()  || departmentMenuButton.getText().isEmpty() || facultyMenuButton.getText().isEmpty()) {
                CustomAlert errorAlert = new CustomAlert(Alert.AlertType.ERROR);
                errorAlert.showAlert("Error", "กรุณากรอกข้อมูลให้ครบทุกช่อง");
                return;
            }

            String name = nameField.getText() + " " + surnameField.getText();
            String username = userNameField.getText();
            String email = emailField.getText();

            selectedUser.setName(name);
            selectedUser.setUsername(username);
            ((DepartmentOfficer)selectedUser).setEmail(email);
            if (selectedFaculty != null) {
                ((DepartmentOfficer) selectedUser).setFacultyUuid(selectedFaculty.getFacultyUuid());
            }
            if (selectedDepartment != null) {
                ((DepartmentOfficer) selectedUser).setDepartmentUuid(selectedDepartment.getDepartmentUuid());
            }
        }else if(selectedUser instanceof FacultyOfficer) {
            if (nameField.getText().isEmpty() || surnameField.getText().isEmpty() || userNameField.getText().isEmpty() || emailField.getText().isEmpty() || facultyMenuButton.getText().isEmpty()) {
                CustomAlert errorAlert = new CustomAlert(Alert.AlertType.ERROR);
                errorAlert.showAlert("Error", "กรุณากรอกข้อมูลให้ครบทุกช่อง");
                return;
            }

            String name = nameField.getText() + " " + surnameField.getText();
            String username = userNameField.getText();
            String email = emailField.getText();

            selectedUser.setName(name);
            selectedUser.setUsername(username);
            ((FacultyOfficer)selectedUser).setEmail(email);
            if (selectedFaculty != null) {
                ((FacultyOfficer) selectedUser).setFacultyUuid(selectedFaculty.getFacultyUuid());
            }
        }
        userList.writeUser(userList);
        try {
            FXRouter.goTo("admin-manage-officer-teacher",new PassData(userUuid));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }


    }

    private void setupFacultyMenuButton() {
        facultyMenuButton.getItems().clear();

        for (Faculty faculty : facultyList.getFaculties()) {
            MenuItem menuItem = new MenuItem(faculty.getFacultyName());
            menuItem.setOnAction(event -> {
                if (selectedFaculty == null || !selectedFaculty.getFacultyUuid().equals(faculty.getFacultyUuid())) {
                    facultyMenuButton.setText(faculty.getFacultyName());
                    selectedFaculty = faculty;

                    departmentMenuButton.setText("เลือกคณะ");
                    departmentMenuButton.getItems().clear();
                    selectedDepartment = null;

                    setupDepartmentMenuButton(selectedFaculty);
                }
            });
            facultyMenuButton.getItems().add(menuItem);
        }
    }

    private void setupDepartmentMenuButton(Faculty selectedFaculty) {
        departmentMenuButton.getItems().clear();
        selectedDepartment = null;

        List<Department> facultyDepartments = new ArrayList<>();

        // กรองภาควิชาที่อยู่ในคณะที่เลือก
        for (Department department : departmentList.getDepartments()) {
            if (department.getFacultyUuid().equals(selectedFaculty.getFacultyUuid())) {
                facultyDepartments.add(department);
            }
        }

        if (facultyDepartments.isEmpty()) {
            MenuItem noDepMenuItem = new MenuItem("-");
            noDepMenuItem.setDisable(true);
            departmentMenuButton.getItems().add(noDepMenuItem);
            departmentMenuButton.setText("-");
            departmentMenuButton.setDisable(true);
        } else {
            for (Department department : facultyDepartments) {
                MenuItem menuItem = new MenuItem(department.getDepartmentName());
                menuItem.setOnAction(event -> {
                    departmentMenuButton.setText(department.getDepartmentName());
                    selectedDepartment = department;
                });
                departmentMenuButton.getItems().add(menuItem);
            }
            departmentMenuButton.setDisable(false);
        }
    }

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
