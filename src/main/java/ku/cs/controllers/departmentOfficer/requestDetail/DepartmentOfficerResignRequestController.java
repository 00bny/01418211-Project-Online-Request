package ku.cs.controllers.departmentOfficer.requestDetail;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;
import ku.cs.models.*;
import ku.cs.services.*;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import java.util.UUID;

public class DepartmentOfficerResignRequestController implements Initializable {
    @FXML private ImageView KULogoView;
    @FXML private Circle circle;
    @FXML private ScrollPane scrollPane;
    @FXML private Label nameLabel;
    @FXML private Label roleLabel;
    @FXML private TableView<?> requestStatusTableView;
    @FXML private MenuButton selectApproverMenuButton;
    @FXML private Label studentNameLabel;
    @FXML private Label studentIdLabel;
    @FXML private Label studentFacultyLabel;
    @FXML private Label studentDepartmentLabel;
    @FXML private Label reasonLabel;

    private Request request;
    private RequestList requestList;
    private StudentList studentList;
    private FacultyList facultyList;
    private DepartmentList departmentList;
    private ApproverList approverList;
    private DepartmentOfficer departmentOfficer;
    private DepartmentOfficerList departmentOfficerList;

    private RequestListFileDatasource requestDatasource;
    private StudentListFileDatasource studentDatasource;
    private FacultyListFileDatasource facultyDatasource;
    private DepartmentListFileDatasource departmentDatasource;
    private ApproverListFileDatasource approverDatasource;
    private DepartmentOfficerListFileDatasource departmentOfficerDatasource;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        Image image = new Image(getClass().getResource("/images/ku-white-logo.png").toString());
        KULogoView.setImage(image);

        Image profile = new Image(getClass().getResource("/images/profile.png").toString());
        circle.setFill(new ImagePattern(profile));

        Platform.runLater(() -> {
            scrollPane.setVvalue(0.0);
        });

        requestDatasource = new RequestListFileDatasource("data", "request");
        requestList = requestDatasource.readData();

        studentDatasource = new StudentListFileDatasource("data", "role", "student.csv");
        studentList = studentDatasource.readData();

        facultyDatasource = new FacultyListFileDatasource("data", "faculty-and-department", "faculty.csv");
        facultyList = facultyDatasource.readData();

        departmentDatasource = new DepartmentListFileDatasource("data", "faculty-and-department", "department.csv");
        departmentList = departmentDatasource.readData();

        approverDatasource = new ApproverListFileDatasource("data", "approver", "approver.csv");
        approverList = approverDatasource.readData();

        departmentOfficerDatasource = new DepartmentOfficerListFileDatasource("data", "role", "department-officer.csv");
        departmentOfficerList = departmentOfficerDatasource.readData();

        UUID requestUuid = (UUID) FXRouter.getData();
        request = requestList.findRequestByUuid(requestUuid);
        showRequest(request);

        UUID uuid = FXRouter.getCurrentUserUuid();
        departmentOfficer = departmentOfficerList.findDepartmentOfficerByUuid(uuid);

        nameLabel.setText(departmentOfficer.getName());
        roleLabel.setText(departmentOfficer.getRole());

        showSelectApproverMenuButton(approverList);
    }

    private void showRequest(Request request) {
//        reasonLabel.setText(reason);

        UUID studentUuid = request.getStudentUuid();
        Student student = studentList.findStudentByUuid(studentUuid);
        if (student != null) {
            String studentName = student.getName();
            studentNameLabel.setText(studentName);
            studentIdLabel.setText(student.getId());

            UUID facultyUuid = student.getFacultyUuid();
            Faculty faculty = facultyList.findFacultyByUuid(facultyUuid);
            String facultyName = faculty.getFacultyName();
            studentFacultyLabel.setText(facultyName);

            UUID departmentUuid = student.getDepartmentUuid();
            Department department = departmentList.findDepartmentByUuid(departmentUuid);
            String departmentName = department.getDepartmentName();
            studentDepartmentLabel.setText(departmentName);

        } else {
            studentNameLabel.setText("");
            studentFacultyLabel.setText("");
            studentDepartmentLabel.setText("");
        }
    }

    private void showSelectApproverMenuButton(ApproverList approverList) {
        selectApproverMenuButton.getItems().clear();
        for (Approver approver : approverList.getApprovers()) {
            if (approver.getDepartmentUuid()!=null && approver.getDepartmentUuid().equals(departmentOfficer.getDepartmentUuid())) {
                String shownApproverName = approver.getName();
                String position = approver.getPosition();
                MenuItem menuItem = new MenuItem(shownApproverName + " (" + position + ")");
                menuItem.setOnAction(e -> selectApproverMenuButton.setText(shownApproverName + " (" + position + ")"));
                selectApproverMenuButton.getItems().add(menuItem);
            }
        }
    }



//        for (Approver approver : approverList.getApprovers()) {
//            System.out.println(approver);
//            UUID approverDepartmentUuid = approver.getDepartmentUuid();
//            if (approverDepartmentUuid.equals(departmentOfficer.getDepartmentUuid())) {
//                String shownApproverName = approver.getName();
//                MenuItem menuItem = new MenuItem(shownApproverName);
//                menuItem.setOnAction(e -> selectApproverMenuButton.setText(shownApproverName));
//                selectApproverMenuButton.getItems().add(menuItem);
//            }
//        }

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
            FXRouter.goTo("department-officer-request-list-page");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    void onApproveButtonClick(ActionEvent event) {}
    @FXML
    void onRejectButtonClick(ActionEvent event) {}



}
