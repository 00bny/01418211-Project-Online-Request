//package ku.cs.controllers;
//
//import javafx.beans.property.SimpleStringProperty;
//import javafx.event.ActionEvent;
//import javafx.fxml.FXML;
//import javafx.fxml.FXMLLoader;
//import javafx.fxml.Initializable;
//import javafx.scene.Parent;
//import javafx.scene.Scene;
//import javafx.scene.control.ChoiceBox;
//import javafx.scene.control.Label;
//import javafx.scene.control.MenuItem;
//import javafx.scene.image.Image;
//import javafx.scene.image.ImageView;
//import javafx.scene.paint.ImagePattern;
//import javafx.scene.shape.Circle;
//import javafx.stage.Stage;
//import ku.cs.models.*;
//import ku.cs.services.*;
//
//import java.io.IOException;
//import java.net.URL;
//import java.time.LocalDateTime;
//import java.util.ArrayList;
//import java.util.ResourceBundle;
//import java.util.UUID;
//
//public class FacultyOfficerManageRequestController implements Initializable {
//    @FXML
//    private ImageView KULogoView;
//    @FXML
//    private Circle circle;
//
//    @FXML private Label requestIdLabel;
//    @FXML private Label requestTypeLabel;
//    @FXML private Label senderNameLabel;
//    @FXML private Label senderFacultyLabel;
//    @FXML private Label senderDepartmentLabel;
//
//    private RequestListFileDatasource requestDatasource;
//    private StudentListFileDatasource studentDatasource;
//    private FacultyListFileDatasource facultyDatasource;
//    private DepartmentListFileDatasource departmentDatasource;
//
//    private Datasource<RequestList> datasource;
//    private RequestList requestList;
//    private Request request;
//
//    StudentList studentList = new StudentList();
//    FacultyList facultyList = new FacultyList();
//    DepartmentList departmentList = new DepartmentList();
//
//    @FXML
//    private MenuItem sendToDeanMenuItem;
//    @FXML
//    private MenuItem rejectMenuItem;
//
//    @Override
//    public void initialize(URL url, ResourceBundle resourceBundle) {
//        Image image = new Image(getClass().getResource("/images/ku-white-logo.png").toString());
//        KULogoView.setImage(image);
//
//        Image profile = new Image(getClass().getResource("/images/profile.png").toString());
//        circle.setFill(new ImagePattern(profile));
//
//        requestDatasource = new RequestListFileDatasource("data", "request-list-w-uuid.csv");
//        requestList = requestDatasource.readData();
//
//        studentDatasource = new StudentListFileDatasource("data", "user", "student-list-w-uuid.csv");
//        studentList = studentDatasource.readData();
//
//        facultyDatasource = new FacultyListFileDatasource("data", "faculty-list.csv");
//        facultyList = facultyDatasource.readData();
//
//        departmentDatasource = new DepartmentListFileDatasource("data", "department-list.csv");
//        departmentList = departmentDatasource.readData();
//
//        UUID requestUuid = (UUID) FXRouter.getData();
//        request = requestList.findRequestByUuid(requestUuid);
//        showRequest(request);
//
//        sendToDeanMenuItem.setOnAction(this::onSendToDeanMenuItemClick);
//        rejectMenuItem.setOnAction(this::onRejectMenuItemClick);
//    }
//
//    private void showRequest(Request request) {
//        requestIdLabel.setText(request.getId());
//        requestTypeLabel.setText(request.getType());
//
//        UUID studentUuid = request.getStudentUuid();
//        Student student = studentList.findStudentByUuid(studentUuid);
//        if (student != null) {
//            String studentName = student.getName();
//            senderNameLabel.setText(studentName);
//
//            UUID facultyUuid = student.getFacultyUuid();
//            Faculty faculty = facultyList.findFacultyByUuid(facultyUuid);
//            String facultyName = faculty.getFacultyName();
//            senderFacultyLabel.setText(facultyName);
//
//            UUID departmentUuid = student.getDepartmentUuid();
//            Department department = departmentList.findDepartmentByUuid(departmentUuid);
//            String departmentName = department.getDepartmentName();
//            senderDepartmentLabel.setText(departmentName);
//
//        } else {
//            senderNameLabel.setText("");
//            senderFacultyLabel.setText("");
//            senderDepartmentLabel.setText("");
//        }
//    }
//
//    public void onSendToDeanMenuItemClick(ActionEvent actionEvent) {
//        try {
//            FXRouter.goTo("faculty-officer-manage-request-send-to-dean-page", request.getUuid());
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        }
//    }
//
//    public void onRejectMenuItemClick(ActionEvent actionEvent) {
//        try {
//            FXRouter.goTo("faculty-officer-manage-request-reject-page", request.getUuid());
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        }
//    }
//
//    @FXML
//    public void onRequestListMenuButtonClick() {
//        try {
//            FXRouter.goTo("faculty-officer-request-list-page");
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        }
//    }
//
//    @FXML
//    public void onApproverMenuButtonClick() {
//        try {
//            FXRouter.goTo("faculty-officer-manage-approver-page");
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        }
//    }
//
//    @FXML
//    public void onBackButtonClick() {
//        try {
//            FXRouter.goTo("faculty-officer-request-list-page");
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        }
//    }
//}
