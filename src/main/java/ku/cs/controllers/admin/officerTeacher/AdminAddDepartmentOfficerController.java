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

public class AdminAddDepartmentOfficerController {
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
    private TextField defaultPasswordField;
    @FXML
    private MenuButton facultyMenuButton;
    @FXML
    private MenuButton departmentMenuButton;

    @FXML
    private Circle profileNewUserCircle;

    private UserList userList;

    private AdminListFileDatasource adminListFileDatasource;
    private DepartmentListFileDatasource departmentDatasource;
    private FacultyListFileDatasource facultyDatasource;
    private DepartmentOfficerListFileDatasource departmentOfficerListDatasource;

    private AdminList adminList;
    private DepartmentOfficerList departmentOfficerList;
    private FacultyList facultyList;
    private DepartmentList departmentList;

    private UUID userUuid;
    private UUID departmentOfficerUuid;
    private String uploadedPicturePath = null;
    private Faculty selectedFaculty;
    private Department selectedDepartment;
    private Admin admin;

    private CustomAlert errorAlert;
    private CustomAlert alert;

    @FXML
    public void initialize() {
        adminListFileDatasource = new AdminListFileDatasource("data", "role", "admin.csv");
        adminList = adminListFileDatasource.readData();

        facultyDatasource = new FacultyListFileDatasource("data", "faculty-and-department", "faculty.csv");
        facultyList = facultyDatasource.readData();

        departmentDatasource = new DepartmentListFileDatasource("data", "faculty-and-department", "department.csv");
        departmentList = departmentDatasource.readData();

        departmentOfficerListDatasource = new DepartmentOfficerListFileDatasource("data", "role", "department-officer.csv");
        departmentOfficerList = departmentOfficerListDatasource.readData();

        userList = new UserList();
        userList.readUser();

        PassData passData = (PassData) FXRouter.getData();
        userUuid = passData.getUserUuid();
        admin = adminList.findAdminByUuid(userUuid);

        MenuUtil menuUtil = new MenuUtil(userUuid);
        menuUtil.setKULogo(KULogoView);
        menuUtil.setUserInfo(circle, nameLabel, roleLabel, admin);
        menuUtil.createContextMenu(circle);

        departmentOfficerUuid = UUID.randomUUID();

        errorAlert = new CustomAlert(Alert.AlertType.ERROR);
        alert = new CustomAlert(Alert.AlertType.ERROR);

        setupFacultyMenuButton();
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

            String newFileName = departmentOfficerUuid + getFileExtension(file.getName());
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
        if (nameField.getText().isEmpty() || surnameField.getText().isEmpty() || userNameField.getText().isEmpty() || emailField.getText().isEmpty() || defaultPasswordField.getText().isEmpty() || selectedFaculty == null || selectedDepartment == null) {
            errorAlert.showAlert("Error", "กรุณากรอกข้อมูลให้ครบทุกช่อง");
            return;
        }

        String name = nameField.getText() + " " + surnameField.getText();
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
        departmentOfficerList.addDepartmentOfficer(username, defaultPasswordEncrypt, name, null, "ใช้งานได้", uploadedPicturePath, "เจ้าหน้าที่ภาควิชา", departmentOfficerUuid, selectedFaculty.getFacultyUuid(), selectedDepartment.getDepartmentUuid(), email);
        departmentOfficerListDatasource.writeData(departmentOfficerList);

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
