package ku.cs.controllers.student;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;
import ku.cs.models.*;
import ku.cs.services.*;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.UUID;

public class CreateRequestController {
    @FXML
    private Circle circle;

    @FXML
    private ImageView KULogoView;

    @FXML
    private Label nameLabel;

    @FXML
    private Label roleLabel;

    private Student student;
;

    private StudentList studentList;
    private RequestList requestList;
    private ResignRequestList resignRequestList;
    private OtherRequestList otherRequestList;

    private Datasource<StudentList> studentListDatasource;
    private Datasource<ResignRequestList> resignRequestListDatasource;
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

        resignRequestListDatasource = new ResignRequestListDatasource("data","request","resignation-request.csv");
        resignRequestList = resignRequestListDatasource.readData();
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
    public void onAddReplaceCertificateRequestButtonClick() {
        try {
            FXRouter.goTo("replace-certificate-request");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void onAddChangeNameRequestButtonClick() {
        try {
            FXRouter.goTo("change-name-request");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void onAddChangeSurnameRequestButtonClick() {
        try {
            FXRouter.goTo("change-surname-request");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void onAddOtherRequestButtonClick() {
        try {
            if (student == null) {
                throw new IllegalStateException("Student cannot be null");
            }

            if (requestList == null) {
                throw new IllegalStateException("Request list cannot be null");
            }

            UUID newRequestUuid = UUID.randomUUID();
            resignRequestList.addNewResignRequestList(LocalDateTime.now(), "ใบคำร้องใหม่", "คำร้องขอลาออก", newRequestUuid, student.getUuid(), student.getAdvisorUuid(), "-");

            for(Request request: requestList.getRequests()) {
                if(request.getType().equals("คำร้องขอลาออก")) {

                    resignRequestListDatasource.writeData(resignRequestList);
                }
            }
            FXRouter.goTo("resign-request", newRequestUuid);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load the resign request screen", e);
        } catch (IllegalStateException e) {
            System.err.println("Error occurred: " + e.getMessage());
        }
    }

    @FXML
    public void onAddLeaveOfAbsenceButtonClick() {
        try {
            FXRouter.goTo("leave-of-absence-request");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void onAddResignButtonClick() {
        try {
            if (student == null) {
                throw new IllegalStateException("Student cannot be null");
            }

            if (requestList == null) {
                throw new IllegalStateException("Request list cannot be null");
            }

            UUID newRequestUuid = UUID.randomUUID();
            resignRequestList.addNewResignRequestList(LocalDateTime.now(), "ใบคำร้องใหม่", "คำร้องขอลาออก", newRequestUuid, student.getUuid(), student.getAdvisorUuid(), "-");

            for(Request request: requestList.getRequests()) {
                if(request.getType().equals("คำร้องขอลาออก")) {

                    resignRequestListDatasource.writeData(resignRequestList);
                }
            }
            FXRouter.goTo("resign-request", newRequestUuid);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load the resign request screen", e);
        } catch (IllegalStateException e) {
            System.err.println("Error occurred: " + e.getMessage());
        }
    }



}
