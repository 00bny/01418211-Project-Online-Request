package ku.cs.controllers.admin.officerTeacher;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;
import ku.cs.models.*;
import ku.cs.services.*;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

public class AdminAddTeacherController {
    @FXML
    private ImageView KULogoView;
    @FXML
    private Circle circle;

    @FXML
    private TextField nameField;
    @FXML
    private TextField surnameField;
    @FXML
    private TextField idField;
    @FXML
    private TextField usernameField;
    @FXML
    private TextField emailField;
    @FXML
    private TextField defaultPasswordField;
    @FXML
    private MenuButton facultyMenuButton;
    @FXML
    private MenuButton departmentMenuButton;
    @FXML
    private Circle profileNewUserCircle;

    private AdvisorListFileDatasource advisorListFileDatasource;
    private FacultyListFileDatasource facultyDatasource;
    private DepartmentListFileDatasource departmentDatasource;

    private AdvisorList advisorList;
    private FacultyList facultyList;
    private DepartmentList departmentList;

    private Faculty selectedFaculty;
    private Department selectedDepartment;

    private CustomAlert errorAlert;

    @FXML
    public void initialize() {
        Image image = new Image(getClass().getResource("/images/ku-white-logo.png").toString());
        KULogoView.setImage(image);

        Image profile = new Image(getClass().getResource("/images/profile.png").toString());
        circle.setFill(new ImagePattern(profile));
        profileNewUserCircle.setFill(new ImagePattern(profile));

        advisorListFileDatasource = new AdvisorListFileDatasource("data","role","advisor.csv");
        advisorList = advisorListFileDatasource.readData();

        facultyDatasource = new FacultyListFileDatasource("data", "faculty-and-department", "faculty.csv");
        facultyList = facultyDatasource.readData();


        departmentDatasource = new DepartmentListFileDatasource("data", "faculty-and-department", "department.csv");
        departmentList = departmentDatasource.readData();

        errorAlert = new CustomAlert(Alert.AlertType.ERROR);

        setupFacultyMenuButton();
        departmentMenuButton.setDisable(true);
    }

    @FXML
    public void onSaveButtonClick() {
        if (nameField.getText().isEmpty() || surnameField.getText().isEmpty() || idField.getText().isEmpty() || usernameField.getText().isEmpty() || emailField.getText().isEmpty() || defaultPasswordField.getText().isEmpty()) {
            errorAlert.showAlert("Error", "กรุณากรอกข้อมูลให้ครบทุกช่อง");
            return;
        }

        String selectedFaculty = facultyMenuButton.getText();
        String selectedDepartment = departmentMenuButton.getText();

        if ("คณะ".equals(selectedFaculty) || "ภาควิชา".equals(selectedDepartment)) {
            errorAlert.showAlert("Error", "กรุณาเลือกคณะและภาควิชา");
            return;
        }

        String name = nameField.getText() + " " + surnameField.getText();
        String id = idField.getText();
        String email = emailField.getText();
        String username = usernameField.getText();
        String defaultPassword = defaultPasswordField.getText();

        // localDateTime and profile must be modified later
        advisorList.addNewAdvisor(username, defaultPassword, name, null, "inactive", null, "อาจารย์", UUID.randomUUID(), id, null, null, email);
        advisorListFileDatasource.writeData(advisorList);

        try {
            FXRouter.goTo("admin-manage-officer-teacher");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private void setupFacultyMenuButton() {
        facultyMenuButton.getItems().clear();

        for (Faculty faculty : facultyList.getFaculties()) {
            MenuItem menuItem = new MenuItem(faculty.getFacultyName());
            menuItem.setOnAction(event -> {
                facultyMenuButton.setText(faculty.getFacultyName());
                selectedFaculty = faculty;
                setupDepartmentMenuButton(selectedFaculty);
                departmentMenuButton.setDisable(false);
            });
            facultyMenuButton.getItems().add(menuItem);
        }
    }

    private void setupDepartmentMenuButton(Faculty selectedFaculty) {
        departmentMenuButton.getItems().clear();
        departmentMenuButton.setText("ภาควิชา");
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

    //Navigation bar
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
    public void onButtonManageFacultyClick() {
        try {
            FXRouter.goTo("admin-add-faculty");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void onButtonManageDepartmentClick() {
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
    public void onButtonSettingClick() {
        try {
            FXRouter.goTo("setting");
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
}
