package ku.cs.controllers.general;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;
import ku.cs.models.Student;
import ku.cs.models.StudentList;
import ku.cs.services.FXRouter;
import ku.cs.services.StudentListFileDatasource;

import java.io.IOException;
import java.time.LocalDateTime;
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

    private StudentList studentList;
    private StudentListFileDatasource studentListFileDatasource;

    @FXML
    public void initialize() {
        Image user = new Image(getClass().getResource("/images/user.png").toString());
        Image logo = new Image(getClass().getResource("/images/ku-white-logo.png").toString());
        circle.setFill(new ImagePattern(user));
        KULogoView.setImage(logo);

        studentListFileDatasource = new StudentListFileDatasource("data","role","student.csv");
        studentList = studentListFileDatasource.readData();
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
            throw new IllegalArgumentException("All fields must be filled!");
        }

        if (!password.equals(confirmPassword)) {
            throw new IllegalArgumentException("Passwords do not match!");
        }

        boolean studentFound = false;
        for (Student student : studentList.getStudents()) {
            String parts[] = student.getName().split(" ");
            if (parts[0].equals(name) && parts[1].equals(surname) && student.getId().equals(id) && student.getEmail().equals(email)) {
                studentList.getStudents().remove(student);

                UUID uuid = UUID.randomUUID();
                String fullName = String.join(" ", name, surname);
                Student newStudent = new Student(username, password, fullName, LocalDateTime.now(), "active", "/images/profile.png", "นักศึกษา", uuid, id, student.getFacultyUuid(), student.getDepartmentUuid(), email, student.getAdvisorUuid());

                newStudent.setPassword(password);
                studentList.addNewStudentObject(newStudent);
                studentFound = true;
                break;
            }
        }

        if (!studentFound) {
            throw new IllegalArgumentException("Student not found with the provided details!");
        }

        studentListFileDatasource.writeData(studentList);

        try {
            FXRouter.goTo("login");
        } catch (IOException e) {
            throw new RuntimeException("Failed to navigate to the login page", e);
        }
    }



}
