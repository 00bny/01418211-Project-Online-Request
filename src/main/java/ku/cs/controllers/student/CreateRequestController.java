package ku.cs.controllers.student;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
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

    private StudentList studentList;

    private Datasource<StudentList> studentListDatasource;

    private CustomAlert errorAlert;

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

        errorAlert = new CustomAlert(Alert.AlertType.ERROR);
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
        UUID defaultUuid = new UUID(0L, 0L);
        if(student.getAdvisorUuid().equals(defaultUuid)){
            errorAlert.showAlert("Error","คุณไม่สามารถยื่นคำร้องได้ เนื่องจากไม่มีอาจารย์ที่ปรึกษา");
            return;
        }
        try {
            FXRouter.goTo("replace-certificate-request");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void onAddChangeNameRequestButtonClick() {
        UUID defaultUuid = new UUID(0L, 0L);
        if(student.getAdvisorUuid().equals(defaultUuid)){
            errorAlert.showAlert("Error","คุณไม่สามารถยื่นคำร้องได้ เนื่องจากไม่มีอาจารย์ที่ปรึกษา");
            return;
        }
        try {
            FXRouter.goTo("change-name-request");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void onAddChangeSurnameRequestButtonClick() {
        UUID defaultUuid = new UUID(0L, 0L);
        if(student.getAdvisorUuid().equals(defaultUuid)){
            errorAlert.showAlert("Error","คุณไม่สามารถยื่นคำร้องได้ เนื่องจากไม่มีอาจารย์ที่ปรึกษา");
            return;
        }
        try {
            FXRouter.goTo("change-surname-request");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void onAddOtherRequestButtonClick() {
        UUID defaultUuid = new UUID(0L, 0L);
        if(student.getAdvisorUuid().equals(defaultUuid)){
            errorAlert.showAlert("Error","คุณไม่สามารถยื่นคำร้องได้ เนื่องจากไม่มีอาจารย์ที่ปรึกษา");
            return;
        }
        try {
            FXRouter.goTo("other-request");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void onAddLeaveOfAbsenceButtonClick() {
        UUID defaultUuid = new UUID(0L, 0L);
        if(student.getAdvisorUuid().equals(defaultUuid)){
            errorAlert.showAlert("Error","คุณไม่สามารถยื่นคำร้องได้ เนื่องจากไม่มีอาจารย์ที่ปรึกษา");
            return;
        }
        try {
            FXRouter.goTo("leave-of-absence-request");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void onAddResignButtonClick() {
        UUID defaultUuid = new UUID(0L, 0L);
        if(student.getAdvisorUuid().equals(defaultUuid)){
            errorAlert.showAlert("Error","คุณไม่สามารถยื่นคำร้องได้ เนื่องจากไม่มีอาจารย์ที่ปรึกษา");
            return;
        }
        try {
            FXRouter.goTo("resign-request");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }


}
