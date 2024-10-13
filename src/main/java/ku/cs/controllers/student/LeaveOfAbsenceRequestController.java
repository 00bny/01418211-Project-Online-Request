package ku.cs.controllers.student;

import javafx.application.Platform;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;
import javafx.util.Pair;
import ku.cs.models.*;
import ku.cs.services.*;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class LeaveOfAbsenceRequestController {

    @FXML
    private Circle circle;

    @FXML
    private ImageView KULogoView;

    @FXML
    private Label nameLabel;

    @FXML
    private Label roleLabel;

    @FXML
    private TextField reasonTextField;

    @FXML
    private TextField numSemesterTextField;

    @FXML
    private TextField fromSemesterTextField;

    @FXML
    private TextField fromYearTextField;

    @FXML
    private TextField toSemesterTextField;

    @FXML
    private TextField toYearTextField;

    @FXML
    private TextField presentSemesterTextField;

    @FXML
    private TextField presentYearTextField;

    @FXML
    private TableView<LeaveOfAbsenceRequestCourse> courseTableView;

    @FXML
    private TableColumn<LeaveOfAbsenceRequestCourse, String> courseCodeColumn;

    @FXML
    private TableColumn<LeaveOfAbsenceRequestCourse, String> lecturerColumn;

    private Student student;

    private StudentList studentList;
    private LeaveOfAbsenceRequestList leaveOfAbsenceRequestList;

    private Datasource<StudentList> studentListDatasource;
    private Datasource<LeaveOfAbsenceRequestList> leaveOfAbsenceRequestListDatasource;

    private CustomAlert errorAlert;
    private CustomAlert confirmAlert;
    private CustomDialog addDialog;
    private CustomDialog changeDialog;

    private LeaveOfAbsenceRequestCourseList courses;

    @FXML
    public void initialize() {
        {
            Image logoPicture = new Image(getClass().getResource("/images/ku-white-logo.png").toString());
            KULogoView.setImage(logoPicture);

            studentListDatasource = new StudentListFileDatasource("data", "role", "student.csv");
            studentList = studentListDatasource.readData();

            UUID uuid = FXRouter.getCurrentUserUuid();
            student = studentList.findStudentByUuid(uuid);

            nameLabel.setText(student.getName());
            roleLabel.setText(student.getRole());

            String profilePicturePath = student.getProfile();
            File profilePictureFile = new File(profilePicturePath);
            Image userPicture = new Image(profilePictureFile.toURI().toString());
            circle.setFill(new ImagePattern(userPicture));

            leaveOfAbsenceRequestListDatasource = new LeaveOfAbsenceRequestListFileDatasource("data", "request", "leave-of-absence-request.csv");
            leaveOfAbsenceRequestList = leaveOfAbsenceRequestListDatasource.readData();

            errorAlert = new CustomAlert(Alert.AlertType.ERROR);
            confirmAlert = new CustomAlert(Alert.AlertType.CONFIRMATION);
            addDialog = new CustomDialog("เพิ่มวิชา", "รหัสวิชา", "ชื่ออาจารย์ประจำวิชา");
            changeDialog = new CustomDialog("แก้ไขวิชา", "รหัสวิชา", "ชื่ออาจารย์ประจำวิชา");

            courses = new LeaveOfAbsenceRequestCourseList();

            courseTableView.setRowFactory(tv -> {
                TableRow<LeaveOfAbsenceRequestCourse> row = new TableRow<>();
                row.setOnMouseClicked(event -> {
                    if (!row.isEmpty() && event.getClickCount() == 1) { // Single click
                        LeaveOfAbsenceRequestCourse selectedCourse = row.getItem();
                        Optional<Pair<String, String>> result = changeDialog.showDialog(true);
                        result.ifPresent(c -> {
                            if (c.getKey().equals("DELETE") && c.getValue().equals("DELETE")) {
                                deleteSubject(selectedCourse);
                            } else {
                                changeSubject(selectedCourse, c.getKey(), c.getValue());
                            }
                        });
                        Platform.runLater(() -> {
                            courseTableView.getSelectionModel().clearSelection(); // Clear selection
                            courseTableView.requestFocus(); // Refocus on the TableView
                        });
                    }
                });
                return row;
            });

        }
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
        String reason = reasonTextField.getText();
        String numSemester = numSemesterTextField.getText();
        String fromSemester = fromSemesterTextField.getText();
        String fromYear = fromYearTextField.getText();
        String toSemester = toSemesterTextField.getText();
        String toYear = toYearTextField.getText();
        String presentSemester = presentSemesterTextField.getText();
        String presentYear = presentYearTextField.getText();

        if (reason.isEmpty() || numSemester.isEmpty() || fromSemester.isEmpty() || fromYear.isEmpty() || toSemester.isEmpty() || toYear.isEmpty() || presentSemester.isEmpty() || presentYear.isEmpty() || courses.getLeaveOfAbsenceRequestCourses().isEmpty()) {
            errorAlert.showAlert("Error","กรุณากรอกข้อมูลให้ครบทุกช่อง");
            return;
        }

        LocalDateTime currentDateTime = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy'T'HH:mm:ss");
        String formattedDateTime = currentDateTime.format(formatter);

        UUID newRequestUuid = UUID.randomUUID();
        UUID defaultUuid = new UUID(0L, 0L);

        leaveOfAbsenceRequestList.addNewLeaveOfAbsenceRequest(formattedDateTime, "ใบคำร้องใหม่","คำร้องส่งต่อให้อาจารย์ที่ปรึกษา", "คำร้องขอลาพักการศึกษา", newRequestUuid, student.getUuid(), defaultUuid, null, reason, numSemester, fromSemester, fromYear, toSemester, toYear, presentSemester, presentYear, courses);
        leaveOfAbsenceRequestListDatasource.writeData(leaveOfAbsenceRequestList);
        try {
            FXRouter.goTo("track-request");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void onAddCourseButtonClick() {
        Optional<Pair<String, String>> result = addDialog.showDialog(false);
        result.ifPresent(c -> addSubject(c.getKey(), c.getValue()));
    }

    private void addSubject(String courseCode, String Lecturer) {
        courses.addNewLeaveOfAbsenceRequestCourse(courseCode, Lecturer);
        showTable();
    }

    private void changeSubject(LeaveOfAbsenceRequestCourse course, String courseCode, String Lecturer) {
        course.setCourseCode(courseCode);
        course.setLecturer(Lecturer);
        showTable();
    }

    private void deleteSubject(LeaveOfAbsenceRequestCourse course) {
        courses.getLeaveOfAbsenceRequestCourses().remove(course);
        showTable();
    }

    private void showTable() {
        courseTableView.getItems().clear();
        courseCodeColumn.setCellValueFactory(new PropertyValueFactory<>("courseCode"));
        lecturerColumn.setCellValueFactory(new PropertyValueFactory<>("lecturer"));

        courseTableView.getItems().addAll(courses.getLeaveOfAbsenceRequestCourses());

    }



}
