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
import ku.cs.models.*;
import ku.cs.services.*;

import java.io.IOException;
import java.util.Stack;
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

        Image userPicture = new Image(getClass().getResource(student.getProfile()).toString());
        circle.setFill(new ImagePattern(userPicture));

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
        FXRouter.clearCurrentUserUuid(); // Clear the user data
        try {
            FXRouter.goTo("login"); // Navigate back to the login page
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

}


