package ku.cs.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;
import ku.cs.models.Student;
import ku.cs.models.StudentList;
import ku.cs.services.Datasource;
import ku.cs.services.FXRouter;
import ku.cs.services.StudentListFileDatasource;

import java.io.IOException;
import java.util.Stack;
import java.util.UUID;


public class SettingController {
    @FXML
    private Circle circle;

    @FXML
    private ImageView KULogoView;

    private Student student;
    private StudentList studentList;

    private Datasource<StudentList> datasource;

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
    public void initialize() {
        Image user = new Image(getClass().getResource("/images/user.png").toString());
        Image logo = new Image(getClass().getResource("/images/ku-white-logo.png").toString());
        circle.setFill(new ImagePattern(user));
        KULogoView.setImage(logo);

        datasource = new StudentListFileDatasource("data","role","student.csv");
        studentList = datasource.readData();

        UUID uuid = FXRouter.getCurrentUserUuid();
        student = studentList.findStudentByUuid(uuid);

//        nameLabel.setText(student.getName());
//        userLabel.setText(student.getUsername());
//        idLabel.setText(student.getId());
//        roleLabel.setText(student.getRole());
//        facultyLabel.setText();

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

}


