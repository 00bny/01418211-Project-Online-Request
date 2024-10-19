package ku.cs.controllers.advisor;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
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
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

public class StudentPersonalController {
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
    private StudentList studentList;
    private FacultyList facultyList;
    private DepartmentList departmentList;
    private RequestList requestList;

    private UUID userUuid;
    private UUID studentUuid;

    private Advisor advisor;
    private Student student;

    @FXML private Label studentnameLabel;
    @FXML private Label studentidLabel;
    @FXML private Label studentfacultyLabel;
    @FXML private Label studentdepartmentLabel;
    @FXML private Label studentemailLabel;

    @FXML private TableView<Request> requestsTableView;

    @FXML TableColumn<Request, String> dateColumn;
    @FXML TableColumn<Request, String> timeColumn;
    @FXML TableColumn<Request, String> statusColumn;
    @FXML TableColumn<Request, String> typeColumn;

    @FXML private Button allButton;
    @FXML private Button approvedButton;
    @FXML private Button pendingButton;
    @FXML private Button rejectedButton;

    @FXML
    private void initialize() {
        advisorListDatasource = new AdvisorListFileDatasource("data","role","advisor.csv");
        advisorList = advisorListDatasource.readData();

        studentDatasource = new StudentListFileDatasource("data", "role", "student.csv");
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

        Object routerData = passData.getData();
        if (routerData instanceof UUID) {
            studentUuid = (UUID) routerData;
            student = studentList.findStudentByUuid(studentUuid);
            if (student != null) {
                showStudent(student);
            }
        }

        requestList = readRequest();
        requestList.sort(new RequestDateComparator());

        showTable(requestList);

        requestsTableView.getSelectionModel().selectedItemProperty().addListener(new ChangeListener<Request>() {
            @Override
            public void changed(ObservableValue<? extends Request> observable, Request oldValue, Request newValue) {
                if (newValue != null) {
                    try {
                        String requestType = newValue.getType();
                        if (requestType.equals("คำร้องทั่วไปTใบแทนปริญญาบัตร"))
                            FXRouter.goTo("protest-replace-certificate-detail", new PassData(userUuid,newValue.getUuid()));
                        else if (requestType.equals("คำร้องทั่วไปTเปลี่ยนชื่อตัว"))
                            FXRouter.goTo("protest-change-name-detail", new PassData(userUuid,newValue.getUuid()));
                        else if (requestType.equals("คำร้องทั่วไปTเปลี่ยนชื่อสกุล"))
                            FXRouter.goTo("protest-change-surname-detail", new PassData(userUuid,newValue.getUuid()));
                        else if (requestType.equals("คำร้องทั่วไปTอื่นๆ"))
                            FXRouter.goTo("protest-other-detail", new PassData(userUuid,newValue.getUuid()));
                        else if (requestType.equals("คำร้องขอลาพักการศึกษา"))
                            FXRouter.goTo("protest-leave-of-absence-detail", new PassData(userUuid,newValue.getUuid()));
                        else if (requestType.equals("คำร้องขอลาออก"))
                            FXRouter.goTo("protest-resign-page-detail", new PassData(userUuid,newValue.getUuid()));
                    } catch (IOException e) {
                        e.printStackTrace(); // ใช้การพิมพ์ข้อผิดพลาดเพื่อการดีบัก
                    }
                }
            }
        });
    }

    public RequestList readRequest() {
        RequestList requests = new RequestList();
        requests.readRequest();  // เรียกใช้ฟังก์ชันที่อ่านคำร้องทุกประเภท
        return requests;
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
        if (faculty != null) {
            studentfacultyLabel.setText(faculty.getFacultyName());
        } else {
            studentfacultyLabel.setText("Faculty not found");
        }

        Department department = departmentList.findDepartmentByUuid(student.getDepartmentUuid());
        if (department != null) {
            studentdepartmentLabel.setText(department.getDepartmentName());
        } else {
            studentdepartmentLabel.setText("Department not found");
        }

        studentemailLabel.setText(student.getEmail());
    }

    @FXML
    public void showTable(RequestList requestList) {
        // Date and time column configurations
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
        for (Student student : studentList.getStudents()) {
            if (student.getAdvisorUuid().equals(userUuid)) {
                for (Request req : requestList.getRequests()) {
                    if (req.getStudentUuid().equals(student.getUuid()) &&
                            req.getDate().equals(requestList.getRequestLatestDate(req.getUuid()).getDate())) {
                        observableRequests.add(req);
                    }
                }
            }
        }

        FilteredList<Request> filteredRequests = new FilteredList<>(observableRequests, p -> true);

        allButton.setOnAction(event -> {
            filteredRequests.setPredicate(request -> true);
        });

        approvedButton.setOnAction(event -> {
            filteredRequests.setPredicate(request -> request.getSecondStatus().equals("คำร้องส่งต่อให้หัวหน้าภาควิชา"));
        });

        pendingButton.setOnAction(event -> {
            filteredRequests.setPredicate(request -> !request.getSecondStatus().equals("คำร้องส่งต่อให้หัวหน้าภาควิชา")
                    && !request.getSecondStatus().equals("คำร้องถูกปฏิเสธ"));
        });

        rejectedButton.setOnAction(event -> {
            filteredRequests.setPredicate(request -> request.getSecondStatus().equals("คำร้องถูกปฏิเสธ"));
        });

        requestsTableView.setItems(filteredRequests);
    }

}