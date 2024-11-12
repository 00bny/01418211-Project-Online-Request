//package ku.cs.controllers.advisor;
//
//import javafx.beans.property.SimpleStringProperty;
//import javafx.fxml.FXML;
//import javafx.scene.control.Label;
//import javafx.scene.control.TableColumn;
//import javafx.scene.control.TableView;
//import javafx.scene.control.cell.PropertyValueFactory;
//import javafx.scene.image.Image;
//import javafx.scene.image.ImageView;
//import javafx.scene.paint.ImagePattern;
//import javafx.scene.shape.Circle;
//import ku.cs.models.*;
//import ku.cs.services.*;
//
//import java.io.IOException;
//import java.time.LocalDateTime;
//import java.util.UUID;
//
//public class ProtestApproveController {
//    @FXML
//    private ImageView KULogoView;
//
//    @FXML
//    private Circle circle;
//
//    private RequestListFileDatasource requestDatasource;
//    private StudentListFileDatasource studentDatasource;
//    private FacultyListFileDatasource facultyDatasource;
//    private DepartmentListFileDatasource departmentDatasource;
//
//    private RequestList requestList;
//    private StudentList studentList;
//    private FacultyList facultyList;
//    private DepartmentList departmentList;
//
//    private Request request;
//    private Student student;
//    private Faculty faculty;
//    private Department department;
//
//    @FXML private TableView<Request> requestsTableView;
//
//    @FXML TableColumn<Request, String> dateColumn;
//    @FXML TableColumn<Request, String> timeColumn;
//    @FXML TableColumn<Request, String> typeColumn;
//    @FXML TableColumn<Request, String> statusColumn;
//
//    @FXML private Label studentnameLabel;
//    @FXML private Label studentidLabel;
//    @FXML private Label studentfacultyLabel;
//    @FXML private Label studentdepartmentLabel;
//    @FXML private Label studentemailLabel;
//
//    @FXML
//    private void initialize() {
//        Image image = new Image(getClass().getResource("/images/ku-white-logo.png").toString());
//        KULogoView.setImage(image);
//
//        Image profile = new Image(getClass().getResource("/images/profile.png").toString());
//        circle.setFill(new ImagePattern(profile));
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
//        showTable(requestList);
//
//        student = (Student) FXRouter.getData();
//        showStudent(student);
//    }
//
//    private void showTable(RequestList requestList) {
//        dateColumn.setCellValueFactory(cellData -> {
//            LocalDateTime dateTime = cellData.getValue().getDate();
//            return new SimpleStringProperty(dateTime.toLocalDate().toString());
//        });
//
//        timeColumn.setCellValueFactory(cellData -> {
//            LocalDateTime dateTime = cellData.getValue().getDate();
//            return new SimpleStringProperty(dateTime.toLocalTime().toString());
//        });
//
//        typeColumn.setCellValueFactory(new PropertyValueFactory<>("type"));
//        statusColumn.setCellValueFactory(new PropertyValueFactory<>("status"));
//
//        requestsTableView.getItems().clear();
//
//        for(Request request: requestList.getRequests()) {
//            requestsTableView.getItems().add(request);
//        }
//    }
//
//    @FXML
//    public void onBackToAdviserPageButtonClick() {
//        try {
//            FXRouter.goTo("advisor-page");
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        }
//    }
//
//    public void showStudent(Student student) {
//        studentnameLabel.setText(student.getName());
//        studentidLabel.setText(student.getId());
//
//        Faculty faculty = facultyList.findFacultyByUuid(student.getFacultyUuid());
//        studentfacultyLabel.setText(faculty.getFacultyName());
//
//        Department department = departmentList.findDepartmentByUuid(student.getDepartmentUuid());
//        studentdepartmentLabel.setText(department.getDepartmentName());
//
//        studentemailLabel.setText(student.getEmail());
//    }
//}
