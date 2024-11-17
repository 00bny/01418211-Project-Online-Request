package ku.cs.controllers.departmentOfficer.manageStudent;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;
import ku.cs.models.*;
import ku.cs.services.*;

import java.io.File;
import java.io.IOException;
import java.util.UUID;

public class DepartmentOfficerManageStudentController {
    @FXML private ImageView KULogoView;
    @FXML private Circle circle;
    @FXML private TableView<Student> studentTableView;
    @FXML TableColumn<Student, String> profileColumn;
    @FXML TableColumn<Student, String> idColumn;
    @FXML TableColumn<Student, String> nameColumn;
    @FXML TableColumn<Student, String> emailColumn;
    @FXML TextField searchField;

    @FXML private Label nameLabel;
    @FXML private Label roleLabel;

    private UUID userUuid;

    private StudentList studentList;
    private FacultyList facultyList;
    private DepartmentList departmentList;
    private DepartmentOfficer departmentOfficer;
    private DepartmentOfficerList departmentOfficerList;

    private StudentListFileDatasource studentDatasource;
    private FacultyListFileDatasource facultyDatasource;
    private DepartmentListFileDatasource departmentDatasource;
    private DepartmentOfficerListFileDatasource departmentOfficerDatasource;

    @FXML
    public void initialize() {
        // load the data
        studentDatasource = new StudentListFileDatasource("data","role","student.csv");
        studentList = studentDatasource.readData();

        facultyDatasource = new FacultyListFileDatasource("data", "faculty-and-department", "faculty.csv");
        facultyList = facultyDatasource.readData();

        departmentDatasource = new DepartmentListFileDatasource("data", "faculty-and-department", "department.csv");
        departmentList = departmentDatasource.readData();

        departmentOfficerDatasource = new DepartmentOfficerListFileDatasource("data", "role", "department-officer.csv");
        departmentOfficerList = departmentOfficerDatasource.readData();

        // find current user login and set the menu bar
        PassData passData = (PassData) FXRouter.getData();
        userUuid = passData.getUserUuid();
        departmentOfficer = departmentOfficerList.findDepartmentOfficerByUuid(userUuid);

        MenuUtil menuUtil = new MenuUtil(userUuid);
        menuUtil.setKULogo(KULogoView);
        menuUtil.setUserInfo(circle, nameLabel, roleLabel, departmentOfficer);
        menuUtil.createContextMenu(circle);

        // contents shown in this page
        showTable(studentList);

        studentTableView.getSelectionModel().selectedItemProperty().addListener(new ChangeListener<Student>() {
            @Override
            public void changed(ObservableValue observable, Student oldValue, Student selectedStudent) {
                if (selectedStudent != null) {
                    try {
                        FXRouter.goTo("department-officer-edit-student-page", new PassData(userUuid ,selectedStudent.getUuid()));
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        });
    }

    private void showTable(StudentList studentList) {
        profileColumn.setCellValueFactory(new PropertyValueFactory<>("profile"));

        profileColumn.setCellFactory(column -> {
            return new TableCell<Student, String>() {
                private final ImageView imageView = new ImageView();

                @Override
                protected void updateItem(String imagePath, boolean empty) {
                    super.updateItem(imagePath, empty);

                    if (empty || imagePath == null) {
                        setGraphic(null);
                    } else {
                        File file = new File(imagePath);
                        if (file.exists()) {
                            Image image = new Image(file.toURI().toString());
                            imageView.setImage(image);
                            imageView.setFitHeight(40);
                            imageView.setFitWidth(40);
                            imageView.setPreserveRatio(true);
                            Circle circle = new Circle(20);
                            circle.setFill(new ImagePattern(image));
                            setGraphic(circle);
                            setAlignment(Pos.CENTER);
                        } else {
                            setGraphic(null);
                        }
                    }
                }
            };
        });

//        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        idColumn.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getId()));
        idColumn.setCellFactory(column -> {
            return new TableCell<Student, String>() {
                private final Label label = new Label();

                @Override
                protected void updateItem(String id, boolean empty) {
                    super.updateItem(id, empty);
                    if (empty || id == null) {
                        setGraphic(null);
                    } else {
                        label.setText(id);
                        label.setAlignment(Pos.CENTER);
                        setGraphic(label);
                        setAlignment(Pos.CENTER);
                    }
                }
            };
        });
//        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        nameColumn.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getName()));
        nameColumn.setCellFactory(column -> {
            return new TableCell<Student, String>() {
                private final Label label = new Label();

                @Override
                protected void updateItem(String name, boolean empty) {
                    super.updateItem(name, empty);
                    if (empty || name == null) {
                        setGraphic(null);
                    } else {
                        label.setText(name);
                        label.setAlignment(Pos.CENTER);
                        setGraphic(label);
                        setAlignment(Pos.CENTER); // จัดให้ตรงกลาง
                    }
                }
            };
        });
//        emailColumn.setCellValueFactory(new PropertyValueFactory<>("email"));
        emailColumn.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getEmail()));
        emailColumn.setCellFactory(column -> {
            return new TableCell<Student, String>() {
                private final Label label = new Label();

                @Override
                protected void updateItem(String email, boolean empty) {
                    super.updateItem(email, empty);
                    if (empty || email == null) {
                        setGraphic(null);
                    } else {
                        label.setText(email);
                        label.setAlignment(Pos.CENTER);
                        setGraphic(label);
                        setAlignment(Pos.CENTER);
                    }
                }
            };
        });

        studentTableView.getItems().clear();

        // Create a new mutable ObservableList
        // Filter the students by the department of the department officer
        ObservableList<Student> filteredStudents = FXCollections.observableArrayList();
        for (Student student : studentList.getStudents()) {
            if (student.getDepartmentUuid().equals(departmentOfficer.getDepartmentUuid())) {
                filteredStudents.add(student);
            }
        }

        // Wrap the ObservableList in a FilteredList
        FilteredList<Student> filteredList = new FilteredList<>(filteredStudents, p -> true);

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
        studentTableView.setItems(filteredList);
    }

    @FXML
    public void onRequestListMenuButtonClick() {
        try {
            FXRouter.goTo("department-officer-request-list-page", new PassData(userUuid));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void onApproverMenuButtonClick() {
        try {
            FXRouter.goTo("department-officer-manage-approver-page", new PassData(userUuid));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void onManageStudentMenuButtonClick() {
        try {
            FXRouter.goTo("department-officer-manage-student-page", new PassData(userUuid));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void onAddStudentButtonClick() {
        try {
            FXRouter.goTo("department-officer-add-student-page", new PassData(userUuid));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

}
