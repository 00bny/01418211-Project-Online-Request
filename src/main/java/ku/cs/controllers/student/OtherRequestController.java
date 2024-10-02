package ku.cs.controllers.student;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;
import ku.cs.models.*;
import ku.cs.services.*;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.UUID;

public class OtherRequestController {

    @FXML
    private Circle circle;

    @FXML
    private ImageView KULogoView;

    @FXML
    private Label nameLabel;

    @FXML
    private Label roleLabel;

    @FXML
    private TextArea reasonTextArea;

    private Student student;
    private Request request;
    private OtherRequest otherRequest;

    private StudentList studentList;
    private RequestList requestList;
    private OtherRequestList otherRequestList;

    private Datasource<StudentList> studentListDatasource;
    private Datasource<RequestList> requestListDatasource;
    private Datasource<OtherRequestList> otherRequestListDatasource;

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
        otherRequest = (OtherRequest) request;

        otherRequestListDatasource = new OtherRequestListFileDatasource("data","request","other-request.csv");
        otherRequestList = otherRequestListDatasource.readData();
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
        String reason = reasonTextArea.getText();
        otherRequestList.addNewOtherRequestList(LocalDateTime.now(), "คำร้องส่งต่อให้อาจารย์ที่ปรึกษา", otherRequest.getType(), otherRequest.getUuid(), otherRequest.getStudentUuid(), otherRequest.getApproverUuid(), null, reason);
        otherRequestListDatasource.writeData(otherRequestList);
        try {
            FXRouter.goTo("track-request");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
