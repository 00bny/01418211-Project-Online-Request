package ku.cs.controllers.advisor;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.shape.Circle;
import ku.cs.models.*;
import ku.cs.services.*;

import java.io.IOException;
import java.util.ArrayList;
import java.util.UUID;

public class ProtestLeaveOfAbsenceRequestDetailController {
    @FXML
    private Circle circle;

    @FXML
    private ImageView KULogoView;

    @FXML
    private Label nameLabel;

    @FXML
    private Label roleLabel;

    @FXML
    private Label dateLabel;

    @FXML
    private Label timeLabel;

    @FXML
    private Label statusLabel;

    @FXML
    private Label secondStatusLabel;

    @FXML
    private Label reasonLabel;

    @FXML
    private Label numSemesterLabel;

    @FXML
    private Label fromSemesterLabel;

    @FXML
    private Label fromYearLabel;

    @FXML
    private Label toSemesterLabel;

    @FXML
    private Label toYearLabel;

    @FXML
    private Label presentSemesterLabel;

    @FXML
    private Label presentYearLabel;

    @FXML
    private TableView<LeaveOfAbsenceRequestCourse> courseTableView;

    @FXML
    private TableColumn<LeaveOfAbsenceRequestCourse, String> courseCodeColumn;

    @FXML
    private TableColumn<LeaveOfAbsenceRequestCourse, String> lecturerColumn;

    private UUID userUuid;

    private Advisor advisor;
    private Student student;
    private Request request;
    private LeaveOfAbsenceRequest LeaveOfAbsenceRequest;

    private AdvisorList advisorList;
    private StudentList studentList;
    private RequestList requestList;
    private LeaveOfAbsenceRequestList leaveOfAbsenceRequestList;

    private AdvisorListFileDatasource advisorListDatasource;
    private StudentListFileDatasource studentListDatasource;
    private LeaveOfAbsenceRequestListFileDatasource leaveOfAbsenceRequestListDatasource;

    @FXML
    public void initialize() {
        Image image = new Image(getClass().getResource("/images/ku-white-logo.png").toString());
        KULogoView.setImage(image);

        advisorListDatasource = new AdvisorListFileDatasource("data","role","advisor.csv");
        advisorList = advisorListDatasource.readData();

        studentListDatasource = new StudentListFileDatasource("data","role","student.csv");
        studentList = studentListDatasource.readData();

        PassData passData = (PassData) FXRouter.getData();
        userUuid = passData.getUserUuid();
        UUID requestUuid;

        if(passData.getData() instanceof UUID){
            requestUuid = (UUID)passData.getData();
        }else{
            requestUuid = new UUID(0L, 0L);;
        }

        advisor = advisorList.findAdvisorByUuid(userUuid);

        MenuUtil menuUtil = new MenuUtil(userUuid);
        menuUtil.setKULogo(KULogoView);
        menuUtil.setUserInfo(circle, nameLabel, roleLabel, student);
        menuUtil.createContextMenu(circle);

        requestList = new RequestList();
        requestList.readRequest();

        request = requestList.findLatestRequestByUuid(requestUuid);
        LeaveOfAbsenceRequest = (LeaveOfAbsenceRequest) request;

        leaveOfAbsenceRequestListDatasource = new LeaveOfAbsenceRequestListFileDatasource("data","request","leave-of-absence-request.csv");
        leaveOfAbsenceRequestList = leaveOfAbsenceRequestListDatasource.readData();

        String[] parts = LeaveOfAbsenceRequest.getDate().split("T");
        dateLabel.setText(parts[0]);
        timeLabel.setText(parts[1]);
        statusLabel.setText(LeaveOfAbsenceRequest.getStatus());
        secondStatusLabel.setText(LeaveOfAbsenceRequest.getSecondStatus());
        reasonLabel.setText(LeaveOfAbsenceRequest.getReason());
        numSemesterLabel.setText(LeaveOfAbsenceRequest.getNumSemester());
        fromSemesterLabel.setText(LeaveOfAbsenceRequest.getFromSemester());
        fromYearLabel.setText(LeaveOfAbsenceRequest.getFromYear());
        toSemesterLabel.setText(LeaveOfAbsenceRequest.getToSemester());
        toYearLabel.setText(LeaveOfAbsenceRequest.getToYear());
        presentSemesterLabel.setText(LeaveOfAbsenceRequest.getPresentSemester());
        presentYearLabel.setText(LeaveOfAbsenceRequest.getPresentYear());
        showTable();

    }

    @FXML
    public void onCreateRequestButtonClick() {
        try {
            FXRouter.goTo("create-request",new PassData(userUuid));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void onBackButtonClick() {
        try {
            FXRouter.goTo("track-request",new PassData(userUuid));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private void showTable() {
        courseCodeColumn.setCellValueFactory(new PropertyValueFactory<>("courseCode"));
        lecturerColumn.setCellValueFactory(new PropertyValueFactory<>("lecturer"));

        courseTableView.getItems().clear();
        courseTableView.getItems().addAll(LeaveOfAbsenceRequest.getCourses().getLeaveOfAbsenceRequestCourses());

    }

    @FXML
    public void onPdfButtonClick() {
        String pdfFilePath = "data/request-pdf/" + LeaveOfAbsenceRequest.getUuid().toString() + ".pdf";
        try {
            PdfReader pdfReader = new PdfReader();
            pdfReader.showPdf(pdfFilePath, 600, 800);
        }catch(IOException e) {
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

    @FXML
    public void onBackToAdviserPageButtonClick() {
        try {
            FXRouter.goTo("advisor-page");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void onSeeStudentPersonalButtonClick() {
        try {
            FXRouter.goTo("student-personal", new PassData(userUuid));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void onSettingButtonClick() {
        try {
            FXRouter.goTo("setting",new PassData(userUuid));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

}
