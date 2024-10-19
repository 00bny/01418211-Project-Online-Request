package ku.cs.controllers.advisor;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;
import ku.cs.models.*;
import ku.cs.services.*;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.UUID;

public class ProtestApproveController {
    @FXML private ImageView KULogoView;
    @FXML private Circle circle;
    @FXML private Circle studentProfileCircle;
    @FXML private Label nameLabel;
    @FXML private Label roleLabel;

    private AdvisorListFileDatasource advisorListDatasource;
    private StudentListFileDatasource studentDatasource;
    private FacultyListFileDatasource facultyDatasource;
    private DepartmentListFileDatasource departmentDatasource;

    private AdvisorList advisorList;
    private RequestList requestList;
    private StudentList studentList;
    private FacultyList facultyList;
    private DepartmentList departmentList;

    private Advisor advisor;
    private Request request;
    private Student student;
    private UUID requestUuid;

    @FXML private TableView<Request> requestsTableView;

    @FXML TableColumn<Request, String> dateColumn;
    @FXML TableColumn<Request, String> timeColumn;
    @FXML TableColumn<Request, String> typeColumn;
    @FXML TableColumn<Request, String> statusColumn;

    @FXML private Label studentnameLabel;
    @FXML private Label studentidLabel;
    @FXML private Label studentfacultyLabel;
    @FXML private Label studentdepartmentLabel;
    @FXML private Label studentemailLabel;

    @FXML private UUID userUuid;

    @FXML
    private void initialize() {
        advisorListDatasource = new AdvisorListFileDatasource("data","role","advisor.csv");
        advisorList = advisorListDatasource.readData();

        studentDatasource = new StudentListFileDatasource("data","role","student.csv");
        studentList = studentDatasource.readData();

        facultyDatasource = new FacultyListFileDatasource("data", "faculty-and-department", "faculty.csv");
        facultyList = facultyDatasource.readData();

        departmentDatasource = new DepartmentListFileDatasource("data", "faculty-and-department", "department.csv");
        departmentList = departmentDatasource.readData();

        PassData passData = (PassData) FXRouter.getData();
        userUuid = passData.getUserUuid();

        advisor = advisorList.findAdvisorByUuid(userUuid);

        MenuUtil menuUtil = new MenuUtil(userUuid);
        menuUtil.setKULogo(KULogoView);
        menuUtil.setUserInfo(circle, nameLabel, roleLabel, advisor);
        menuUtil.createContextMenu(circle);

        requestList = new RequestList();
        requestList.readRequest();

        if(passData.getData() instanceof UUID){
            requestUuid = (UUID)passData.getData();
        }else{
            requestUuid = new UUID(0L, 0L);;
        }

        request = requestList.findRequestByUuid(requestUuid);

        UUID studentUuid = request.getStudentUuid();
        student = studentList.findStudentByUuid(studentUuid);

        showStudent(student);

        advisor = advisorList.findAdvisorByUuid(userUuid);

        requestList.sort(new RequestDateComparator());

        showTable(requestList);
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
    public void onRequestListButtonClick() {
        try {
            FXRouter.goTo("advisor-request-list", new PassData(userUuid));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void showStudent(Student student) {
        studentnameLabel.setText(student.getName());
        studentidLabel.setText(student.getId());

        String studentProfilePath;
        if (student.getProfile() == null || student.getProfile().equals("null")) {
            studentProfilePath = "data/image/profile.png";
        } else {
            studentProfilePath = student.getProfile();
        }

        File profilePictureFile = new File(studentProfilePath);
        Image userPicture = new Image(profilePictureFile.toURI().toString());
        studentProfileCircle.setFill(new ImagePattern(userPicture));

        Faculty faculty = facultyList.findFacultyByUuid(student.getFacultyUuid());
        studentfacultyLabel.setText(faculty.getFacultyName());

        Department department = departmentList.findDepartmentByUuid(student.getDepartmentUuid());
        studentdepartmentLabel.setText(department.getDepartmentName());

        studentemailLabel.setText(student.getEmail());
    }

    public void showTable(RequestList requestList) {
        dateColumn.setCellValueFactory(cellData -> {
            String dateTime = cellData.getValue().getDate();
            String[] parts = dateTime.split("T");
            return new SimpleStringProperty(parts[0]);
        });

        timeColumn.setCellValueFactory(cellData -> {
            String dateTime = cellData.getValue().getDate();
            String[] parts = dateTime.split("T");
            return new SimpleStringProperty(parts[1]);
        });

        statusColumn.setCellValueFactory(new PropertyValueFactory<>("status"));

        typeColumn.setCellValueFactory(cellData -> {
            String type = cellData.getValue().getType();
            String mainType = type.split("T")[0];
            return new SimpleStringProperty(mainType);
        });

        ObservableList<Request> observableRequests = FXCollections.observableArrayList();
        for (Request req : requestList.getRequests()) {
            if (req.getStudentUuid().equals(student.getUuid()) && req.getDate().equals(requestList.getRequestLatestDate(req.getUuid()).getDate())) { // ตรวจสอบ UUID ของนักเรียน
                observableRequests.add(req);
            }
        }
        requestsTableView.setItems(observableRequests);
    }
}
