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
import ku.cs.services.DepartmentListFileDatasource;
import ku.cs.services.FXRouter;
import ku.cs.services.FacultyListFileDatasource;
import ku.cs.services.StudentListFileDatasource;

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
    //private AdvisorListFileDatasource advisorDatasource;
    private StudentList studentListContainer;
    private ArrayList<Student> studentList;

    FacultyList facultyList = new FacultyList();
    DepartmentList departmentList = new DepartmentList();
    AdvisorList advisorList = new AdvisorList();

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
    TableColumn<Student, String> advisorColumn;

    @FXML
    private void initialize() {
        Image image = new Image(getClass().getResource("/images/ku-white-logo.png").toString());
        KULogoView.setImage(image);

        Image profile = new Image(getClass().getResource("/images/profile.png").toString());
        circle.setFill(new ImagePattern(profile));

        studentDatasource = new StudentListFileDatasource("data", "role", "student.csv");
        studentListContainer = studentDatasource.readData();

        facultyDatasource = new FacultyListFileDatasource("data", "faculty-and-department", "faculty.csv");
        facultyList = facultyDatasource.readData();

        departmentDatasource = new DepartmentListFileDatasource("data", "faculty-and-department", "department.csv");
        departmentList = departmentDatasource.readData();

//        AdvisorDatasource = new AdvisorListFileDatasource("data", "faculty-and-department", "advisor.csv");
//        advisorList = advisorDatasource.readData();


        studentList = studentListContainer.getStudents();
        showTable(studentList);

        studentsTableView.getSelectionModel().selectedItemProperty().addListener(new ChangeListener<Student>() {
            @Override
            public void changed(ObservableValue<? extends Student> observable, Student oldValue, Student newValue) {
                if (newValue != null) {
                    try {
                        FXRouter.goTo("student-personal", newValue.getUuid());
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        });
    }

    private void showTable(ArrayList<Student> studentList) {
        nameColumn.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getName()));
        studentIdColumn.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getId()));

        facultyColumn.setCellValueFactory(cellData -> {
            UUID facultyUuid = cellData.getValue().getFacultyUuid();
            Faculty faculty = facultyList.findFacultyByUuid(facultyUuid);
            String facultyName = faculty.getFacultyName();
            return new SimpleStringProperty(facultyName);
        });

        departmentColumn.setCellValueFactory(cellData -> {
            UUID departmentUuid = cellData.getValue().getDepartmentUuid();
            Department department = departmentList.findDepartmentByUuid(departmentUuid);
            String departmentName = department.getDepartmentName();
            return new SimpleStringProperty(departmentName);
        });

        emailColumn.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getEmail()));

//        advisorColumn.setCellValueFactory(cellData -> {
//            UUID advisorUuid = cellData.getValue().getAdvisorUuid();
//            if (advisorUuid != null) {
//                Advisor advisor = studentListContainer.findAdvisorByUuid(advisorUuid);
//                if (advisor != null) {
//                    return new SimpleStringProperty(advisor.getName());
//                }
//            }
//            return new SimpleStringProperty("");
//        });

        studentsTableView.getItems().clear();
        studentsTableView.getItems().addAll(studentList);
    }

    @FXML
    public void onSeeStudentPersonalButtonClick() {
        try {
            FXRouter.goTo("student-personal");
        } catch (IOException e) {
            throw new RuntimeException(e);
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
}
