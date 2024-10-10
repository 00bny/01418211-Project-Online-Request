package ku.cs.controllers.student;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;
import ku.cs.models.*;
import ku.cs.services.Datasource;
import ku.cs.services.FXRouter;
import ku.cs.services.ResignRequestListDatasource;
import ku.cs.services.StudentListFileDatasource;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.UUID;

public class ResignRequestDetailController {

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
    private Label reasonLabel;

    @FXML
    private Label secondStatusLabel;

    private Student student;
    private Request request;
    private ResignRequest resignRequest;

    private StudentList studentList;
    private RequestList requestList;
    private ResignRequestList resignRequestList;

    private Datasource<StudentList> studentListDatasource;
    private Datasource<RequestList> requestListDatasource;
    private Datasource<ResignRequestList> resignRequestListDatasource;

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

        String profilePicturePath = student.getProfile();
        File profilePictureFile = new File(profilePicturePath);
        Image userPicture = new Image(profilePictureFile.toURI().toString());
        circle.setFill(new ImagePattern(userPicture));

        requestList = new RequestList();
        requestList.readRequest();

        UUID requestUuid = (UUID) FXRouter.getData();
        request = requestList.findLatestRequestByUuid(requestUuid);
        resignRequest = (ResignRequest) request;

        resignRequestListDatasource = new ResignRequestListDatasource("data","request","resignation-request.csv");
        resignRequestList = resignRequestListDatasource.readData();

        String[] parts = resignRequest.getDate().split("T");
        dateLabel.setText(parts[0]);
        timeLabel.setText(parts[1]);
        statusLabel.setText(resignRequest.getStatus());
        reasonLabel.setText(resignRequest.getReason());
        secondStatusLabel.setText(resignRequest.getSecondStatus());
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
    public void onCreateRequestButtonClick() {
        try {
            FXRouter.goTo("create-request");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void onBackButtonClick() {
        try {
            FXRouter.goTo("track-request");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }


}
