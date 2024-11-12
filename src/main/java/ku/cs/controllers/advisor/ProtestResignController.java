//package ku.cs.controllers.advisor;
//
//import javafx.fxml.FXML;
//import javafx.scene.control.Label;
//import javafx.scene.image.Image;
//import javafx.scene.image.ImageView;
//import javafx.scene.paint.ImagePattern;
//import javafx.scene.shape.Circle;
//import ku.cs.models.*;
//import ku.cs.services.*;
//
//import java.time.LocalDateTime;
//import java.util.Locale;
//import java.util.UUID;
//
//import java.io.IOException;
//
//public class ProtestResignController {
//    @FXML
//    private Circle circle;
//
//    @FXML
//    private ImageView KULogoView;
//
//    private RequestListFileDatasource requestDatasource;
//    private StudentListFileDatasource studentDatasource;
//    private FacultyListFileDatasource facultyDatasource;
//    private DepartmentListFileDatasource departmentDatasource;
//
//    private RequestList requestList;
//    private StudentList studentList;
//    private FacultyList facultyList;
//    private DepartmentList departmentList;
//
//    private Request request;
//    private Student student;
//    private Faculty faculty;
//    private Department department;
//
//    @FXML private Label studentnameLabel;
//    @FXML private Label studentidLabel;
//    @FXML private Label studentfacultyLabel;
//    @FXML private Label studentdepartmentLabel;
//    @FXML private Label studentemailLabel;
//
//    @FXML private Label requestDateLabel;
//    @FXML private Label requestTimeLabel;
//    @FXML private Label requestStatusLabel;
//
//    @FXML
//    private void initialize() {
//        Image image = new Image(getClass().getResource("/images/ku-white-logo.png").toString());
//        KULogoView.setImage(image);
//
//        Image profile = new Image(getClass().getResource("/images/profile.png").toString());
//        circle.setFill(new ImagePattern(profile));
//
//        requestDatasource = new RequestListFileDatasource("data", "request");
//        requestList = requestDatasource.readData();
//
//        studentDatasource = new StudentListFileDatasource("data","role","student.csv");
//        studentList = studentDatasource.readData();
//
//        facultyDatasource = new FacultyListFileDatasource("data", "faculty-and-department", "faculty.csv");
//        facultyList = facultyDatasource.readData();
//
//        departmentDatasource = new DepartmentListFileDatasource("data", "faculty-and-department", "department.csv");
//        departmentList = departmentDatasource.readData();
//
//        // รับข้อมูลทั้ง Request และ Student ที่ส่งมาผ่าน FXRouter
//        Object[] data = (Object[]) FXRouter.getData();
//        UUID requestUuid = (UUID) data[0];
//        UUID studentUuid = (UUID) data[1];
//
//        // หา Request และ Student ตาม UUID
//        request = requestList.findRequestByUuid(requestUuid);
//        student = studentList.findStudentByUuid(studentUuid);
//
//        // แสดงข้อมูลในหน้าจอ
//        showRequest(request);
//        showStudent(student);
//    }
//
//    @FXML
//    public void onApproveProtestButtonClick() {
//        try {
//            FXRouter.goTo("protest-approve-page", student);
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        }
//    }
//
//    @FXML
//    public void onRejectProtestButtonClick() {
//        try {
//            FXRouter.goTo("protest-reject-page", student);
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        }
//    }
//
//    @FXML
//    public void onBackToAdviserPageButtonClick() {
//        try {
//            FXRouter.goTo("advisor-page");
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        }
//    }
//
//    @FXML
//    public void onSettingButtonClick() {
//        try {
//            FXRouter.goTo("setting");
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        }
//    }
//
//    public void showRequest(Request request) {
//        LocalDateTime localDateTime = request.getDate();
//        String date = localDateTime.toLocalDate().toString();
//        requestDateLabel.setText(date);
//
//        String time = localDateTime.toLocalTime().toString();
//        requestTimeLabel.setText(time);
//
//        requestStatusLabel.setText(request.getStatus());
//    }
//
//    public void showStudent(Student student) {
//        studentnameLabel.setText(student.getName());
//        studentidLabel.setText(student.getId());
//
//        Faculty faculty = facultyList.findFacultyByUuid(student.getFacultyUuid());
//        studentfacultyLabel.setText(faculty.getFacultyName());
//
//        Department department = departmentList.findDepartmentByUuid(student.getDepartmentUuid());
//        studentdepartmentLabel.setText(department.getDepartmentName());
//
//        studentemailLabel.setText(student.getEmail());
//    }
//}
