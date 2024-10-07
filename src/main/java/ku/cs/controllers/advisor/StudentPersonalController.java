//package ku.cs.controllers.advisor;
//
//import javafx.beans.property.SimpleStringProperty;
//import javafx.beans.value.ChangeListener;
//import javafx.beans.value.ObservableValue;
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
//import java.util.ArrayList;
//import java.util.UUID;
//
//public class StudentPersonalController {
//    @FXML
//    private ImageView KULogoView;
//    @FXML
//    private Circle circle;
//
//    private RequestListFileDatasource requestDatasource;
//    private StudentListFileDatasource studentDatasource;
//    private FacultyListFileDatasource facultyDatasource;
//    private DepartmentListFileDatasource departmentDatasource;
//    private AdvisorListFileDatasource advisorDatasource;
//
//    private RequestList requestList;
//    private StudentList studentList;
//    private FacultyList facultyList;
//    private DepartmentList departmentList;
//    private AdvisorList advisorList;
//
//    private Request request;
//    private Student student;
//    private Faculty faculty;
//    private Department department;
//    private Advisor advisor;
//
//    @FXML private TableView<Request> requestsTableView;
//
//    @FXML TableColumn<Request, String> dateColumn;
//    @FXML TableColumn<Request, String> timeColumn;
//    @FXML TableColumn<Request, String> statusColumn;
//    @FXML TableColumn<Request, String> typeColumn;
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
//        advisorDatasource = new AdvisorListFileDatasource("data", "role", "advisor.csv");
//        advisorList = advisorDatasource.readData();
//
//        showTable(requestList);
//
//        UUID studentUuid = (UUID) FXRouter.getData();
//        student = studentList.findStudentByUuid(studentUuid);
//        showStudent(student);
//
//
//        requestsTableView.getSelectionModel().selectedItemProperty().addListener(new ChangeListener<Request>() {
//            @Override
//            public void changed(ObservableValue observable, Request oldValue, Request selectedRequest) {
//                if (selectedRequest != null) {
//                    try {
//                        FXRouter.goTo("protest-resign-page", new Object[]{selectedRequest.getUuid(), student.getUuid()});
//                    } catch (IOException e) {
//                        throw new RuntimeException(e);
//                    }
//                }
//            }
//        });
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
//    @FXML
//    public void onSettingButtonClick() {
//        try {
//            FXRouter.goTo("setting");
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        }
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
//        statusColumn.setCellValueFactory(new PropertyValueFactory<>("status"));
//        typeColumn.setCellValueFactory(new PropertyValueFactory<>("type"));
//
//        requestsTableView.getItems().clear();
//
//        for(Request request: requestList.getRequests()) {
//                requestsTableView.getItems().add(request);
//            }
//        }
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
//
