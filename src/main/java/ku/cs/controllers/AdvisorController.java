package ku.cs.controllers;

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
import ku.cs.models.Request;
import ku.cs.models.Student;
import ku.cs.models.StudentList;
import ku.cs.services.Datasource;
import ku.cs.services.FXRouter;
import ku.cs.services.StudentListFileDatasource;

import javax.swing.*;
import java.io.IOException;
import java.util.Map;
import java.util.HashMap;

public class AdvisorController {
    @FXML
    private Circle circle;

    @FXML
    private ImageView KULogoView;

    @FXML private TableView<Student> studentsTableView;

    private StudentList studentList;

    private Datasource<StudentList> datasource;

    @FXML
    private TableColumn<Student, String> profileColumn;

    @FXML
    private TableColumn<Student, String> nameColumn;

    @FXML
    private TableColumn<Student, String> studentIdColumn;

    @FXML
    private TableColumn<Student, String> facultyColumn;

    @FXML
    private TableColumn<Student, String> departmentColumn;

    @FXML
    private TableColumn<Student, String> emailColumn;

    @FXML
    private TableColumn<Student, String> advisorColumn;

    @FXML
    private void initialize() {
        Image user = new Image(getClass().getResource("/images/user.png").toString());
        Image logo = new Image(getClass().getResource("/images/ku-white-logo.png").toString());
        circle.setFill(new ImagePattern(user));
        KULogoView.setImage(logo);

        datasource = new StudentListFileDatasource("data", "role", "student-list.csv");
        studentList = datasource.readData();
        showTable(studentList);

        studentsTableView.getSelectionModel().selectedItemProperty().addListener(new ChangeListener<Student>() {
            @Override
            public void changed(ObservableValue observable, Student oldValue, Student newValue) {
                if (newValue != null) {
                    try {
                        // FXRouter.goTo สามารถส่งข้อมูลไปยังหน้าที่ต้องการได้ โดยกำหนดเป็น parameter ที่สอง
                        FXRouter.goTo("student-personal", newValue.getId());
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        });
    }

    private void showTable(StudentList studentList) {
//        TableColumn<Student, String> profileColumn = new TableColumn<>("โปรไฟล์");
//        profileColumn.setStyle("-fx-font-family: 'Sarabun'; -fx-font-size: 16px;");

//        TableColumn<Student, String> nameColumn = new TableColumn<>("ชื่อ นามสกุล");
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
//        nameColumn.setStyle("-fx-font-family: 'Sarabun'; -fx-font-size: 16px;");
//
//        TableColumn<Student, String> idColumn = new TableColumn<>("รหัสนิสิต");
        studentIdColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
//        idColumn.setStyle("-fx-font-family: 'Sarabun'; -fx-font-size: 16px;");
//
//        TableColumn<Student, String> facultyColumn = new TableColumn<>("คณะ");
        facultyColumn.setCellValueFactory(new PropertyValueFactory<>("faculty"));
//        facultyColumn.setStyle("-fx-font-family: 'Sarabun'; -fx-font-size: 16px;");
//
//        TableColumn<Student, String> departmentColumn = new TableColumn<>("สาขา");
        departmentColumn.setCellValueFactory(new PropertyValueFactory<>("department"));
//        departmentColumn.setStyle("-fx-font-family: 'Sarabun'; -fx-font-size: 16px;");
//
//        TableColumn<Student, String> emailColumn = new TableColumn<>("อีเมล");
        emailColumn.setCellValueFactory(new PropertyValueFactory<>("email"));
//        emailColumn.setStyle("-fx-font-family: 'Sarabun'; -fx-font-size: 16px;");
//
//        TableColumn<Student, String> advisorColumn = new TableColumn<>("อาจารย์ที่ปรึกษา");
        advisorColumn.setCellValueFactory(new PropertyValueFactory<>("advisorName"));
//        advisorColumn.setStyle("-fx-font-family: 'Sarabun'; -fx-font-size: 16px;");

        studentsTableView.getColumns().clear();

        studentsTableView.getColumns().add(profileColumn);
        studentsTableView.getColumns().add(nameColumn);
        studentsTableView.getColumns().add(studentIdColumn);
        studentsTableView.getColumns().add(facultyColumn);
        studentsTableView.getColumns().add(departmentColumn);
        studentsTableView.getColumns().add(emailColumn);
        studentsTableView.getColumns().add(advisorColumn);

        studentsTableView.getItems().clear();

        for (Student student: studentList.getStudents()) {
            studentsTableView.getItems().add(student);
        }
    }

    @FXML
    public void onSeeStudentPersonalButtonClick() {
        try {
            FXRouter.goTo("student-personal");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
