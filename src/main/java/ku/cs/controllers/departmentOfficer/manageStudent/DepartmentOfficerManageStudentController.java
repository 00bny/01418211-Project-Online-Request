//package ku.cs.controllers.departmentOfficer.manageStudent;
//
//import javafx.beans.property.SimpleStringProperty;
//import javafx.beans.value.ChangeListener;
//import javafx.beans.value.ObservableValue;
//import javafx.collections.FXCollections;
//import javafx.collections.ObservableList;
//import javafx.collections.transformation.FilteredList;
//import javafx.fxml.FXML;
//import javafx.scene.control.Label;
//import javafx.scene.control.TableColumn;
//import javafx.scene.control.TableView;
//import javafx.scene.control.TextField;
//import javafx.scene.control.cell.PropertyValueFactory;
//import javafx.scene.image.Image;
//import javafx.scene.image.ImageView;
//import javafx.scene.paint.ImagePattern;
//import javafx.scene.shape.Circle;
//import ku.cs.models.*;
//import ku.cs.services.*;
//
//import java.io.IOException;
//import java.util.UUID;
//
//public class DepartmentOfficerManageStudentController {
//    @FXML private ImageView KULogoView;
//    @FXML private Circle circle;
//    @FXML private TableView<Student> studentTableView;
//    @FXML TableColumn<Student, String> idColumn;
//    @FXML TableColumn<Student, String> nameColumn;
//    @FXML TableColumn<Student, String> emailColumn;
//    @FXML TableColumn<Student, String> facultyColumn;
//    @FXML TableColumn<Student, String> departmentColumn;
//    @FXML TextField searchField;
//
//    @FXML private Label nameLabel;
//    @FXML private Label roleLabel;
//
//    private Student student;
//    private StudentList studentList;
//    private FacultyList facultyList;
//    private DepartmentList departmentList;
//    private DepartmentOfficer departmentOfficer;
//    private DepartmentOfficerList departmentOfficerList;
//
//    private StudentListFileDatasource studentDatasource;
//    private FacultyListFileDatasource facultyDatasource;
//    private DepartmentListFileDatasource departmentDatasource;
//    private DepartmentOfficerListFileDatasource departmentOfficerDatasource;
//
//    @FXML
//    public void initialize() {
//        Image image = new Image(getClass().getResource("/images/ku-white-logo.png").toString());
//        KULogoView.setImage(image);
//
//        Image profile = new Image(getClass().getResource("/images/profile.png").toString());
//        circle.setFill(new ImagePattern(profile));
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
//        departmentOfficerDatasource = new DepartmentOfficerListFileDatasource("data", "role", "department-officer.csv");
//        departmentOfficerList = departmentOfficerDatasource.readData();
//
//        UUID uuid = FXRouter.getCurrentUserUuid();
//        departmentOfficer = departmentOfficerList.findDepartmentOfficerByUuid(uuid);
//
//        nameLabel.setText(departmentOfficer.getName());
//        roleLabel.setText(departmentOfficer.getRole());
//
//        showTable(studentList);
//
//        studentTableView.getSelectionModel().selectedItemProperty().addListener(new ChangeListener<Student>() {
//            @Override
//            public void changed(ObservableValue observable, Student oldValue, Student selectedStudent) {
//                if (selectedStudent != null) {
//                    try {
//                        FXRouter.goTo("department-officer-edit-student-page", selectedStudent.getUuid());
//                    } catch (IOException e) {
//                        throw new RuntimeException(e);
//                    }
//                }
//            }
//        });
//    }
//
//    private void showTable(StudentList studentList) {
//        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
//        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
//        emailColumn.setCellValueFactory(new PropertyValueFactory<>("email"));
//        facultyColumn.setCellValueFactory(cellData -> {
//            UUID facultyUuid = cellData.getValue().getFacultyUuid();
//            Faculty faculty = facultyList.findFacultyByUuid(facultyUuid);
//            if (faculty != null) {
//                String facultyName = faculty.getFacultyName();
//                return new SimpleStringProperty(facultyName);
//            }
//            return new SimpleStringProperty("");
//        });
//        departmentColumn.setCellValueFactory(cellData -> {
//            UUID departmentUuid = cellData.getValue().getDepartmentUuid();
//            Department department = departmentList.findDepartmentByUuid(departmentUuid);
//            if (department != null) {
//                String departmentName = department.getDepartmentName();
//                return new SimpleStringProperty(departmentName);
//            }
//            return new SimpleStringProperty("");
//        });
//
//        studentTableView.getItems().clear();
//
//        // Create a new mutable ObservableList
//        // Filter the students by the department of the department officer
//        ObservableList<Student> filteredStudents = FXCollections.observableArrayList();
//        for (Student student : studentList.getStudents()) {
//            if (student.getDepartmentUuid().equals(departmentOfficer.getDepartmentUuid())) {
//                filteredStudents.add(student);
//            }
//        }
//
//        // Wrap the ObservableList in a FilteredList
//        FilteredList<Student> filteredList = new FilteredList<>(filteredStudents, p -> true);
//
//        // Add a listener to the searchField to filter the list as the user types
//        searchField.textProperty().addListener((observable, oldValue, newValue) -> {
//            filteredList.setPredicate(student -> {
//                // If filter text is empty, display all students
//                if (newValue == null || newValue.isEmpty()) {
//                    return true;
//                }
//
//                // Check if the search text matches any of the student's columns
//                if (String.valueOf(student.getId()).contains(newValue)) {
//                    return true; // Matches student ID
//                } else if (student.getName().contains(newValue)) {
//                    return true; // Matches student name
//                } else if (student.getEmail().contains(newValue)) {
//                    return true; // Matches student email
//                } else if (facultyList.findFacultyByUuid(student.getFacultyUuid()) != null &&
//                        facultyList.findFacultyByUuid(student.getFacultyUuid()).getFacultyName().contains(newValue)) {
//                    return true; // Matches faculty name
//                } else if (departmentList.findDepartmentByUuid(student.getDepartmentUuid()) != null &&
//                        departmentList.findDepartmentByUuid(student.getDepartmentUuid()).getDepartmentName().contains(newValue)) {
//                    return true; // Matches department name
//                }
//
//                return false; // Does not match any column
//            });
//        });
//
//        // Bind the filtered list to the TableView
//        studentTableView.setItems(filteredList);
//    }
//
//    @FXML
//    public void onRequestListMenuButtonClick() {
//        try {
//            FXRouter.goTo("department-officer-request-list-page");
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        }
//    }
//
//    @FXML
//    public void onApproverMenuButtonClick() {
//        try {
//            FXRouter.goTo("department-officer-manage-approver-page");
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        }
//    }
//
//    @FXML
//    public void onManageStudentMenuButtonClick() {
//        try {
//            FXRouter.goTo("department-officer-manage-student-page");
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        }
//    }
//
//    @FXML
//    public void onAddStudentButtonClick() {
//        try {
//            FXRouter.goTo("department-officer-add-student-page");
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        }
//    }
//
//}
