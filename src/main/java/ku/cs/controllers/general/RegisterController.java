package ku.cs.controllers.general;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;
import ku.cs.models.Student;
import ku.cs.models.StudentList;
import ku.cs.services.CustomAlert;
import ku.cs.services.FXRouter;
import ku.cs.services.StudentListFileDatasource;

import java.io.IOException;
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

    @FXML
    public void initialize() {
        Image user = new Image(getClass().getResource("/images/user.png").toString());
        Image logo = new Image(getClass().getResource("/images/ku-white-logo.png").toString());
        circle.setFill(new ImagePattern(user));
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
        student.setProfile("/images/profile.png");

        studentListFileDatasource.writeData(studentList);

        try {
            FXRouter.goTo("login");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

}
