package ku.cs.controllers.student;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;
import ku.cs.models.*;
import ku.cs.services.*;

import java.io.File;
import java.io.IOException;
import java.util.UUID;

public class ChangeSurnameRequestDetailPage {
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
    private Label oldSurnameThaiLabel;

    @FXML
    private Label newSurnameThaiLabel;

    @FXML
    private Label oldSurnameEngLabel;

    @FXML
    private Label newSurnameEngLabel;

    @FXML
    private Label secondStatusLabel;

    private UUID userUuid;

    private Student student;
    private Request request;
    private ChangeSurnameRequest changeSurnameRequest;

    private StudentList studentList;
    private RequestList requestList;
    private ChangeSurnameRequestList changeSurnameRequestList;

    private Datasource<StudentList> studentListDatasource;
    private Datasource<RequestList> requestListDatasource;
    private Datasource<ChangeSurnameRequestList> changeSurnameRequestListDatasource;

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
        changeSurnameRequest = (ChangeSurnameRequest) request;

        changeSurnameRequestListDatasource = new ChangeSurnameRequestListFileDatasource("data","request","change-surname-request.csv");
        changeSurnameRequestList = changeSurnameRequestListDatasource.readData();

        String[] parts = changeSurnameRequest.getDate().split("T");
        dateLabel.setText(parts[0]);
        timeLabel.setText(parts[1]);
        statusLabel.setText(changeSurnameRequest.getStatus());
        String[] type = changeSurnameRequest.getType().split("T");
        subTypeLabel.setText(type[1]);
        oldSurnameThaiLabel.setText(changeSurnameRequest.getOldSurnameThai());
        newSurnameThaiLabel.setText(changeSurnameRequest.getNewSurnameThai());
        oldSurnameEngLabel.setText(changeSurnameRequest.getOldSurnameEng());
        newSurnameEngLabel.setText(changeSurnameRequest.getNewSurnameEng());
        secondStatusLabel.setText(changeSurnameRequest.getSecondStatus());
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
        String pdfFilePath = "data/request-pdf/" + changeSurnameRequest.getUuid().toString() + ".pdf";
        try {
            PdfReader pdfReader = new PdfReader();
            pdfReader.showPdf(pdfFilePath, 600, 800);
        }catch(IOException e) {
            throw new RuntimeException(e);
        }

    }
}
