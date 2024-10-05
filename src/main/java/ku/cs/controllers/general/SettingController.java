package ku.cs.controllers.general;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;
import javafx.stage.FileChooser;
import ku.cs.models.*;
import ku.cs.services.*;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.UUID;


public class SettingController {
    @FXML
    private Circle circle;

    @FXML
    private ImageView KULogoView;

    private Student student;
    private Faculty faculty;
    private Department department;

    private StudentList studentList;
    private FacultyList facultyList;
    private DepartmentList departmentList;

    private Datasource<StudentList> studentDatasource;
    private Datasource<FacultyList> facultyDatasource;
    private Datasource<DepartmentList> departmentDatasource;

    @FXML
    private Label nameLabel;

    @FXML
    private Label userLabel;

    @FXML
    private Label idLabel;

    @FXML
    private Label roleLabel;

    @FXML
    private Label facultyLabel;

    @FXML
    private Label departmentLabel;

    @FXML
    private Label emailLabel;

    @FXML
    private TextField oldPasswordTextField;

    @FXML
    private TextField newPasswordTextField;

    @FXML
    private TextField confirmNewPasswordTextField;

    private CustomAlert alert;

    @FXML
    public void initialize() {
        Image logo = new Image(getClass().getResource("/images/ku-white-logo.png").toString());
        KULogoView.setImage(logo);

        studentDatasource = new StudentListFileDatasource("data","role","student.csv");
        studentList = studentDatasource.readData();

        UUID uuid = FXRouter.getCurrentUserUuid();
        student = studentList.findStudentByUuid(uuid);

        facultyDatasource = new FacultyListFileDatasource("data","faculty-and-department","faculty.csv");
        facultyList = facultyDatasource.readData();
        faculty = facultyList.findFacultyByUuid(student.getFacultyUuid());

        departmentDatasource = new DepartmentListFileDatasource("data","faculty-and-department","department.csv");
        departmentList = departmentDatasource.readData();
        department = departmentList.findDepartmentByUuid(student.getDepartmentUuid());

        nameLabel.setText(student.getName());
        userLabel.setText(student.getUsername());
        idLabel.setText(student.getId());
        roleLabel.setText(student.getRole());
        facultyLabel.setText(faculty.getFacultyName());
        departmentLabel.setText(department.getDepartmentName());
        emailLabel.setText(student.getEmail());

        String profilePicturePath = student.getProfile();
        File profilePictureFile = new File(profilePicturePath);
        Image userPicture = new Image(profilePictureFile.toURI().toString());
        circle.setFill(new ImagePattern(userPicture));

        alert = new CustomAlert(Alert.AlertType.ERROR);
    }

    @FXML
    public void onAboutUsButtonClick() {
        try {
            FXRouter.goTo("aboutus");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void onBackButtonClick() {
        try {
            FXRouter.back();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void onLogoutButtonClick() {
        FXRouter.clearCurrentUserUuid();
        try {
            FXRouter.goTo("login");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void onChangePasswordButtonClick() {
        String oldPassword = oldPasswordTextField.getText();
        String newPassword = newPasswordTextField.getText();
        String confirmNewPassword = confirmNewPasswordTextField.getText();

        if (oldPassword.isEmpty() || newPassword.isEmpty() || confirmNewPassword.isEmpty()) {
            alert.showAlert("Error","กรุณากรอกข้อมูลให้ครบทุกช่อง");
            return;
        }

        if (!student.validatePassword(oldPassword)) {
            alert.showAlert("Error","รหัสผ่านเก่าไม่ถูกต้อง กรุณาตรวจสอบและกรอกใหม่อีกครั้ง");
            return;
        }

        if (!newPassword.equals(confirmNewPassword)) {
            alert.showAlert("Error","รหัสผ่านใหม่ไม่ตรงกัน กรุณาตรวจสอบอีกครั้ง");
            return;
        }

        student.setPassword(newPassword);
        studentDatasource.writeData(studentList);

        try {
            FXRouter.goTo("login");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    private void onUploadPictureButtonClick() {
        FileChooser fileChooser = new FileChooser();
        FileChooser.ExtensionFilter extFilter = new FileChooser.ExtensionFilter("Image Files", "*.png", "*.jpg", "*.gif", "*.bmp");
        fileChooser.getExtensionFilters().add(extFilter);

        File file = fileChooser.showOpenDialog(circle.getScene().getWindow());

        try {
            String newFileName = student.getUuid() + getFileExtension(file.getName());
            File newFile = new File("data/image/" + newFileName);

            newFile.getParentFile().mkdirs();

            Files.copy(file.toPath(), newFile.toPath(), StandardCopyOption.REPLACE_EXISTING);

            Image image = new Image(newFile.toURI().toString());
            circle.setFill(new ImagePattern(image));

            student.setProfile(newFile.getPath());
            studentDatasource.writeData(studentList);
        } catch (IOException e) {
            alert.showAlert("Error", "ไม่สามารถบันทึกภาพได้ กรุณาลองอีกครั้ง");
        }

    }

    private String getFileExtension(String fileName) {
        int dotIndex = fileName.lastIndexOf('.');
        return (dotIndex > 0) ? fileName.substring(dotIndex) : "";
    }


}


