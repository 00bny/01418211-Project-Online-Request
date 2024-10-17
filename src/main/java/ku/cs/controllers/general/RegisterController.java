package ku.cs.controllers.general;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;
import javafx.stage.FileChooser;
import ku.cs.models.PassData;
import ku.cs.models.Student;
import ku.cs.models.StudentList;
import ku.cs.services.CroppedImage;
import ku.cs.services.CustomAlert;
import ku.cs.services.FXRouter;
import ku.cs.services.StudentListFileDatasource;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

public class RegisterController {
    @FXML
    private Circle circle;

    @FXML
    private ImageView KULogoView;

    @FXML
    private TextField nameTextField;

    @FXML
    private TextField surnameTextField;

    @FXML
    private TextField idTextField;

    @FXML
    private TextField emailTextField;

    @FXML
    private TextField usernameTextField;

    @FXML
    private TextField passwordTextField;

    @FXML
    private TextField confirmPasswordTextField;

    private Student student;
    private StudentList studentList;
    private StudentListFileDatasource studentListFileDatasource;
    private CustomAlert alert;
    private File file;

    @FXML
    public void initialize() {
        Image logo = new Image(getClass().getResource("/images/ku-white-logo.png").toString());
        KULogoView.setImage(logo);

        studentListFileDatasource = new StudentListFileDatasource("data","role","student.csv");
        studentList = studentListFileDatasource.readData();

        alert = new CustomAlert(Alert.AlertType.ERROR);
    }

    @FXML
    public void onCreateAccountButtonClick() throws Exception {
        String name = nameTextField.getText();
        String surname = surnameTextField.getText();
        String id = idTextField.getText();
        String email = emailTextField.getText();
        String username = usernameTextField.getText();
        String password = passwordTextField.getText();
        String confirmPassword = confirmPasswordTextField.getText();

        if (name.isEmpty() || surname.isEmpty() || id.isEmpty() || email.isEmpty() ||
                username.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
            alert.showAlert("Error","กรุณากรอกข้อมูลให้ครบทุกช่อง");
            return;
        }

        if (!password.equals(confirmPassword)) {
            alert.showAlert("Error","รหัสผ่านใหม่ไม่ตรงกัน กรุณาตรวจสอบอีกครั้ง");
            return;
        }

        student = studentList.findStudentById(id);

        if (student == null || !student.getName().equals(name + " " + surname)  || !student.getId().equals(id) || !student.getEmail().equals(email)) {
            alert.showAlert("Error","ไม่พบข้อมูลในระบบ กรุณาตรวจสอบข้อมูลอีกครั้ง");
            return;
        }

        UUID uuid = UUID.randomUUID();

        LocalDateTime currentDateTime = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy'T'HH:mm:ss");
        String formattedDateTime = currentDateTime.format(formatter);

        student.setUsername(username);
        student.setPassword(password);
        student.setUuid(uuid);
        student.setDate(formattedDateTime);
        student.setStatus("active");

        if(student.getProfile().isEmpty()) {
            student.setProfile("data/image/profile.png");
        }else{
            String newFileName = student.getUuid() + getFileExtension(file.getName());
            File newFile = new File("data/image/" + newFileName);

            newFile.getParentFile().mkdirs();

            Files.copy(file.toPath(), newFile.toPath(), StandardCopyOption.REPLACE_EXISTING);

            student.setProfile(newFile.getPath());
        }

        studentListFileDatasource.writeData(studentList);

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

        file = fileChooser.showOpenDialog(circle.getScene().getWindow());

        try {
            CroppedImage croppedImageService = new CroppedImage();
            circle.setFill(croppedImageService.showImage(file.toString()));

        } catch (NullPointerException e) {
            alert.showAlert("Error", "ไม่มีการบันทึกภาพ");
        }
    }

    private String getFileExtension(String fileName) {
        int dotIndex = fileName.lastIndexOf('.');
        return (dotIndex > 0) ? fileName.substring(dotIndex) : "";
    }

    @FXML
    public void onBackButtonClick() {
        try {
            FXRouter.goTo("login");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

}
