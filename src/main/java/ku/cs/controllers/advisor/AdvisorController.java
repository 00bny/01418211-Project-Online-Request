package ku.cs.controllers.advisor;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;
import ku.cs.models.*;
import ku.cs.services.*;

import java.io.IOException;
import java.util.ArrayList;
import java.util.UUID;

public class AdvisorController {
    @FXML
    private Circle circle;

    @FXML
    private ImageView KULogoView;

    private StudentListFileDatasource studentDatasource;
    private FacultyListFileDatasource facultyDatasource;
    private DepartmentListFileDatasource departmentDatasource;
    private StudentList studentListContainer;
    private ArrayList<Student> studentList;

    FacultyList facultyList = new FacultyList();
    DepartmentList departmentList = new DepartmentList();

    @FXML
    private TableView<Student> studentsTableView;

    @FXML
    TableColumn<Student, String> profileColumn;
    @FXML
    TableColumn<Student, String> nameColumn;
    @FXML
    TableColumn<Student, String> studentIdColumn;
    @FXML
    TableColumn<Student, String> facultyColumn;
    @FXML
    TableColumn<Student, String> departmentColumn;
    @FXML
    TableColumn<Student, String> emailColumn;

    @FXML
    private void initialize() {
        // ตั้งค่ารูปภาพสำหรับโลโก้และโปรไฟล์
        Image image = new Image(getClass().getResource("/images/ku-white-logo.png").toString());
        KULogoView.setImage(image);

        Image profile = new Image(getClass().getResource("/images/profile.png").toString());
        circle.setFill(new ImagePattern(profile));

        // อ่านข้อมูลจากไฟล์ CSV
        studentDatasource = new StudentListFileDatasource("data", "role", "student.csv");
        studentListContainer = studentDatasource.readData();

        facultyDatasource = new FacultyListFileDatasource("data", "faculty-and-department", "faculty.csv");
        facultyList = facultyDatasource.readData();

        departmentDatasource = new DepartmentListFileDatasource("data", "faculty-and-department", "department.csv");
        departmentList = departmentDatasource.readData();

        // เก็บรายชื่อนักศึกษาใน ArrayList
        studentList = studentListContainer.getStudents();
        showTable(studentList);

        // กำหนดการฟังการเปลี่ยนแปลงเมื่อเลือกแถวนักศึกษาใน TableView
        studentsTableView.getSelectionModel().selectedItemProperty().addListener(new ChangeListener<Student>() {
            @Override
            public void changed(ObservableValue<? extends Student> observable, Student oldValue, Student newValue) {
                if (newValue != null) {
                    try {
                        // ตรวจสอบและนำทางไปที่หน้าข้อมูลนักศึกษาพร้อมกับ UUID
                        if (newValue.getUuid() != null) {
                            FXRouter.goTo("student-personal", newValue.getUuid());
                        } else {
                            System.out.println("Student UUID is null");
                        }
                    } catch (IOException e) {
                        e.printStackTrace(); // ใช้การพิมพ์ข้อผิดพลาดเพื่อการดีบัก
                    }
                }
            }
        });
    }

    // แสดงตารางนักศึกษา
    private void showTable(ArrayList<Student> studentList) {
        nameColumn.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getName()));
        studentIdColumn.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getId()));

        // ตรวจสอบและดึงข้อมูล Faculty
        facultyColumn.setCellValueFactory(cellData -> {
            UUID facultyUuid = cellData.getValue().getFacultyUuid();
            if (facultyUuid != null) {
                Faculty faculty = facultyList.findFacultyByUuid(facultyUuid);
                String facultyName = (faculty != null) ? faculty.getFacultyName() : "Unknown Faculty";
                return new SimpleStringProperty(facultyName);
            } else {
                return new SimpleStringProperty("Unknown Faculty");
            }
        });

        // ตรวจสอบและดึงข้อมูล Department
        departmentColumn.setCellValueFactory(cellData -> {
            UUID departmentUuid = cellData.getValue().getDepartmentUuid();
            if (departmentUuid != null) {
                Department department = departmentList.findDepartmentByUuid(departmentUuid);
                String departmentName = (department != null) ? department.getDepartmentName() : "Unknown Department";
                return new SimpleStringProperty(departmentName);
            } else {
                return new SimpleStringProperty("Unknown Department");
            }
        });

        emailColumn.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getEmail()));

        // ล้างข้อมูลใน TableView และเพิ่มข้อมูลใหม่
        studentsTableView.getItems().clear();
        studentsTableView.getItems().addAll(studentList);
    }

    @FXML
    public void onSeeStudentPersonalButtonClick() {
        try {
            FXRouter.goTo("student-personal");
        } catch (IOException e) {
            e.printStackTrace(); // ใช้การพิมพ์ข้อผิดพลาดเพื่อการดีบัก
        }
    }

    @FXML
    public void onSettingButtonClick() {
        try {
            FXRouter.goTo("setting");
        } catch (IOException e) {
            e.printStackTrace(); // ใช้การพิมพ์ข้อผิดพลาดเพื่อการดีบัก
        }
    }
}
