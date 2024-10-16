package ku.cs.controllers.general;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.image.PixelReader;
import javafx.scene.image.WritableImage;
import javafx.scene.layout.Pane;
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

    @FXML
    private Label nameLabel;

    @FXML
    private Label userLabel;

    @FXML
    private Label studentIdLabel;

    @FXML
    private Label studentRoleLabel;

    @FXML
    private Label studentFacultyLabel;

    @FXML
    private Label studentDepartmentLabel;

    @FXML
    private Label studentEmailLabel;

    @FXML
    private Label roleLabel;

    @FXML
    private Label facultyLabel;

    @FXML
    private Label departmentLabel;

    @FXML
    private Label emailLabel;

    @FXML
    private Label facultyOfficerRoleLabel;

    @FXML
    private Label facultyOfficerFacultyLabel;

    @FXML
    private Label facultyOfficerEmailLabel;

    @FXML
    private Label adminRoleLabel;

    @FXML
    private TextField oldPasswordTextField;

    @FXML
    private TextField newPasswordTextField;

    @FXML
    private TextField confirmNewPasswordTextField;

    @FXML
    private Pane studentPane;

    @FXML
    private Pane advisorDepartmentOfficerPane;

    @FXML
    private Pane facultyOfficerPane;

    @FXML
    private Pane adminPane;

    private UUID userUuid;

    private User user;
    private Faculty faculty;
    private Department department;

    private Student student;
    private Advisor advisor;
    private DepartmentOfficer departmentOfficer;
    private FacultyOfficer facultyOfficer;
    private Admin admin;

    private UserList userList;
    private FacultyList facultyList;
    private DepartmentList departmentList;

    private Datasource<FacultyList> facultyDatasource;
    private Datasource<DepartmentList> departmentDatasource;

    private CustomAlert alert;

    @FXML
    public void initialize() {
        Image logo = new Image(getClass().getResource("/images/ku-white-logo.png").toString());
        KULogoView.setImage(logo);

        facultyDatasource = new FacultyListFileDatasource("data", "faculty-and-department", "faculty.csv");
        facultyList = facultyDatasource.readData();
        departmentDatasource = new DepartmentListFileDatasource("data", "faculty-and-department", "department.csv");
        departmentList = departmentDatasource.readData();

        userList = new UserList();
        userList.readUser();

        PassData passData = (PassData) FXRouter.getData();
        userUuid = passData.getUserUuid();
        user = userList.findUserByUuid(userUuid);
        showInformation();

        alert = new CustomAlert(Alert.AlertType.ERROR);
    }

    @FXML
    public void onAboutUsButtonClick() {
        try {
            FXRouter.goTo("aboutus", new PassData(userUuid));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void onBackButtonClick() {
        try {
            FXRouter.back(new PassData(userUuid));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void onLogoutButtonClick() {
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

        if (!user.validatePassword(oldPassword)) {
            alert.showAlert("Error","รหัสผ่านเก่าไม่ถูกต้อง กรุณาตรวจสอบและกรอกใหม่อีกครั้ง");
            return;
        }

        if (!newPassword.equals(confirmNewPassword)) {
            alert.showAlert("Error","รหัสผ่านใหม่ไม่ตรงกัน กรุณาตรวจสอบอีกครั้ง");
            return;
        }

        user.setPassword(newPassword);
        userList.writeUser(userList);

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
            String newFileName = user.getUuid() + getFileExtension(file.getName());
            File newFile = new File("data/image/" + newFileName);

            newFile.getParentFile().mkdirs();

            Files.copy(file.toPath(), newFile.toPath(), StandardCopyOption.REPLACE_EXISTING);

            user.setProfile(newFile.getPath());
            userList.writeUser(userList);

            CroppedImage croppedImageService = new CroppedImage();
            circle.setFill(croppedImageService.showImage(newFile.toString()));

        } catch (NullPointerException e) {
            alert.showAlert("Error", "ไม่มีการบันทึกภาพ");
        } catch (IOException e) {
            alert.showAlert("Error", "ไม่สามารถบันทึกภาพได้ กรุณาลองอีกครั้ง");
        }

    }

    private String getFileExtension(String fileName) {
        int dotIndex = fileName.lastIndexOf('.');
        return (dotIndex > 0) ? fileName.substring(dotIndex) : "";
    }

    private void showInformation(){
        nameLabel.setText(user.getName());
        userLabel.setText(user.getUsername());

        String profilePicturePath = user.getProfile();
        System.out.println(profilePicturePath);
        CroppedImage croppedImageService = new CroppedImage();
        circle.setFill(croppedImageService.showImage(profilePicturePath));

        if(user.getRole().equals("นักศึกษา")){
            student = (Student) user;

            faculty = facultyList.findFacultyByUuid(student.getFacultyUuid());
            department = departmentList.findDepartmentByUuid(student.getDepartmentUuid());

            studentIdLabel.setText(student.getId());
            studentRoleLabel.setText(student.getRole());
            studentFacultyLabel.setText(faculty.getFacultyName());
            studentDepartmentLabel.setText(department.getDepartmentName());
            studentEmailLabel.setText(student.getEmail());

            studentPane.setVisible(true);
            advisorDepartmentOfficerPane.setVisible(false);
            facultyOfficerPane.setVisible(false);
            adminPane.setVisible(false);
        }else if(user.getRole().equals("อาจารย์ที่ปรึกษา")){
            advisor = (Advisor) user;

            faculty = facultyList.findFacultyByUuid(advisor.getFacultyUuid());
            department = departmentList.findDepartmentByUuid(advisor.getDepartmentUuid());

            roleLabel.setText(advisor.getRole());
            facultyLabel.setText(faculty.getFacultyName());
            departmentLabel.setText(department.getDepartmentName());
            emailLabel.setText(advisor.getEmail());

            studentPane.setVisible(false);
            advisorDepartmentOfficerPane.setVisible(true);
            facultyOfficerPane.setVisible(false);
            adminPane.setVisible(false);
        }else if(user.getRole().equals("เจ้าหน้าที่ภาควิชา")){
            departmentOfficer = (DepartmentOfficer) user;

            faculty = facultyList.findFacultyByUuid(departmentOfficer.getFacultyUuid());
            department = departmentList.findDepartmentByUuid(departmentOfficer.getDepartmentUuid());

            roleLabel.setText(departmentOfficer.getRole());
            facultyLabel.setText(faculty.getFacultyName());
            departmentLabel.setText(department.getDepartmentName());
            emailLabel.setText(departmentOfficer.getEmail());

            studentPane.setVisible(false);
            advisorDepartmentOfficerPane.setVisible(true);
            facultyOfficerPane.setVisible(false);
            adminPane.setVisible(false);
        }else if(user.getRole().equals("เจ้าหน้าที่คณะ")){
            facultyOfficer = (FacultyOfficer) user;

            faculty = facultyList.findFacultyByUuid(facultyOfficer.getFacultyUuid());

            facultyOfficerRoleLabel.setText(facultyOfficer.getRole());
            facultyOfficerFacultyLabel.setText(faculty.getFacultyName());
            facultyOfficerEmailLabel.setText(facultyOfficer.getEmail());

            studentPane.setVisible(false);
            advisorDepartmentOfficerPane.setVisible(false);
            facultyOfficerPane.setVisible(true);
            adminPane.setVisible(false);
        }else if(user.getRole().equals("ผู้ดูแลระบบ")){
            admin = (Admin) user;

            adminRoleLabel.setText(admin.getRole());

            studentPane.setVisible(false);
            advisorDepartmentOfficerPane.setVisible(false);
            facultyOfficerPane.setVisible(false);
            adminPane.setVisible(true);
        }

    }


}


