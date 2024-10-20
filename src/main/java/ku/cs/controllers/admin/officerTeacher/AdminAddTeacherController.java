package ku.cs.controllers.admin.officerTeacher;

import at.favre.lib.crypto.bcrypt.BCrypt;
import javafx.embed.swing.SwingFXUtils;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;
import javafx.stage.FileChooser;
import ku.cs.models.*;
import ku.cs.services.*;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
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
    private Label nameLabel;
    @FXML
    private Label roleLabel;

    @FXML
    private TextField nameField;
    @FXML
    private TextField surnameField;
    @FXML
    private TextField idField;
    @FXML
    private TextField userNameField;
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

    private Advisor advisor;
    private Admin admin;

    private AdvisorListFileDatasource advisorListFileDatasource;
    private FacultyListFileDatasource facultyDatasource;
    private DepartmentListFileDatasource departmentDatasource;
    private AdminListFileDatasource adminListFileDatasource;

    private AdvisorList advisorList;
    private FacultyList facultyList;
    private DepartmentList departmentList;
    private AdminList adminList;
    private UserList userList;

    private Faculty selectedFaculty;
    private Department selectedDepartment;

    private UUID userUuid;
    private UUID advisorUuid;
    private String uploadedPicturePath = null;

    private CustomAlert errorAlert;
    private CustomAlert alert;


    @FXML
    public void initialize() {
        advisorListFileDatasource = new AdvisorListFileDatasource("data","role","advisor.csv");
        advisorList = advisorListFileDatasource.readData();

        facultyDatasource = new FacultyListFileDatasource("data", "faculty-and-department", "faculty.csv");
        facultyList = facultyDatasource.readData();

        departmentDatasource = new DepartmentListFileDatasource("data", "faculty-and-department", "department.csv");
        departmentList = departmentDatasource.readData();

        adminListFileDatasource = new AdminListFileDatasource("data", "role", "admin.csv");
        adminList = adminListFileDatasource.readData();

        PassData passData = (PassData) FXRouter.getData();
        userUuid = passData.getUserUuid();
        admin = adminList.findAdminByUuid(userUuid);

        MenuUtil menuUtil = new MenuUtil(userUuid);
        menuUtil.setKULogo(KULogoView);
        menuUtil.setUserInfo(circle, nameLabel, roleLabel, admin);
        menuUtil.createContextMenu(circle);

        userList = new UserList();
        userList.readUser();

        advisorUuid = UUID.randomUUID();

        errorAlert = new CustomAlert(Alert.AlertType.ERROR);
        alert = new CustomAlert(Alert.AlertType.ERROR);

        setupFacultyMenuButton();
        departmentMenuButton.setDisable(true);
    }

    @FXML
    private void onUploadPictureButtonClick() {
        FileChooser fileChooser = new FileChooser();
        FileChooser.ExtensionFilter extFilter = new FileChooser.ExtensionFilter("Image Files", "*.png", "*.jpg", "*.gif", "*.bmp");
        fileChooser.getExtensionFilters().add(extFilter);

        File file = fileChooser.showOpenDialog(circle.getScene().getWindow());

        try {
            BufferedImage originalImage = ImageIO.read(file);
            BufferedImage croppedImage = cropImageToSquare(originalImage);

            String newFileName = advisorUuid + getFileExtension(file.getName());
            File newFile = new File("data/image/" + newFileName);
            newFile.getParentFile().mkdirs();

            ImageIO.write(croppedImage, "png", newFile);

            uploadedPicturePath = newFile.getPath();

            Image croppedFXImage = SwingFXUtils.toFXImage(croppedImage, null);
            profileNewUserCircle.setFill(new ImagePattern(croppedFXImage));
            circle.setFill(new ImagePattern(croppedFXImage));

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

    private BufferedImage cropImageToSquare(BufferedImage originalImage) {
        int width = originalImage.getWidth();
        int height = originalImage.getHeight();
        int squareSize = Math.min(width, height);

        int x = (width - squareSize) / 2;
        int y = (height - squareSize) / 2;

        return originalImage.getSubimage(x, y, squareSize, squareSize);
    }

    @FXML
    public void onSaveButtonClick() {
        if (nameField.getText().isEmpty() || surnameField.getText().isEmpty() || idField.getText().isEmpty() || userNameField.getText().isEmpty() || emailField.getText().isEmpty() || defaultPasswordField.getText().isEmpty() || selectedFaculty == null || selectedDepartment == null) {
            errorAlert.showAlert("Error", "กรุณากรอกข้อมูลให้ครบทุกช่อง");
            return;
        }

        String name = nameField.getText() + " " + surnameField.getText();
        String id = idField.getText();
        String email = emailField.getText();
        String username = userNameField.getText();
        String defaultPassword = defaultPasswordField.getText();
        String defaultPasswordEncrypt = BCrypt.withDefaults().hashToString(12, defaultPassword.toCharArray());

        for(User user : userList.getUsers()){
            if(user.getUsername().equals(username)){
                errorAlert.showAlert("Error", "ชื่อบัญชีผู้ใช้มีในระบบแล้ว กรุณาใช้ชื่อบัญชีผู้ใช้อื่น");
                return;
            }
        }

        if(uploadedPicturePath == null){
            uploadedPicturePath = "data/image/profile.png";
        }

        // localDateTime and profile must be modified later
        advisorList.addNewAdvisor(username, defaultPasswordEncrypt, name, null, "ใช้งานได้", uploadedPicturePath, "อาจารย์ที่ปรึกษา", advisorUuid, id, selectedFaculty.getFacultyUuid(), selectedDepartment.getDepartmentUuid(), email);
        advisorListFileDatasource.writeData(advisorList);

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
