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
    private ResignRequestList resignRequestList;
    private OtherRequestList otherRequestList;
    private ReplaceCertificateRequestList replaceCertificateRequestList;
    private ChangeNameRequestList changeNameRequestList;
    private ChangeSurnameRequestList changeSurnameRequestList;

    private Datasource<StudentList> studentListDatasource;
    private Datasource<ResignRequestList> resignRequestListDatasource;
    private Datasource<OtherRequestList> otherRequestListDatasource;
    private Datasource<ReplaceCertificateRequestList> replaceCertificateRequestListDatasource;
    private Datasource<ChangeNameRequestList> changeNameRequestListDatasource;
    private Datasource<ChangeSurnameRequestList> changeSurnameRequestListDatasource;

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

        resignRequestListDatasource = new ResignRequestListDatasource("data","request","resignation-request.csv");
        resignRequestList = resignRequestListDatasource.readData();

        otherRequestListDatasource = new OtherRequestListFileDatasource("data","request","other-request.csv");
        otherRequestList = otherRequestListDatasource.readData();

        otherRequestListDatasource = new OtherRequestListFileDatasource("data","request","other-request.csv");
        otherRequestList = otherRequestListDatasource.readData();

        replaceCertificateRequestListDatasource = new ReplaceCertificateRequestListFileDatasource("data","request","replace-certificate-request.csv");
        replaceCertificateRequestList = replaceCertificateRequestListDatasource.readData();

        changeNameRequestListDatasource = new ChangeNameRequestListFileDatasource("data","request","change-name-request.csv");
        changeNameRequestList = changeNameRequestListDatasource.readData();

        changeSurnameRequestListDatasource = new ChangeSurnameRequestListFileDatasource("data","request","change-surname-request.csv");
        changeSurnameRequestList = changeSurnameRequestListDatasource.readData();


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
            if (student == null) {
                throw new IllegalStateException("Student cannot be null");
            }

            UUID newRequestUuid = UUID.randomUUID();
            replaceCertificateRequestList.addNewReplaceCertificateRequestList(LocalDateTime.now(), "ใบคำร้องใหม่", "คำร้องทั่วไปTใบแทนปริญญาบัตร", newRequestUuid, student.getUuid(), student.getAdvisorUuid(), null, null);
            replaceCertificateRequestListDatasource.writeData(replaceCertificateRequestList);

            FXRouter.goTo("replace-certificate-request", newRequestUuid);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load the resign request screen", e);
        } catch (IllegalStateException e) {
            System.err.println("Error occurred: " + e.getMessage());
        }
    }

    @FXML
    public void onAddChangeNameRequestButtonClick() {
        try {
            if (student == null) {
                throw new IllegalStateException("Student cannot be null");
            }

            UUID newRequestUuid = UUID.randomUUID();
            changeNameRequestList.addNewChangeNameRequestList(LocalDateTime.now(), "ใบคำร้องใหม่", "คำร้องทั่วไปTเปลี่ยนชื่อตัว", newRequestUuid, student.getUuid(), student.getAdvisorUuid(), null,null,null,null, null);
            changeNameRequestListDatasource.writeData(changeNameRequestList);

            FXRouter.goTo("change-name-request", newRequestUuid);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load the resign request screen", e);
        } catch (IllegalStateException e) {
            System.err.println("Error occurred: " + e.getMessage());
        }
    }

    @FXML
    public void onAddChangeSurnameRequestButtonClick() {
        try {
            if (student == null) {
                throw new IllegalStateException("Student cannot be null");
            }

            UUID newRequestUuid = UUID.randomUUID();
            changeSurnameRequestList.addNewChangeSurnameRequestList(LocalDateTime.now(), "ใบคำร้องใหม่", "คำร้องทั่วไปTเปลี่ยนชื่อสกุล", newRequestUuid, student.getUuid(), student.getAdvisorUuid(), null,null,null,null, null);
            changeSurnameRequestListDatasource.writeData(changeSurnameRequestList);

            FXRouter.goTo("change-surname-request", newRequestUuid);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load the resign request screen", e);
        } catch (IllegalStateException e) {
            System.err.println("Error occurred: " + e.getMessage());
        }
    }

    @FXML
    public void onAddOtherRequestButtonClick() {
        try {
            if (student == null) {
                throw new IllegalStateException("Student cannot be null");
            }

            UUID newRequestUuid = UUID.randomUUID();
            otherRequestList.addNewOtherRequestList(LocalDateTime.now(), "ใบคำร้องใหม่", "คำร้องทั่วไปTอื่นๆ", newRequestUuid, student.getUuid(), student.getAdvisorUuid(), null, null);
            otherRequestListDatasource.writeData(otherRequestList);

            FXRouter.goTo("other-request", newRequestUuid);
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

            UUID newRequestUuid = UUID.randomUUID();
            resignRequestList.addNewResignRequestList(LocalDateTime.now(), "ใบคำร้องใหม่", "คำร้องขอลาออก", newRequestUuid, student.getUuid(), student.getAdvisorUuid(), null, null);
            resignRequestListDatasource.writeData(resignRequestList);

            FXRouter.goTo("resign-request", newRequestUuid);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load the resign request screen", e);
        } catch (IllegalStateException e) {
            System.err.println("Error occurred: " + e.getMessage());
        }
    }



}
