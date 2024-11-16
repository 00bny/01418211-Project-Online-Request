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
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.font.PDType0Font;
import org.apache.pdfbox.pdmodel.graphics.image.PDImageXObject;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Optional;
import java.util.UUID;

public class ChangeNameRequestController {

    @FXML
    private Circle circle;

    @FXML
    private ImageView KULogoView;

    @FXML
    private Label nameLabel;

    @FXML
    private Label roleLabel;

    @FXML
    private TextField oldNameThaiTextField;

    @FXML
    private TextField newNameThaiTextField;

    @FXML
    private TextField oldNameEngTextField;

    @FXML
    private TextField newNameEngTextField;

    private UUID userUuid;

    private Student student;
    private Faculty faculty;
    private Department department;

    private StudentList studentList;
    private AdvisorList advisorList;
    private ChangeNameRequestList changeNameRequestList;
    private FacultyList facultyList;
    private DepartmentList departmentList;

    private StudentListFileDatasource studentListDatasource;
    private AdvisorListFileDatasource advisorListDatasource;
    private ChangeNameRequestListFileDatasource changeNameRequestListDatasource;
    private FacultyListFileDatasource facultyDatasource;
    private DepartmentListFileDatasource departmentDatasource;

    private CustomAlert errorAlert;

    @FXML
    public void initialize() {
        studentListDatasource = new StudentListFileDatasource("data", "role", "student.csv");
        studentList = studentListDatasource.readData();
        facultyDatasource = new FacultyListFileDatasource("data", "faculty-and-department", "faculty.csv");
        facultyList = facultyDatasource.readData();
        departmentDatasource = new DepartmentListFileDatasource("data", "faculty-and-department", "department.csv");
        departmentList = departmentDatasource.readData();
        advisorListDatasource = new AdvisorListFileDatasource("data", "role", "advisor.csv");
        advisorList = advisorListDatasource.readData();

        PassData passData = (PassData) FXRouter.getData();
        userUuid = passData.getUserUuid();
        student = studentList.findStudentByUuid(userUuid);

        MenuUtil menuUtil = new MenuUtil(userUuid);
        menuUtil.setKULogo(KULogoView);
        menuUtil.setUserInfo(circle, nameLabel, roleLabel, student);
        menuUtil.createContextMenu(circle);

        faculty = facultyList.findFacultyByUuid(student.getFacultyUuid());
        department = departmentList.findDepartmentByUuid(student.getDepartmentUuid());

        changeNameRequestListDatasource = new ChangeNameRequestListFileDatasource("data","request","change-name-request.csv");
        changeNameRequestList = changeNameRequestListDatasource.readData();

        errorAlert = new CustomAlert(Alert.AlertType.ERROR);
    }

    @FXML
    public void onTrackRequestButtonClick() {
        try {
            FXRouter.goTo("track-request", new PassData(userUuid));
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
            FXRouter.goTo("create-request", new PassData(userUuid));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void onClearTextFieldButtonClick() {
        oldNameThaiTextField.clear();
        oldNameEngTextField.clear();
        newNameThaiTextField.clear();
        newNameEngTextField.clear();
    }

    @FXML
    public void onSubmitButtonClick() {
        String oldNameThai = oldNameThaiTextField.getText();
        String newNameThai = newNameThaiTextField.getText();
        String oldNameEng = oldNameEngTextField.getText();
        String newNameEng = newNameEngTextField.getText();

        if (oldNameThai.isEmpty() || newNameThai.isEmpty() || oldNameEng.isEmpty() || newNameEng.isEmpty()) {
            errorAlert.showAlert("Error","กรุณากรอกข้อมูลให้ครบทุกช่อง");
            return;
        }

        LocalDateTime currentDateTime = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy'T'HH:mm:ss");
        String formattedDateTime = currentDateTime.format(formatter);

        UUID newRequestUuid = UUID.randomUUID();
        UUID defaultUuid = new UUID(0L, 0L);

        changeNameRequestList.addNewChangeNameRequest(formattedDateTime, "ใบคำร้องใหม่","คำร้องส่งต่อให้อาจารย์ที่ปรึกษา", "คำร้องทั่วไปTเปลี่ยนชื่อตัว", newRequestUuid, student.getUuid(), defaultUuid, null, oldNameThai, newNameThai, oldNameEng, newNameEng);
        changeNameRequestListDatasource.writeData(changeNameRequestList);

        try {
            FXRouter.goTo("track-request", new PassData(userUuid));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
