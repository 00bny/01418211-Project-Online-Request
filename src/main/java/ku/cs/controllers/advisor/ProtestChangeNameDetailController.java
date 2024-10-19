package ku.cs.controllers.advisor;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.shape.Circle;
import ku.cs.models.*;
import ku.cs.services.*;

import java.io.IOException;
import java.util.UUID;

public class ProtestChangeNameDetailController {
    @FXML private Circle circle;
    @FXML private ImageView KULogoView;
    @FXML private Label nameLabel;
    @FXML private Label roleLabel;
    @FXML private Button pdfButton;

    @FXML private Label dateLabel;
    @FXML private Label timeLabel;
    @FXML private Label statusLabel;
    @FXML private Label subTypeLabel;
    @FXML private Label oldNameThaiLabel;
    @FXML private Label newNameThaiLabel;
    @FXML private Label oldNameEngLabel;
    @FXML private Label newNameEngLabel;
    @FXML private Label secondStatusLabel;

    @FXML
    private Label rejectionReasonLabel;

    @FXML
    private Label rejectionLabel;

    private UUID userUuid;

    private Advisor advisor;
    private Request request;
    private ChangeNameRequest changeNameRequest;

    private AdvisorList advisorList;
    private RequestList requestList;
    private ChangeNameRequestList changeNameRequestList;

    private Datasource<AdvisorList> advisorListDatasource;
    private Datasource<RequestList> requestListDatasource;
    private Datasource<ChangeNameRequestList> changeNameRequestListDatasource;

    private Student student;
    private Datasource<StudentList> studentListDatasource;
    private StudentList studentList;

    @FXML
    public void initialize() {
        advisorListDatasource = new AdvisorListFileDatasource("data","role","advisor.csv");
        advisorList = advisorListDatasource.readData();

        PassData passData = (PassData) FXRouter.getData();
        userUuid = passData.getUserUuid();
        UUID requestUuid;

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

        request = requestList.findLatestRequestByUuid(requestUuid);
        changeNameRequest = (ChangeNameRequest) request;

        changeNameRequestListDatasource = new ChangeNameRequestListFileDatasource("data","request","change-name-request.csv");
        changeNameRequestList = changeNameRequestListDatasource.readData();

        pdfButton.setVisible(false);
        rejectionReasonLabel.setVisible(false);
        rejectionLabel.setVisible(false);
        if(!changeNameRequest.getStatus().equals("ใบคำร้องใหม่") && !changeNameRequest.getSecondStatus().equals("คำร้องถูกปฏิเสธ")){
            pdfButton.setVisible(true);
        }

        if(changeNameRequest.getSecondStatus().equals("คำร้องถูกปฏิเสธ")){
            rejectionLabel.setVisible(true);
            rejectionReasonLabel.setVisible(true);
            rejectionReasonLabel.setText(changeNameRequest.getRejectionReason());
        }

        String[] parts = changeNameRequest.getDate().split("T");
        dateLabel.setText(parts[0]);
        timeLabel.setText(parts[1]);
        statusLabel.setText(changeNameRequest.getStatus());
        String[] type = changeNameRequest.getType().split("T");
        subTypeLabel.setText(type[1]);
        oldNameThaiLabel.setText(changeNameRequest.getOldNameThai());
        newNameThaiLabel.setText(changeNameRequest.getNewNameThai());
        oldNameEngLabel.setText(changeNameRequest.getOldNameEng());
        newNameEngLabel.setText(changeNameRequest.getNewNameEng());
        secondStatusLabel.setText(changeNameRequest.getSecondStatus());

        studentListDatasource = new StudentListFileDatasource("data","role","student.csv");
        studentList = studentListDatasource.readData();

        UUID studentUuid = changeNameRequest.getStudentUuid();
        for (Student st: studentList.getStudents()) {
            if (st.getUuid().equals(studentUuid)) {
                student = st;
            }
        }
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

    @FXML
    public void onPdfButtonClick() {
        String pdfFilePath = "data/request-pdf/" + changeNameRequest.getUuid().toString() + ".pdf";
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
            FXRouter.goTo("student-personal", new PassData(userUuid, student.getUuid()));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
