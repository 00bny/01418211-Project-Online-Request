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

    private Datasource<StudentList> studentListDatasource;
    private Datasource<AdvisorList> advisorListDatasource;
    private Datasource<LeaveOfAbsenceRequestList> leaveOfAbsenceRequestListDatasource;
    private Datasource<FacultyList> facultyDatasource;
    private Datasource<DepartmentList> departmentDatasource;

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
            facultyDatasource = new FacultyListFileDatasource("data", "faculty-and-department", "faculty.csv");
            facultyList = facultyDatasource.readData();
            departmentDatasource = new DepartmentListFileDatasource("data", "faculty-and-department", "department.csv");
            departmentList = departmentDatasource.readData();
            advisorListDatasource = new AdvisorListFileDatasource("data", "role", "advisor.csv");
            advisorList = advisorListDatasource.readData();

            PassData passData = (PassData) FXRouter.getData();
            userUuid = passData.getUserUuid();
            student = studentList.findStudentByUuid(userUuid);
            student = studentList.findStudentByUuid(userUuid);

            faculty = facultyList.findFacultyByUuid(student.getFacultyUuid());
            department = departmentList.findDepartmentByUuid(student.getDepartmentUuid());

            nameLabel.setText(student.getName());
            roleLabel.setText(student.getRole());

            String profilePicturePath = student.getProfile();
            CroppedImage croppedImageService = new CroppedImage();
            circle.setFill(croppedImageService.showImage(profilePicturePath));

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
            FXRouter.goTo("setting", new PassData(userUuid));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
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
    public void onBackButtonClick() {
        Optional<ButtonType> result = confirmAlert.confirmAlert("Warning", "โปรดยืนยันว่าท่านต้องการออกจากระบบ หากท่านออกจากระบบ ใบคำร้องนี้จะไม่ถูกบันทึก");
        if (result.get() == ButtonType.OK){
            try {
                FXRouter.goTo("create-request", new PassData(userUuid));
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

        generatedPdf(newRequestUuid, currentDateTime, reason, numSemester, fromSemester, fromYear, toSemester, toYear, presentSemester, presentYear);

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

    public void generatedPdf(UUID newRequestUuid, LocalDateTime currentDateTime, String reason, String numSemester, String fromSemester, String fromYear, String toSemester, String toYear, String presentSemester, String presentYear) {
        try {
            File file = new File("data/request-pdf/Request-for-Leave-of-Absence-Request.pdf");
            PDDocument document = PDDocument.load(file);

            // Get the page you want to modify (0-based index)
            PDPage page = document.getPage(0);

            File fontFile = new File("data/font/Sarabun-Regular.ttf");
            PDType0Font thaiFont = PDType0Font.load(document, fontFile);

            PDPageContentStream contentStream = new PDPageContentStream(document, page, PDPageContentStream.AppendMode.APPEND, true, true);

            contentStream.setFont(thaiFont, 12);

            // Advisor
            Advisor advisor = advisorList.findAdvisorByUuid(student.getAdvisorUuid());
            contentStream.beginText();
            contentStream.newLineAtOffset(79, 715);
            contentStream.showText(advisor.getName());
            contentStream.endText();

            // Day
            contentStream.beginText();
            contentStream.newLineAtOffset(458, 727);
            contentStream.showText(String.valueOf(currentDateTime.getDayOfMonth()));
            contentStream.endText();

            // Month
            contentStream.beginText();
            contentStream.newLineAtOffset(493, 727);
            contentStream.showText(String.valueOf(currentDateTime.getMonthValue()));
            contentStream.endText();

            // Year
            contentStream.beginText();
            contentStream.newLineAtOffset(538, 727);
            contentStream.showText(String.valueOf(currentDateTime.getYear()));
            contentStream.endText();

            // Name
            contentStream.beginText();
            contentStream.newLineAtOffset(191, 680);
            contentStream.showText(student.getName());
            contentStream.endText();

            // Id
            int posX = 123;
            for (char ch : student.getId().toCharArray()) {
                contentStream.beginText();
                contentStream.newLineAtOffset(posX, 646);
                contentStream.showText(String.valueOf(ch));
                contentStream.endText();
                posX += 18;
            }

            // Faculty
            contentStream.beginText();
            contentStream.newLineAtOffset(417, 644);
            contentStream.showText(faculty.getFacultyName());
            contentStream.endText();

            // Department
            contentStream.beginText();
            contentStream.newLineAtOffset(94, 614);
            contentStream.showText(department.getDepartmentName());
            contentStream.endText();

            // Reason
            contentStream.beginText();
            contentStream.newLineAtOffset(92, 566);
            contentStream.showText(reason);
            contentStream.endText();

            // NumSemester
            contentStream.beginText();
            contentStream.newLineAtOffset(212, 531);
            contentStream.showText(numSemester);
            contentStream.endText();

            // fromSemester
            contentStream.beginText();
            contentStream.newLineAtOffset(334, 531);
            contentStream.showText(fromSemester);
            contentStream.endText();

            // fromYear
            contentStream.beginText();
            contentStream.newLineAtOffset(412, 531);
            contentStream.showText(fromSemester);
            contentStream.endText();

            // toSemester
            contentStream.beginText();
            contentStream.newLineAtOffset(472, 531);
            contentStream.showText(toSemester);
            contentStream.endText();

            // toYear
            contentStream.beginText();
            contentStream.newLineAtOffset(547, 531);
            contentStream.showText(toYear);
            contentStream.endText();

            // presentSemester
            contentStream.beginText();
            contentStream.newLineAtOffset(199, 500);
            contentStream.showText(presentSemester);
            contentStream.endText();

            // presentYear
            contentStream.beginText();
            contentStream.newLineAtOffset(279, 500);
            contentStream.showText(presentSemester);
            contentStream.endText();


            // Courses
            int posY = 427;
            int count = 1;
            for(LeaveOfAbsenceRequestCourse course : courses.getLeaveOfAbsenceRequestCourses()) {
                if(count <= 5) {
                    contentStream.beginText();
                    contentStream.newLineAtOffset(52, posY);
                    contentStream.showText(course.getCourseCode());
                    contentStream.endText();

                    contentStream.beginText();
                    contentStream.newLineAtOffset(130, posY);
                    contentStream.showText(course.getLecturer());
                    contentStream.endText();
                }

                if(count == 6){
                    posY = 427;
                }

                if(count > 5){
                    contentStream.beginText();
                    contentStream.newLineAtOffset(317, posY);
                    contentStream.showText(course.getCourseCode());
                    contentStream.endText();

                    contentStream.beginText();
                    contentStream.newLineAtOffset(404, posY);
                    contentStream.showText(course.getLecturer());
                    contentStream.endText();
                }

                posY -= 22;
                count = count+1;
            }

            //NAMEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEE

            contentStream.close();

            document.save("data/request-pdf/" + newRequestUuid.toString() + ".pdf");
            document.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
