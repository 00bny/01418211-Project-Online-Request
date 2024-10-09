package ku.cs.controllers.student;

import javafx.fxml.FXML;
import javafx.scene.control.*;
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
import java.util.Optional;
import java.util.UUID;

public class ResignRequestController {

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

    private StudentList studentList;
    private ResignRequestList resignRequestList;

    private Datasource<StudentList> studentListDatasource;
    private Datasource<ResignRequestList> resignRequestListDatasource;

    private CustomAlert errorAlert;
    private CustomAlert confirmAlert;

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

        errorAlert = new CustomAlert(Alert.AlertType.ERROR);
        confirmAlert = new CustomAlert(Alert.AlertType.CONFIRMATION);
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
        Optional<ButtonType> result = confirmAlert.confirmAlert("Warning", "โปรดยืนยันว่าท่านต้องการออกจากระบบ หากท่านออกจากระบบ ใบคำร้องนี้จะไม่ถูกบันทึก");
        if (result.get() == ButtonType.OK){
            try {
                FXRouter.goTo("create-request");
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

    @FXML
    public void onSubmitButtonClick() {
        String reason = reasonTextArea.getText();

        if (reason.isEmpty()) {
            errorAlert.showAlert("Error","กรุณากรอกข้อมูลให้ครบทุกช่อง");
            return;
        }

        LocalDateTime currentDateTime = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy'T'HH:mm:ss");
        String formattedDateTime = currentDateTime.format(formatter);

        UUID newRequestUuid = UUID.randomUUID();
        UUID nullUuid = UUID.fromString("00000000-0000-0000-0000-000000000000");
        resignRequestList.addNewResignRequestList(formattedDateTime,"ใบคำร้องใหม่","คำร้องส่งต่อให้อาจารย์ที่ปรึกษา", "คำร้องขอลาออก", newRequestUuid, student.getUuid(), nullUuid,  null, reason);
        resignRequestListDatasource.writeData(resignRequestList);
        try {
            FXRouter.goTo("track-request");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

}
