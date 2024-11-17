package ku.cs.controllers.general;

import javafx.embed.swing.SwingFXUtils;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;
import javafx.stage.FileChooser;
import ku.cs.models.*;
import ku.cs.services.CustomAlert;
import ku.cs.services.FXRouter;
import ku.cs.services.StudentListFileDatasource;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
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

    private UUID studentUUID;
    private Student student;
    private StudentList studentList;
    private StudentListFileDatasource studentListFileDatasource;
    private UserList userList;
    private CustomAlert alert;
    private String uploadedPicturePath = null;

    @FXML
    public void initialize() {
        File profilePictureFile = new File("data/image/ku-white-logo.png");
        Image logo = new Image(profilePictureFile.toURI().toString());
        KULogoView.setImage(logo);

        studentListFileDatasource = new StudentListFileDatasource("data","role","student.csv");
        studentList = studentListFileDatasource.readData();

        userList = new UserList();
        userList.readUser();

        studentUUID = UUID.randomUUID();

        alert = new CustomAlert(Alert.AlertType.ERROR);
    }

    @FXML
    public void onCreateAccountButtonClick(){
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
            alert.showAlert("Error","ยืนยันรหัสผ่านไม่ถูกต้อง กรุณาตรวจสอบอีกครั้ง");
            return;
        }

        student = studentList.findStudentById(id);

        if (student == null || !student.getName().equals(name + " " + surname)  || !student.getId().equals(id) || !student.getEmail().equals(email)) {
            alert.showAlert("Error","ไม่พบข้อมูลในระบบ กรุณาตรวจสอบข้อมูลอีกครั้ง");
            return;
        }

        for(User user : userList.getUsers()) {
            if (usernameTextField.getText().equals(user.getUsername())){
                alert.showAlert("Error","ชื่อบัญชีผู้ใช้งานมีอยู่แล้วในระบบ กรุณาเปลี่ยนชื่อบัญชีผู้ใช้งาน");
                return;
            }
        }

        LocalDateTime currentDateTime = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy'T'HH:mm:ss");
        String formattedDateTime = currentDateTime.format(formatter);

        student.setUsername(username);
        student.setPassword(password);
        student.setUuid(studentUUID);
        student.setDate(formattedDateTime);
        student.setStatus("ใช้งานได้");

        if (uploadedPicturePath != null) {
            student.setProfile(uploadedPicturePath);
        } else {
            student.setProfile("data/image/profile.png");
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

        File file = fileChooser.showOpenDialog(circle.getScene().getWindow());

        try {
            BufferedImage originalImage = ImageIO.read(file);
            BufferedImage croppedImage = cropImageToSquare(originalImage);

            String newFileName = studentUUID + getFileExtension(file.getName());
            File newFile = new File("data/image/" + newFileName);
            newFile.getParentFile().mkdirs();

            ImageIO.write(croppedImage, "png", newFile);

            uploadedPicturePath = newFile.getPath();

            Image croppedFXImage = SwingFXUtils.toFXImage(croppedImage, null);
            circle.setFill(new ImagePattern(croppedFXImage));

        } catch (NullPointerException e) {
            alert.showAlert("Error", "ไม่มีการบันทึกภาพ");
        } catch (IllegalArgumentException e) {
            alert.showAlert("Error", "ไม่มีการบันทึกภาพ");
        } catch (IOException e) {
            alert.showAlert("Error", "ไม่สามารถบันทึกภาพได้ กรุณาลองอีกครั้ง");
        }
    }


    private BufferedImage cropImageToSquare(BufferedImage originalImage) {
        int width = originalImage.getWidth();
        int height = originalImage.getHeight();
        int squareSize = Math.min(width, height);

        int x = (width - squareSize) / 2;
        int y = (height - squareSize) / 2;

        return originalImage.getSubimage(x, y, squareSize, squareSize);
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
