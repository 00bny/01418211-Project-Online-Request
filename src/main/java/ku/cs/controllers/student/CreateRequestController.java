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
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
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

        String profilePicturePath = student.getProfile();
        File profilePictureFile = new File(profilePicturePath);
        Image userPicture = new Image(profilePictureFile.toURI().toString());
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
            UUID newRequestUuid = UUID.randomUUID();

            LocalDateTime currentDateTime = LocalDateTime.now();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy'T'HH:mm:ss");
            String formattedDateTime = currentDateTime.format(formatter);

            replaceCertificateRequestList.addNewReplaceCertificateRequestList(formattedDateTime, "ใบคำร้องใหม่", "คำร้องทั่วไปTใบแทนปริญญาบัตร", newRequestUuid, student.getUuid(), student.getAdvisorUuid(), null, null);
            replaceCertificateRequestListDatasource.writeData(replaceCertificateRequestList);

            FXRouter.goTo("replace-certificate-request", newRequestUuid);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void onAddChangeNameRequestButtonClick() {
        try {
            UUID newRequestUuid = UUID.randomUUID();

            LocalDateTime currentDateTime = LocalDateTime.now();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy'T'HH:mm:ss");
            String formattedDateTime = currentDateTime.format(formatter);

            changeNameRequestList.addNewChangeNameRequestList(formattedDateTime, "ใบคำร้องใหม่", "คำร้องทั่วไปTเปลี่ยนชื่อตัว", newRequestUuid, student.getUuid(), student.getAdvisorUuid(), null,null,null,null, null);
            changeNameRequestListDatasource.writeData(changeNameRequestList);

            FXRouter.goTo("change-name-request", newRequestUuid);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void onAddChangeSurnameRequestButtonClick() {
        try {
            UUID newRequestUuid = UUID.randomUUID();

            LocalDateTime currentDateTime = LocalDateTime.now();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy'T'HH:mm:ss");
            String formattedDateTime = currentDateTime.format(formatter);

            changeSurnameRequestList.addNewChangeSurnameRequestList(formattedDateTime, "ใบคำร้องใหม่", "คำร้องทั่วไปTเปลี่ยนชื่อสกุล", newRequestUuid, student.getUuid(), student.getAdvisorUuid(), null,null,null,null, null);
            changeSurnameRequestListDatasource.writeData(changeSurnameRequestList);

            FXRouter.goTo("change-surname-request", newRequestUuid);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void onAddOtherRequestButtonClick() {
        try {
            UUID newRequestUuid = UUID.randomUUID();

            LocalDateTime currentDateTime = LocalDateTime.now();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy'T'HH:mm:ss");
            String formattedDateTime = currentDateTime.format(formatter);

            otherRequestList.addNewOtherRequestList(formattedDateTime, "ใบคำร้องใหม่", "คำร้องทั่วไปTอื่นๆ", newRequestUuid, student.getUuid(), student.getAdvisorUuid(), null, null);
            otherRequestListDatasource.writeData(otherRequestList);

            FXRouter.goTo("other-request", newRequestUuid);
        } catch (IOException e) {
            throw new RuntimeException(e);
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
            UUID newRequestUuid = UUID.randomUUID();

            LocalDateTime currentDateTime = LocalDateTime.now();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy'T'HH:mm:ss");
            String formattedDateTime = currentDateTime.format(formatter);

            resignRequestList.addNewResignRequestList(formattedDateTime, "ใบคำร้องใหม่", "คำร้องขอลาออก", newRequestUuid, student.getUuid(), student.getAdvisorUuid(), null, null);
            resignRequestListDatasource.writeData(resignRequestList);

            FXRouter.goTo("resign-request", newRequestUuid);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }


}
