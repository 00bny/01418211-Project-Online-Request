package ku.cs.controllers.advisor;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;
import ku.cs.controllers.student.LeaveOfAbsenceRequestDetailController;
import ku.cs.models.*;
import ku.cs.services.*;

import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

public class ProtestStudyLeaveController {
    @FXML
    private Circle circle;

    @FXML
    private ImageView KULogoView;

    @FXML
    private Label nameLabel;

    @FXML
    private Label roleLabel;

    private AdvisorListFileDatasource advisorListDatasource;
    private StudentListFileDatasource studentDatasource;
    private FacultyListFileDatasource facultyDatasource;
    private DepartmentListFileDatasource departmentDatasource;
    private LeaveOfAbsenceRequestListFileDatasource leaveOfAbsenceRequestDatasource;

    private AdvisorList advisorList;
    private StudentList studentList;
    private FacultyList facultyList;
    private DepartmentList departmentList;
    private RequestList requestList;
    private LeaveOfAbsenceRequestList leaveOfAbsenceRequestList;

    private UUID userUuid;
    private UUID requestUuid;
    private UUID studentUuid;

    private Advisor advisor;
    private LeaveOfAbsenceRequest leaveOfAbsenceRequest;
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

    @FXML private Label studentLeaveReasonLabel;
    @FXML private Label studentLeaveNumLabel;
    @FXML private Label studentLeaveFirstSemesterLabel;
    @FXML private Label studentLeaveFirstYearLabel;
    @FXML private Label studentLeaveLastSemesterLabel;
    @FXML private Label studentLeaveLastYearLabel;
    @FXML private Label studentLeaveRegisterSemesterLabel;
    @FXML private Label studentLeaveRegisterYearLabel;

    @FXML private TableView<LeaveOfAbsenceRequestCourse> courseTableView;
    @FXML TableColumn<LeaveOfAbsenceRequestCourse, String> courseCodeColumn;
    @FXML TableColumn<LeaveOfAbsenceRequestCourse, String> lecturerColumn;

    @FXML private TextArea rejectTextArea;
    private CustomAlert errorAlert;

    @FXML
    private void initialize() {
        Image image = new Image(getClass().getResource("/images/ku-white-logo.png").toString());
        KULogoView.setImage(image);

        advisorListDatasource = new AdvisorListFileDatasource("data","role","advisor.csv");
        advisorList = advisorListDatasource.readData();

        studentDatasource = new StudentListFileDatasource("data","role","student.csv");
        studentList = studentDatasource.readData();

        facultyDatasource = new FacultyListFileDatasource("data", "faculty-and-department", "faculty.csv");
        facultyList = facultyDatasource.readData();

        departmentDatasource = new DepartmentListFileDatasource("data", "faculty-and-department", "department.csv");
        departmentList = departmentDatasource.readData();

        leaveOfAbsenceRequestDatasource = new LeaveOfAbsenceRequestListFileDatasource("data", "request", "leave-of-absence-request.csv");
        leaveOfAbsenceRequestList = leaveOfAbsenceRequestDatasource.readData();

        PassData passData = (PassData) FXRouter.getData();
        userUuid = passData.getUserUuid();

        if(passData.getData() instanceof UUID) {
            requestUuid = (UUID)passData.getData();
        }

        if(passData.getSecondData() instanceof UUID) {
            studentUuid = (UUID)passData.getSecondData();
        }

        advisor = advisorList.findAdvisorByUuid(userUuid);

        MenuUtil menuUtil = new MenuUtil(userUuid);
        menuUtil.setKULogo(KULogoView);
        menuUtil.setUserInfo(circle, nameLabel, roleLabel, advisor);
        menuUtil.createContextMenu(circle);

        requestList = new RequestList();
        requestList.readRequest();

        request = requestList.findRequestByUuid(requestUuid);
        showRequest(request);

        student = studentList.findStudentByUuid(studentUuid);
        showStudent(request);

        if(request instanceof LeaveOfAbsenceRequest) {
            leaveOfAbsenceRequest = (LeaveOfAbsenceRequest)request;
        }

        errorAlert = new CustomAlert(Alert.AlertType.ERROR);
    }

    @FXML
    public void onApproveProtestButtonClick() {
        LocalDateTime currentDateTime = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy'T'HH:mm:ss");
        String formattedDateTime = currentDateTime.format(formatter);

        leaveOfAbsenceRequestList.addNewLeaveOfAbsenceRequest(formattedDateTime, "อนุมัติโดยอาจารย์ที่ปรึกษา", "คำร้องส่งต่อให้หัวหน้าภาควิชา", leaveOfAbsenceRequest.getType(), leaveOfAbsenceRequest.getUuid(), leaveOfAbsenceRequest.getStudentUuid(), userUuid, null, leaveOfAbsenceRequest.getReason(), leaveOfAbsenceRequest.getNumSemester(), leaveOfAbsenceRequest.getFromSemester(), leaveOfAbsenceRequest.getFromYear(), leaveOfAbsenceRequest.getToSemester(), leaveOfAbsenceRequest.getToYear(), leaveOfAbsenceRequest.getPresentSemester(), leaveOfAbsenceRequest.getPresentYear(), leaveOfAbsenceRequest.getCourses());
        leaveOfAbsenceRequestDatasource.writeData(leaveOfAbsenceRequestList);

        try {
            FXRouter.goTo("protest-approve-page", new PassData(userUuid));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void onRejectProtestButtonClick() {
        String rejectReasonWithNewline = rejectTextArea.getText();
        String rejectReason = rejectReasonWithNewline.replace("\n", " ").replace("\r", " ");

        LocalDateTime currentDateTime = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy'T'HH:mm:ss");
        String formattedDateTime = currentDateTime.format(formatter);

        if (rejectReason.isEmpty()) {
            errorAlert.showAlert("Error", "กรุณากรอกเหตุผลที่ปฏิเสธก่อนปฏิเสธคำร้อง");
            return;
        }

        leaveOfAbsenceRequestList.addNewLeaveOfAbsenceRequest(formattedDateTime, "ปฏิเสธโดยอาจารย์ที่ปรึกษา", "คำร้องถูกปฏิเสธ", leaveOfAbsenceRequest.getType(), leaveOfAbsenceRequest.getUuid(), leaveOfAbsenceRequest.getStudentUuid(), userUuid, rejectReason, leaveOfAbsenceRequest.getReason(), leaveOfAbsenceRequest.getNumSemester(), leaveOfAbsenceRequest.getFromSemester(), leaveOfAbsenceRequest.getFromYear(), leaveOfAbsenceRequest.getToSemester(), leaveOfAbsenceRequest.getToYear(), leaveOfAbsenceRequest.getPresentSemester(), leaveOfAbsenceRequest.getPresentYear(), leaveOfAbsenceRequest.getCourses());
        leaveOfAbsenceRequestDatasource.writeData(leaveOfAbsenceRequestList);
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

    @FXML
    public void onRequestListButtonClick() {
        try {
            FXRouter.goTo("advisor-request-list", new PassData(userUuid));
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
        studentLeaveReasonLabel.setText(((LeaveOfAbsenceRequest)request).getReason());
        studentLeaveNumLabel.setText(((LeaveOfAbsenceRequest)request).getNumSemester());
        studentLeaveFirstSemesterLabel.setText(((LeaveOfAbsenceRequest)request).getFromSemester());
        studentLeaveFirstYearLabel.setText(((LeaveOfAbsenceRequest)request).getFromYear());
        studentLeaveLastSemesterLabel.setText(((LeaveOfAbsenceRequest)request).getToSemester());
        studentLeaveLastYearLabel.setText(((LeaveOfAbsenceRequest)request).getToYear());
        studentLeaveRegisterSemesterLabel.setText(((LeaveOfAbsenceRequest)request).getPresentSemester());
        studentLeaveRegisterYearLabel.setText(((LeaveOfAbsenceRequest)request).getPresentYear());

        showCourseTableView(request);
    }

    public void showStudent(Request request) {
        studentUuid = request.getStudentUuid();
        Student student = studentList.findStudentByUuid(studentUuid);

        studentnameLabel.setText(student.getName());
        studentidLabel.setText(student.getId());

        Faculty faculty = facultyList.findFacultyByUuid(student.getFacultyUuid());
        studentfacultyLabel.setText(faculty.getFacultyName());

        Department department = departmentList.findDepartmentByUuid(student.getDepartmentUuid());
        studentdepartmentLabel.setText(department.getDepartmentName());

        studentemailLabel.setText(student.getEmail());
    }

    public void showCourseTableView(Request request) {
        courseCodeColumn.setCellValueFactory(new PropertyValueFactory<>("courseCode"));
        lecturerColumn.setCellValueFactory(new PropertyValueFactory<>("lecturer"));

        courseTableView.getItems().clear();
        courseTableView.getItems().addAll(((LeaveOfAbsenceRequest)request).getCourses().getLeaveOfAbsenceRequestCourses());
    }
}
