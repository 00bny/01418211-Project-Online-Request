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
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.font.PDType0Font;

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

    private UUID userUuid;

    private Student student;
    private Faculty faculty;
    private Department department;

    private StudentList studentList;
    private AdvisorList advisorList;
    private LeaveOfAbsenceRequestList leaveOfAbsenceRequestList;
    private FacultyList facultyList;
    private DepartmentList departmentList;

    private StudentListFileDatasource studentListDatasource;
    private AdvisorListFileDatasource advisorListDatasource;
    private LeaveOfAbsenceRequestListFileDatasource leaveOfAbsenceRequestListDatasource;
    private FacultyListFileDatasource facultyDatasource;
    private DepartmentListFileDatasource departmentDatasource;

    private CustomAlert errorAlert;
    private CustomDialog addDialog;
    private CustomDialog changeDialog;

    private LeaveOfAbsenceRequestCourseList courses;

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

        faculty = facultyList.findFacultyByUuid(student.getFacultyUuid());
        department = departmentList.findDepartmentByUuid(student.getDepartmentUuid());

        MenuUtil menuUtil = new MenuUtil(userUuid);
        menuUtil.setKULogo(KULogoView);
        menuUtil.setUserInfo(circle, nameLabel, roleLabel, student);
        menuUtil.createContextMenu(circle);

        leaveOfAbsenceRequestListDatasource = new LeaveOfAbsenceRequestListFileDatasource("data", "request", "leave-of-absence-request.csv");
        leaveOfAbsenceRequestList = leaveOfAbsenceRequestListDatasource.readData();

        errorAlert = new CustomAlert(Alert.AlertType.ERROR);
        addDialog = new CustomDialog("เพิ่มวิชา", "รหัสวิชา", "ชื่ออาจารย์ประจำวิชา",null,null);
        changeDialog = new CustomDialog("แก้ไขวิชา", "รหัสวิชา", "ชื่ออาจารย์ประจำวิชา",null,null);

        courses = new LeaveOfAbsenceRequestCourseList();

        courseTableView.setRowFactory(tv -> {
            TableRow<LeaveOfAbsenceRequestCourse> row = new TableRow<>();
            row.setOnMouseClicked(event -> {
                if (!row.isEmpty() && event.getClickCount() == 1) { // Single click
                    LeaveOfAbsenceRequestCourse selectedCourse = row.getItem();
                    Optional<DialogResult> result = changeDialog.showDialog(true,false,null);
                    result.ifPresent(c -> {
                        if (c.getFirstText().equals("DELETE") && c.getSecondText().equals("DELETE")) {
                            deleteSubject(selectedCourse);
                        } else {
                            changeSubject(selectedCourse, c.getFirstText(), c.getSecondText());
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
        reasonTextField.clear();
        numSemesterTextField.clear();
        fromSemesterTextField.clear();
        fromYearTextField.clear();
        toSemesterTextField.clear();
        toYearTextField.clear();
        presentSemesterTextField.clear();
        presentYearTextField.clear();
        courses.getLeaveOfAbsenceRequestCourses().clear();
        showTable();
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
            FXRouter.goTo("track-request", new PassData(userUuid));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void onAddCourseButtonClick() {
        Optional<DialogResult> result = addDialog.showDialog(false,false,null);
        result.ifPresent(c -> addSubject(c.getFirstText(), c.getSecondText()));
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
