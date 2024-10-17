package ku.cs.controllers.advisor;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.shape.Circle;
import ku.cs.models.*;
import ku.cs.services.*;

import java.io.IOException;
import java.util.UUID;

public class ProtestReplaceCertificateDetailController {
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
    private Label subTypeLabel;

    @FXML
    private Label reasonLabel;

    @FXML
    private Label secondStatusLabel;

    private UUID userUuid;

    private Student student;
    private Request request;
    private ReplaceCertificateRequest replaceCertificateRequest;

    private StudentList studentList;
    private RequestList requestList;
    private ReplaceCertificateRequestList replaceCertificateRequestList;

    private Datasource<StudentList> studentListDatasource;
    private Datasource<RequestList> requestListDatasource;
    private Datasource<ReplaceCertificateRequestList> replaceCertificateRequestListDatasource;

    @FXML
    public void initialize() {
        Image logoPicture = new Image(getClass().getResource("/images/ku-white-logo.png").toString());
        KULogoView.setImage(logoPicture);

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
        student = studentList.findStudentByUuid(userUuid);

        nameLabel.setText(student.getName());
        roleLabel.setText(student.getRole());

        String profilePicturePath = student.getProfile();
        CroppedImage croppedImageService = new CroppedImage();
        circle.setFill(croppedImageService.showImage(profilePicturePath));

        requestList = new RequestList();
        requestList.readRequest();

        request = requestList.findLatestRequestByUuid(requestUuid);
        replaceCertificateRequest = (ReplaceCertificateRequest) request;

        String[] parts = replaceCertificateRequest.getDate().split("T");
        dateLabel.setText(parts[0]);
        timeLabel.setText(parts[1]);
        statusLabel.setText(replaceCertificateRequest.getStatus());
        String[] type = replaceCertificateRequest.getType().split("T");
        subTypeLabel.setText(type[1]);
        reasonLabel.setText(replaceCertificateRequest.getReason());
        secondStatusLabel.setText(replaceCertificateRequest.getSecondStatus());
    }

    @FXML
    public void onSettingButtonClick() {
        try {
            FXRouter.goTo("setting",new PassData(userUuid));
        } catch (IOException e) {
            throw new RuntimeException(e);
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
        String pdfFilePath = "data/request-pdf/" + replaceCertificateRequest.getUuid().toString() + ".pdf";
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
}
