package ku.cs.controllers.advisor;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;
import ku.cs.models.*;
import ku.cs.services.*;

import java.util.UUID;

import java.io.IOException;

public class ProtestResignController {
    @FXML
    private Circle circle;

    @FXML
    private ImageView KULogoView;

    private StudentListFileDatasource studentDatasource;
    private FacultyListFileDatasource facultyDatasource;
    private DepartmentListFileDatasource departmentDatasource;

    private StudentList studentList;
    private FacultyList facultyList;
    private DepartmentList departmentList;
    private RequestList requestList;

    private UUID userUuid;

    private Request request;
    private Student student;

    @FXML private Label studentnameLabel;
    @FXML private Label studentidLabel;
    @FXML private Label studentfacultyLabel;
    @FXML private Label studentdepartmentLabel;
    @FXML private Label studentemailLabel;

    @FXML private Label requestDateLabel;
    @FXML private Label requestTimeLabel;
    @FXML private Label requestStatusLabel;

    @FXML
    private void initialize() {
        Image image = new Image(getClass().getResource("/images/ku-white-logo.png").toString());
        KULogoView.setImage(image);

        Image profile = new Image(getClass().getResource("/images/profile.png").toString());
        circle.setFill(new ImagePattern(profile));

        studentDatasource = new StudentListFileDatasource("data","role","student.csv");
        studentList = studentDatasource.readData();

        facultyDatasource = new FacultyListFileDatasource("data", "faculty-and-department", "faculty.csv");
        facultyList = facultyDatasource.readData();

        departmentDatasource = new DepartmentListFileDatasource("data", "faculty-and-department", "department.csv");
        departmentList = departmentDatasource.readData();

        PassData passData = (PassData) FXRouter.getData();
        userUuid = passData.getUserUuid();

        Object routerData = FXRouter.getData();

        if (routerData instanceof UUID) {
            UUID studentUuid = (UUID) routerData;

            student = studentList.findStudentByUuid(studentUuid);
            if (student != null) {
                showStudent(student);
            }
        }
    }

    @FXML
    public void onApproveProtestButtonClick() {
        try {
            FXRouter.goTo("protest-approve-page", new PassData(userUuid));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void onRejectProtestButtonClick() {
        try {
            FXRouter.goTo("protest-reject-page", new PassData(userUuid));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void onBackToAdviserPageButtonClick() {
        try {
            FXRouter.goTo("advisor-page");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void onSettingButtonClick() {
        try {
            FXRouter.goTo("setting");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void showRequest(Request request) {
        String dateTime = request.getDate(); // Get the full date-time string
        String[] parts = dateTime.split("T"); // Split the string into date and time components

        if (parts.length == 2) {
            String date = parts[0];  // Extract the date part
            String time = parts[1];  // Extract the time part

            // Set the date and time to the respective labels
            requestDateLabel.setText(date);
            requestTimeLabel.setText(time);
        } else {
            // Handle the case where the date and time format might not be correct
            requestDateLabel.setText("Invalid date");
            requestTimeLabel.setText("Invalid time");
        }

        requestStatusLabel.setText(request.getStatus());
    }

    public void showStudent(Student student) {
        studentnameLabel.setText(student.getName());
        studentidLabel.setText(student.getId());

        Faculty faculty = facultyList.findFacultyByUuid(student.getFacultyUuid());
        studentfacultyLabel.setText(faculty.getFacultyName());

        Department department = departmentList.findDepartmentByUuid(student.getDepartmentUuid());
        studentdepartmentLabel.setText(department.getDepartmentName());

        studentemailLabel.setText(student.getEmail());
    }
}
