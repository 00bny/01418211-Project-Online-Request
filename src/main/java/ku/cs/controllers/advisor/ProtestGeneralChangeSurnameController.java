package ku.cs.controllers.advisor;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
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
import java.util.UUID;

public class ProtestGeneralChangeSurnameController {
    @FXML private Circle circle;
    @FXML private ImageView KULogoView;
    @FXML private Circle studentProfileCircle;
    @FXML private Label nameLabel;
    @FXML private Label roleLabel;

    private AdvisorListFileDatasource advisorListDatasource;
    private StudentListFileDatasource studentDatasource;
    private FacultyListFileDatasource facultyDatasource;
    private DepartmentListFileDatasource departmentDatasource;
    private ChangeSurnameRequestListFileDatasource changeSurnameRequestDatasource;

    private AdvisorList advisorList;
    private StudentList studentList;
    private FacultyList facultyList;
    private DepartmentList departmentList;
    private RequestList requestList;
    private ChangeSurnameRequestList changeSurnameRequestList;

    private UUID userUuid;
    private UUID requestUuid;
    private UUID studentUuid;

    private Advisor advisor;
    private Request request;
    private Student student;
    private ChangeSurnameRequest changeSurnameRequest;

    @FXML private Label studentnameLabel;
    @FXML private Label studentidLabel;
    @FXML private Label studentfacultyLabel;
    @FXML private Label studentdepartmentLabel;
    @FXML private Label studentemailLabel;

    @FXML private Label requestDateLabel;
    @FXML private Label requestTimeLabel;
    @FXML private Label requestStatusLabel;

    @FXML private Label generalOldChangeThaiSurnameLabel;
    @FXML private Label generalNewChangeThaiSurnameLabel;
    @FXML private Label generalOldChangeEngSurnameLabel;
    @FXML private Label generalNewChangeEngSurnameLabel;

    @FXML private TextArea rejectTextArea;
    private CustomAlert errorAlert;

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

        changeSurnameRequestDatasource = new ChangeSurnameRequestListFileDatasource("data", "request", "change-surname-request.csv");
        changeSurnameRequestList = changeSurnameRequestDatasource.readData();

        PassData passData = (PassData) FXRouter.getData();
        userUuid = passData.getUserUuid();

        if(passData.getData() instanceof UUID){
            requestUuid = (UUID)passData.getData();
        }else{
            requestUuid = new UUID(0L, 0L);;
        }

        advisor = advisorList.findAdvisorByUuid(userUuid);

        MenuUtil menuUtil = new MenuUtil(userUuid, requestUuid);
        menuUtil.setKULogo(KULogoView);
        menuUtil.setUserInfo(circle, nameLabel, roleLabel, advisor);
        menuUtil.createContextMenu(circle);

        requestList = new RequestList();
        requestList.readRequest();

        request = requestList.findRequestByUuid(requestUuid);
        showRequest(request);

        student = studentList.findStudentByUuid(studentUuid);
        showStudent(request);

        if(request instanceof ChangeSurnameRequest) {
            changeSurnameRequest = (ChangeSurnameRequest)request;
        }

        errorAlert = new CustomAlert(Alert.AlertType.ERROR);
    }

    @FXML
    public void onApproveProtestButtonClick() {
        LocalDateTime currentDateTime = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy'T'HH:mm:ss");
        String formattedDateTime = currentDateTime.format(formatter);

        changeSurnameRequestList.addNewChangeSurnameRequest(formattedDateTime, "อนุมัติโดยอาจารย์ที่ปรึกษา", "คำร้องส่งต่อให้หัวหน้าภาควิชา", changeSurnameRequest.getType(), changeSurnameRequest.getUuid(), changeSurnameRequest.getStudentUuid(), userUuid, null, changeSurnameRequest.getOldSurnameThai(), changeSurnameRequest.getNewSurnameThai(), changeSurnameRequest.getOldSurnameEng(), changeSurnameRequest.getNewSurnameEng());
        changeSurnameRequestDatasource.writeData(changeSurnameRequestList);

        try {
            FXRouter.goTo("protest-approve-page", new PassData(userUuid, changeSurnameRequest.getUuid()));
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

        changeSurnameRequestList.addNewChangeSurnameRequest(formattedDateTime, "ปฏิเสธโดยอาจารย์ที่ปรึกษา", "คำร้องถูกปฏิเสธ", changeSurnameRequest.getType(), changeSurnameRequest.getUuid(), changeSurnameRequest.getStudentUuid(), userUuid, rejectReason, changeSurnameRequest.getOldSurnameThai(), changeSurnameRequest.getNewSurnameThai(), changeSurnameRequest.getOldSurnameEng(), changeSurnameRequest.getNewSurnameEng());
        changeSurnameRequestDatasource.writeData(changeSurnameRequestList);

        try {
            FXRouter.goTo("protest-approve-page", new PassData(userUuid, changeSurnameRequest.getUuid()));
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
            FXRouter.goTo("setting", new PassData(userUuid));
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
        String dateTime = request.getDate();
        String[] parts = dateTime.split("T");

        if (parts.length == 2) {
            String date = parts[0];
            String time = parts[1];

            requestDateLabel.setText(date);
            requestTimeLabel.setText(time);
        } else {
            requestDateLabel.setText("Invalid date");
            requestTimeLabel.setText("Invalid time");
        }
        requestStatusLabel.setText(request.getStatus());

        generalOldChangeThaiSurnameLabel.setText(((ChangeSurnameRequest)request).getOldSurnameThai());
        generalNewChangeThaiSurnameLabel.setText(((ChangeSurnameRequest)request).getNewSurnameThai());
        generalOldChangeEngSurnameLabel.setText(((ChangeSurnameRequest)request).getOldSurnameEng());
        generalNewChangeEngSurnameLabel.setText(((ChangeSurnameRequest)request).getNewSurnameEng());
    }

    public void showStudent(Request request) {
        studentUuid = request.getStudentUuid();
        Student student = studentList.findStudentByUuid(studentUuid);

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
}
