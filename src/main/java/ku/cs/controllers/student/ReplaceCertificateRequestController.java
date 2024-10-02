package ku.cs.controllers.student;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;
import ku.cs.models.*;
import ku.cs.services.*;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.UUID;

public class ReplaceCertificateRequestController {

    @FXML
    private Circle circle;

    @FXML
    private ImageView KULogoView;

    @FXML
    private Label nameLabel;

    @FXML
    private Label roleLabel;

    @FXML
    private RadioButton lostButton;

    @FXML
    private RadioButton damageButton;

    private ToggleGroup group = new ToggleGroup();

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

        UUID uuid = FXRouter.getCurrentUserUuid();
        student = studentList.findStudentByUuid(uuid);

        nameLabel.setText(student.getName());
        roleLabel.setText(student.getRole());

        Image userPicture = new Image(getClass().getResource(student.getProfile()).toString());
        circle.setFill(new ImagePattern(userPicture));

        requestList = new RequestList();
        requestList.readRequest();

        UUID requestUuid = (UUID) FXRouter.getData();
        request = requestList.findRequestByUuid(requestUuid);
        replaceCertificateRequest = (ReplaceCertificateRequest)request;

        replaceCertificateRequestListDatasource = new ReplaceCertificateRequestListFileDatasource("data","request","replace-certificate-request.csv");
        replaceCertificateRequestList = replaceCertificateRequestListDatasource.readData();

        lostButton.setToggleGroup(group);
        damageButton.setToggleGroup(group);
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
    public void onTrackRequestButtonClick() {
        try {
            FXRouter.goTo("track-request");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void onBackButtonClick() {
        try {
            FXRouter.goTo("create-request");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void onSubmitButtonClick() {
        RadioButton selectedRadioButton = (RadioButton) group.getSelectedToggle();

        if (selectedRadioButton != null) {
            String selectedText = selectedRadioButton.getText();
            replaceCertificateRequestList.addNewReplaceCertificateRequestList(LocalDateTime.now(), "คำร้องส่งต่อให้อาจารย์ที่ปรึกษา", replaceCertificateRequest.getType(), replaceCertificateRequest.getUuid(), replaceCertificateRequest.getStudentUuid(), replaceCertificateRequest.getApproverUuid(), null, selectedText);
            replaceCertificateRequestListDatasource.writeData(replaceCertificateRequestList);
            try {
                FXRouter.goTo("track-request");
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        } else {
            System.out.println("No option selected.");
        }
    }

}
