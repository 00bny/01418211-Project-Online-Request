//package ku.cs.controllers.facultyOfficer.requestDetail;
//
//import javafx.application.Platform;
//import javafx.event.ActionEvent;
//import javafx.fxml.FXML;
//import javafx.fxml.Initializable;
//import javafx.scene.control.Label;
//import javafx.scene.control.ScrollPane;
//import javafx.scene.control.TableView;
//import javafx.scene.image.Image;
//import javafx.scene.image.ImageView;
//import javafx.scene.paint.ImagePattern;
//import javafx.scene.shape.Circle;
//import ku.cs.models.*;
//import ku.cs.services.*;
//
//import java.io.IOException;
//import java.net.URL;
//import java.util.ResourceBundle;
//import java.util.UUID;
//
//public class FacultyOfficerResignRequestController implements Initializable {
//    @FXML
//    private ImageView KULogoView;
//    @FXML private Circle circle;
//    @FXML private ScrollPane scrollPane;
//
//    @FXML private TableView<?> approverTableView;
//
//    @FXML private Label studentNameLabel;
//    @FXML private Label studentIdLabel;
//    @FXML private Label studentFacultyLabel;
//    @FXML private Label studentDepartmentLabel;
//    @FXML private Label requestIdLabel;
//    @FXML private Label reasonLabel;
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
//    @Override
//    public void initialize(URL url, ResourceBundle resourceBundle) {
//        Image image = new Image(getClass().getResource("/images/ku-white-logo.png").toString());
//        KULogoView.setImage(image);
//
//        Image profile = new Image(getClass().getResource("/images/profile.png").toString());
//        circle.setFill(new ImagePattern(profile));
//
//        Platform.runLater(() -> {
//            scrollPane.setVvalue(0.0);
//        });
//
//        requestDatasource = new RequestListFileDatasource("data", "request");
//        requestList = requestDatasource.readData();
//
//        studentDatasource = new StudentListFileDatasource("data","role","student.csv");
//        studentList = studentDatasource.readData();
//
//        facultyDatasource = new FacultyListFileDatasource("data", "faculty-and-department", "faculty.csv");
//        facultyList = facultyDatasource.readData();
//
//        departmentDatasource = new DepartmentListFileDatasource("data", "faculty-and-department", "department.csv");
//        departmentList = departmentDatasource.readData();
//
//        UUID requestUuid = (UUID) FXRouter.getData();
//        request = requestList.findRequestByUuid(requestUuid);
//        showRequest(request);
//    }
//
//    private void showRequest(Request request) {
//        requestIdLabel.setText(request.getId());
////        reasonLabel.setText(reason);
//
//        UUID studentUuid = request.getStudentUuid();
//        Student student = studentList.findStudentByUuid(studentUuid);
//        if (student != null) {
//            String studentName = student.getName();
//            studentNameLabel.setText(studentName);
//            studentIdLabel.setText(student.getId());
//
//            UUID facultyUuid = student.getFacultyUuid();
//            Faculty faculty = facultyList.findFacultyByUuid(facultyUuid);
//            String facultyName = faculty.getFacultyName();
//            studentFacultyLabel.setText(facultyName);
//
//            UUID departmentUuid = student.getDepartmentUuid();
//            Department department = departmentList.findDepartmentByUuid(departmentUuid);
//            String departmentName = department.getDepartmentName();
//            studentDepartmentLabel.setText(departmentName);
//
//        } else {
//            studentNameLabel.setText("");
//            studentFacultyLabel.setText("");
//            studentDepartmentLabel.setText("");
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
//
//    @FXML
//    void onApproveButtonClick(ActionEvent event) {}
//    @FXML
//    void onRejectButtonClick(ActionEvent event) {}
//
//
//
//}
