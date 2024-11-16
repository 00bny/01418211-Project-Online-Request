package ku.cs.controllers.advisor;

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
import java.util.ArrayList;
import java.util.UUID;

public class AdvisorController {
    @FXML private Circle circle;
    @FXML private ImageView KULogoView;
    @FXML private Label nameLabel;
    @FXML private Label roleLabel;

    private AdvisorListFileDatasource advisorListDatasource;
    private StudentListFileDatasource studentDatasource;
    private FacultyListFileDatasource facultyDatasource;
    private DepartmentListFileDatasource departmentDatasource;

    private AdvisorList advisorList;
    private StudentList studentList;

    private FacultyList facultyList;
    private DepartmentList departmentList;

    private UUID userUuid;

    private Advisor advisor;

    @FXML private TableView<Student> studentsTableView;
    @FXML TableColumn<Student, String> profileColumn;
    @FXML TableColumn<Student, String> nameColumn;
    @FXML TableColumn<Student, String> studentIdColumn;
    @FXML TableColumn<Student, String> facultyColumn;
    @FXML TableColumn<Student, String> departmentColumn;
    @FXML TableColumn<Student, String> emailColumn;
    @FXML TextField searchField;

    @FXML
    private void initialize() {
        advisorListDatasource = new AdvisorListFileDatasource("data","role","advisor.csv");
        advisorList = advisorListDatasource.readData();

        studentDatasource = new StudentListFileDatasource("data", "role", "student.csv");
        studentList = studentDatasource.readData();

        facultyDatasource = new FacultyListFileDatasource("data", "faculty-and-department", "faculty.csv");
        facultyList = facultyDatasource.readData();

        departmentDatasource = new DepartmentListFileDatasource("data", "faculty-and-department", "department.csv");
        departmentList = departmentDatasource.readData();

        PassData passData = (PassData) FXRouter.getData();
        userUuid = passData.getUserUuid();

        advisor = advisorList.findAdvisorByUuid(userUuid);

        MenuUtil menuUtil = new MenuUtil(userUuid);
        menuUtil.setKULogo(KULogoView);
        menuUtil.setUserInfo(circle, nameLabel, roleLabel, advisor);
        menuUtil.createContextMenu(circle);

        showTable(studentList);

        studentsTableView.getSelectionModel().selectedItemProperty().addListener(new ChangeListener<Student>() {
            @Override
            public void changed(ObservableValue<? extends Student> observable, Student oldValue, Student newValue) {
                if (newValue != null) {
                    try {
                        FXRouter.goTo("student-personal", new PassData(userUuid, newValue.getUuid()));
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        });
    }

    private void showTable(StudentList studentList) {
        profileColumn.setCellValueFactory(new PropertyValueFactory<>("profile"));  // ใช้ชื่อฟิลด์ในไฟล์ CSV โดยตรง

        profileColumn.setCellFactory(column -> {
            return new TableCell<Student, String>() { // ต้องเปลี่ยนประเภทของ TableCell ให้ตรงกับประเภทของค่าที่ดึงมา
                private final ImageView imageView = new ImageView();

                @Override
                protected void updateItem(String imagePath, boolean empty) { // รับ String เป็น path ของรูป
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
                            setGraphic(null); // ถ้าไม่มีรูปภาพ
                        }
                    }
                }
            };
        });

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

        studentIdColumn.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getId()));
        studentIdColumn.setCellFactory(column -> {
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

        facultyColumn.setCellValueFactory(cellData -> {
            UUID facultyUuid = cellData.getValue().getFacultyUuid();
            Faculty faculty = facultyList.findFacultyByUuid(facultyUuid);
            return new SimpleStringProperty(faculty != null ? faculty.getFacultyName() : "");
        });
        facultyColumn.setCellFactory(column -> {
            return new TableCell<Student, String>() {
                private final Label label = new Label();

                @Override
                protected void updateItem(String facultyName, boolean empty) {
                    super.updateItem(facultyName, empty);
                    if (empty || facultyName == null) {
                        setGraphic(null);
                    } else {
                        label.setText(facultyName);
                        label.setAlignment(Pos.CENTER);
                        setGraphic(label);
                        setAlignment(Pos.CENTER);
                    }
                }
            };
        });

        departmentColumn.setCellValueFactory(cellData -> {
            UUID departmentUuid = cellData.getValue().getDepartmentUuid();
            Department department = departmentList.findDepartmentByUuid(departmentUuid);
            return new SimpleStringProperty(department != null ? department.getDepartmentName() : "");
        });
        departmentColumn.setCellFactory(column -> {
            return new TableCell<Student, String>() {
                private final Label label = new Label();

                @Override
                protected void updateItem(String departmentName, boolean empty) {
                    super.updateItem(departmentName, empty);
                    if (empty || departmentName == null) {
                        setGraphic(null);
                    } else {
                        label.setText(departmentName);
                        label.setAlignment(Pos.CENTER);
                        setGraphic(label);
                        setAlignment(Pos.CENTER);
                    }
                }
            };
        });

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

        ObservableList<Student> observableStudentList = FXCollections.observableArrayList();
        for (Student student : studentList.getStudents()) {
            if (student.getAdvisorUuid().equals(advisor.getUuid())) {
                observableStudentList.add(student);
            }
        }

        FilteredList<Student> filteredList = new FilteredList<>(observableStudentList, p -> true);

        searchField.textProperty().addListener((observable, oldValue, newValue) -> {
            filteredList.setPredicate(student -> {
                if (newValue == null || newValue.isEmpty()) {
                    return true;
                }
                String lowerCaseFilter = newValue.toLowerCase();

                if (student.getName().toLowerCase().contains(lowerCaseFilter)) {
                    return true;
                } else if (student.getId().toLowerCase().contains(lowerCaseFilter)) {
                    return true;
                } else if (student.getEmail().toLowerCase().contains(lowerCaseFilter)) {
                    return true;
                } else if (facultyList.findFacultyByUuid(student.getFacultyUuid()) != null &&
                        facultyList.findFacultyByUuid(student.getFacultyUuid()).getFacultyName().toLowerCase().contains(lowerCaseFilter)) {
                    return true;
                } else if (departmentList.findDepartmentByUuid(student.getDepartmentUuid()) != null &&
                        departmentList.findDepartmentByUuid(student.getDepartmentUuid()).getDepartmentName().toLowerCase().contains(lowerCaseFilter)) {
                    return true;
                }
                return false;
            });
        });

        studentsTableView.getItems().clear();
        studentsTableView.setItems(filteredList);
    }

    @FXML
    public void onSeeStudentPersonalButtonClick() {
        try {
            FXRouter.goTo("student-personal", new PassData(userUuid));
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

    @FXML
    public void onRequestListButtonClick() {
        try {
            FXRouter.goTo("advisor-request-list", new PassData(userUuid));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}