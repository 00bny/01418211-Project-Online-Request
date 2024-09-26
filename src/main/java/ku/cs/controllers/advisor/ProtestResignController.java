package ku.cs.controllers.advisor;

import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;
import ku.cs.models.RequestList;
import ku.cs.models.Student;
import ku.cs.models.StudentList;
import ku.cs.models.Request;
import ku.cs.services.Datasource;
import ku.cs.services.FXRouter;
import ku.cs.services.RequestListFileDatasource;
import ku.cs.services.StudentListFileDatasource;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ProtestResignController {
    @FXML
    private Circle circle;

    @FXML
    private ImageView KULogoView;

    @FXML
    private String studentId;

    @FXML
    private Label studentnameLabel;

    @FXML
    private Label studentidLabel;

    @FXML
    private Label studentfacultyLabel;

    @FXML
    private Label studentdepartmentLabel;

    @FXML
    private Label studentemailLabel;

    @FXML
    private Label requestDateLabel;

    @FXML
    private Label requestTimeLabel;

    @FXML
    private Label requestIdLabel;

    @FXML
    private Label requestStatusLabel;

    @FXML
    private void initialize() {
        Image user = new Image(getClass().getResource("/images/user.png").toString());
        Image logo = new Image(getClass().getResource("/images/ku-white-logo.png").toString());
        circle.setFill(new ImagePattern(user));
        KULogoView.setImage(logo);

        // ดึงข้อมูลจาก FXRouter
        Map<String, Object> data = (Map<String, Object>) FXRouter.getData();
        Student student = (Student) data.get("student");
        Request request = (Request) data.get("request");

        if (student != null) {
            showStudentDetails(student);
        }

        if (request != null) {
            showRequestDetails(request);
        }
    }

//    private String getCsvFileNameForStudent(String studentId) {
//        // สร้าง map ของ ID นักเรียนกับชื่อไฟล์ CSV
//        Map<String, String> studentCsvMap = new HashMap<>();
//        studentCsvMap.put("6610412345", "request-list.csv");
//        studentCsvMap.put("6610412346", "request-list1.csv");
//        studentCsvMap.put("6610412347", "request-list2.csv");
//
//        // ถ้าไม่พบ ID ในแผนที่ ให้ใช้ไฟล์เริ่มต้น
//        return studentCsvMap.getOrDefault(studentId, "request-list.csv");
//    }

    private void showStudentDetails(Student student) {
        studentnameLabel.setText(student.getName());
        studentidLabel.setText(student.getId());
        studentfacultyLabel.setText(student.getFaculty());
        studentdepartmentLabel.setText(student.getDepartment());
        studentemailLabel.setText(student.getEmail());
    }

    private void showRequestDetails(Request request) {
        // ตั้งค่า Label ให้แสดงข้อมูลของ Request
        requestIdLabel.setText(request.getId());
        requestStatusLabel.setText(request.getStatus());
        requestDateLabel.setText(request.getDate());
        requestTimeLabel.setText(request.getTime());
    }

    @FXML
    public void onApproveProtestButtonClick() {
        try {
            FXRouter.goTo("protest-approve-page");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void onRejectProtestButtonClick() {
        try {
            FXRouter.goTo("protest-reject-page");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void onBackToAdviserPageButtonClick() {
        try {
            FXRouter.goTo("advisor-page");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
