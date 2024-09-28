package ku.cs.controllers.departmentOfficer.manageStudent;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.MenuButton;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;
import ku.cs.models.*;
import ku.cs.services.*;

import java.io.IOException;
import java.util.UUID;

public class DepartmentOfficerEditStudentController {
    @FXML private ImageView KULogoView;
    @FXML private Circle circle;
    @FXML private Label nameLabel;
    @FXML private Label roleLabel;
    @FXML private TextField studentIdTextField;
    @FXML private TextField studentNameTextField;
    @FXML private TextField studentSurnameTextField;
    @FXML private TextField studentEmailTextField;
    @FXML private Label studentFacultyLabel;
    @FXML private Label studentDepartmentLabel;
    @FXML private MenuButton selectAdvisorMenuButton;

    private Student student;
    private StudentList studentList;
    private FacultyList facultyList;
    private DepartmentList departmentList;
    private AdvisorList advisorList;
    private DepartmentOfficer departmentOfficer;
    private DepartmentOfficerList departmentOfficerList;

    private StudentListFileDatasource studentDatasource;
    private FacultyListFileDatasource facultyDatasource;
    private DepartmentListFileDatasource departmentDatasource;
//    private AdvisorListFileDatasource advisorDatasource;
    private DepartmentOfficerListFileDatasource departmentOfficerDatasource;

    @FXML
    public void initialize() {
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

//        advisorDatasource = new AdvisorListFileDatasource("data","role","advisor.csv");
//        advisorList = advisorDatasource.readData();

        departmentOfficerDatasource = new DepartmentOfficerListFileDatasource("data", "role", "department-officer.csv");
        departmentOfficerList = departmentOfficerDatasource.readData();

        UUID studentUuid = (UUID) FXRouter.getData();
        student = studentList.findStudentByUuid(studentUuid);
        showStudent(student);

        UUID uuid = FXRouter.getCurrentUserUuid();
        departmentOfficer = departmentOfficerList.findDepartmentOfficerByUuid(uuid);

        nameLabel.setText(departmentOfficer.getName());
        roleLabel.setText(departmentOfficer.getRole());

//        showSelectAdvisorMenuButton(advisorlist);
    }

    private void showStudent(Student student) {
        String id = student.getId();
        String name = student.getName().split(" ")[0];
        String surname = student.getName().split(" ")[1];
        String email = student.getEmail();

        UUID departmentUuid = student.getDepartmentUuid();
        Department departmentFromUuid = departmentList.findDepartmentByUuid(departmentUuid);
        String department = departmentFromUuid.getDepartmentName();

        UUID facultyUuid = student.getFacultyUuid();
        Faculty facultyFromUuid = facultyList.findFacultyByUuid(facultyUuid);
        String faculty = facultyFromUuid.getFacultyName();

//        still don't have advisor list file datasource
//        UUID approverUuid = student.getAdvisorUuid();
//        Advisor advisorFromUuid = advisorList.findAdvisorByUuid(approverUuid);
//        String advisor = advisorFromUuid.getName();

        studentIdTextField.setText(id);
        studentNameTextField.setText(name);
        studentSurnameTextField.setText(surname);
        studentEmailTextField.setText(email);
        studentFacultyLabel.setText(faculty);
        studentDepartmentLabel.setText(department);
//        selectAdvisorMenuButton.setText(advisor);
    }

    private void showSelectAdvisorMenuButton(AdvisorList advisorlist) {

    }

    @FXML
    public void onSaveButtonClick() {}
    @FXML
    public void onCancelButtonClick() {}

    @FXML
    public void onRequestListMenuButtonClick() {
        try {
            FXRouter.goTo("department-officer-request-list-page");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void onApproverMenuButtonClick() {
        try {
            FXRouter.goTo("department-officer-manage-approver-page");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void onManageStudentMenuButtonClick() {
        try {
            FXRouter.goTo("department-officer-manage-student-page");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void onBackButtonClick() {
        try {
            FXRouter.goTo("department-officer-manage-student-page");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
