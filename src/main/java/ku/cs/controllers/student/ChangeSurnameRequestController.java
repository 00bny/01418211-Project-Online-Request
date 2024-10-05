package ku.cs.controllers.student;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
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

public class ChangeSurnameRequestController {
    @FXML
    private Circle circle;

    @FXML
    private ImageView KULogoView;

    @FXML
    private Label nameLabel;

    @FXML
    private Label roleLabel;

    @FXML
    private TextField oldSurnameThaiTextField;

    @FXML
    private TextField newSurnameThaiTextField;

    @FXML
    private TextField oldSurnameEngTextField;

    @FXML
    private TextField newSurnameEngTextField;

    private UUID requestUuid;

    private Student student;
    private Request request;
    private ChangeSurnameRequest changeSurnameRequest;

    private StudentList studentList;
    private RequestList requestList;
    private ChangeSurnameRequestList changeSurnameRequestList;

    private Datasource<StudentList> studentListDatasource;
    private Datasource<RequestList> requestListDatasource;
    private Datasource<ChangeSurnameRequestList> changeSurnameRequestListDatasource;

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

        requestList = new RequestList();
        requestList.readRequest();

        requestUuid = (UUID) FXRouter.getData();
        request = requestList.findRequestByUuid(requestUuid);
        changeSurnameRequest = (ChangeSurnameRequest) request;

        changeSurnameRequestListDatasource = new ChangeSurnameRequestListFileDatasource("data","request","change-surname-request.csv");
        changeSurnameRequestList = changeSurnameRequestListDatasource.readData();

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
            changeSurnameRequestList.removeChangeSurnameRequestListByUuid(requestUuid);
            changeSurnameRequestListDatasource.writeData(changeSurnameRequestList);
            try {
                FXRouter.goTo("create-request");
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

    @FXML
    public void onSubmitButtonClick() {
        String oldSurnameThai = oldSurnameThaiTextField.getText();
        String newSurnameThai = newSurnameThaiTextField.getText();
        String oldSurnameEng = oldSurnameEngTextField.getText();
        String newSurnameEng = newSurnameEngTextField.getText();

        if (oldSurnameThai.isEmpty() || newSurnameThai.isEmpty() || oldSurnameEng.isEmpty() || newSurnameEng.isEmpty()) {
            errorAlert.showAlert("Error","กรุณากรอกข้อมูลให้ครบทุกช่อง");
            return;
        }

        LocalDateTime currentDateTime = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy'T'HH:mm:ss");
        String formattedDateTime = currentDateTime.format(formatter);

        changeSurnameRequestList.addNewChangeSurnameRequestList(formattedDateTime, "คำร้องส่งต่อให้อาจารย์ที่ปรึกษา", changeSurnameRequest.getType(), changeSurnameRequest.getUuid(), changeSurnameRequest.getStudentUuid(), changeSurnameRequest.getApproverUuid(), null, oldSurnameThai, newSurnameThai, oldSurnameEng, newSurnameEng);
        changeSurnameRequestListDatasource.writeData(changeSurnameRequestList);
        try {
            FXRouter.goTo("track-request");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

}
