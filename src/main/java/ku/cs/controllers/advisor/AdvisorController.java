package ku.cs.controllers.advisor;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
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
    @FXML private Circle circle;
    @FXML private ImageView KULogoView;

    private StudentListFileDatasource studentDatasource;
    private FacultyListFileDatasource facultyDatasource;
    private DepartmentListFileDatasource departmentDatasource;
    //private AdvisorListFileDatasource advisorDatasource;
    private StudentList studentList;
    private StudentList studentListContainer;
    private ArrayList<Student> studentList;

    private FacultyList facultyList;
    private DepartmentList departmentList;

    @FXML private TableView<Student> studentsTableView;
    @FXML TableColumn<Student, String> profileColumn;
    @FXML TableColumn<Student, String> nameColumn;
    @FXML TableColumn<Student, String> studentIdColumn;
    @FXML TableColumn<Student, String> facultyColumn;
    @FXML TableColumn<Student, String> departmentColumn;
    @FXML TableColumn<Student, String> emailColumn;
    @FXML TableColumn<Student, String> advisorColumn;
    @FXML TextField searchField;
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
        Image image = new Image(getClass().getResource("/images/ku-white-logo.png").toString());
        KULogoView.setImage(image);

        Image profile = new Image(getClass().getResource("/images/profile.png").toString());
        circle.setFill(new ImagePattern(profile));

        studentDatasource = new StudentListFileDatasource("data", "role", "student.csv");
        studentList = studentDatasource.readData();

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

    private void showTable(StudentList studentList) {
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

        // Create a new mutable ObservableList
        ObservableList<Student> observableStudentList = FXCollections.observableArrayList(studentList.getStudents());

        // Wrap the ObservableList in a FilteredList
        FilteredList<Student> filteredList = new FilteredList<>(observableStudentList, p -> true);

        // Add a listener to the searchField to filter the list as the user types
        searchField.textProperty().addListener((observable, oldValue, newValue) -> {
            filteredList.setPredicate(student -> {
                // If filter text is empty, display all students
                if (newValue == null || newValue.isEmpty()) {
                    return true;
                }

                // Check if the search text matches any of the student's columns
                if (String.valueOf(student.getId()).contains(newValue)) {
                    return true; // Matches student ID
                } else if (student.getName().contains(newValue)) {
                    return true; // Matches student name
                } else if (student.getEmail().contains(newValue)) {
                    return true; // Matches student email
                } else if (facultyList.findFacultyByUuid(student.getFacultyUuid()) != null &&
                        facultyList.findFacultyByUuid(student.getFacultyUuid()).getFacultyName().contains(newValue)) {
                    return true; // Matches faculty name
                } else if (departmentList.findDepartmentByUuid(student.getDepartmentUuid()) != null &&
                        departmentList.findDepartmentByUuid(student.getDepartmentUuid()).getDepartmentName().contains(newValue)) {
                    return true; // Matches department name
                }

                return false; // Does not match any column
            });
        });

        // Bind the filtered list to the TableView
        studentsTableView.setItems(filteredList);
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
