package ku.cs.controllers.admin.faculty;

import com.dustinredmond.fxalert.AlertBuilder;
import com.dustinredmond.fxalert.FXAlert;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Alert;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;
import ku.cs.models.Department;
import ku.cs.models.DepartmentList;
import ku.cs.models.Faculty;
import ku.cs.models.FacultyList;
import ku.cs.services.DepartmentListFileDatasource;
import ku.cs.services.FXRouter;
import ku.cs.services.FacultyListFileDatasource;

import java.io.IOException;

public class AdminAddFacultyController {
    @FXML
    private ImageView KULogoImageView;
    @FXML
    private Circle profileCircle;

    @FXML
    private TableView<Faculty> facultyTableView;
    @FXML
    TableColumn<Faculty, String> idFacultyColumn;
    @FXML
    TableColumn<Faculty, String> nameFacultyColumn;
    @FXML
    TableColumn<Faculty, String> numDepartmentColumn;

    @FXML
    TextField idOldFacultytTextField;
    @FXML
    TextField nameOldFacultytTextField;

    @FXML
    TextField searchField;

    private FacultyListFileDatasource facultyDatasource;
    private DepartmentListFileDatasource departmentDatasource;

    private FacultyList facultyList;
    private DepartmentList departmentList;

    @FXML
    public void initialize() {
        Image image = new Image(getClass().getResource("/images/ku-white-logo.png").toString());
        KULogoImageView.setImage(image);

        Image profile = new Image(getClass().getResource("/images/profile.png").toString());
        profileCircle.setFill(new ImagePattern(profile));

        facultyDatasource = new FacultyListFileDatasource("data", "faculty-and-department", "faculty.csv");
        facultyList = facultyDatasource.readData();

        departmentDatasource = new DepartmentListFileDatasource("data", "faculty-and-department", "department.csv");
        departmentList = departmentDatasource.readData();

        System.out.println(departmentList.toString());

        showTable(facultyList);

        facultyTableView.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null) {
                // แสดงข้อมูลใน TextField เมื่อเลือกแถว
                idOldFacultytTextField.setText(newValue.getFacultyId());
                nameOldFacultytTextField.setText(newValue.getFacultyName());
            }
        });
    }

    private void showTable(FacultyList facultyList) {
        idFacultyColumn.setCellValueFactory(new PropertyValueFactory<>("facultyId"));
        nameFacultyColumn.setCellValueFactory(new PropertyValueFactory<>("facultyName"));
        numDepartmentColumn.setCellValueFactory(new PropertyValueFactory<>("numDepartments"));

        // Create ObservableList
        ObservableList<Faculty> observableFacultyList = FXCollections.observableArrayList(facultyList.getFaculties());

        // Create FilteredList
        FilteredList<Faculty> filteredList = new FilteredList<>(observableFacultyList, p -> true);

        // Add a listener for search field
        searchField.textProperty().addListener((observable, oldValue, newValue) -> {
            filteredList.setPredicate(faculty -> {
                if (newValue == null || newValue.isEmpty()) {
                    return true;
                }

                String lowerCaseFilter = newValue.toLowerCase();

                if (faculty.getFacultyId().toLowerCase().contains(lowerCaseFilter)) {
                    return true; // Match faculty ID
                } else if (faculty.getFacultyName().toLowerCase().contains(lowerCaseFilter)) {
                    return true; // Match faculty name
                } else {
                    for (Department department : departmentList.getDepartments()) {
                        if (faculty.getFacultyUuid().equals(department.getFacultyUuid())
                                && department.getDepartmentName().toLowerCase().contains(lowerCaseFilter)) {
                            return true; // Match department name
                        }
                    }
                }
                return false;
            });
        });

        // Bind filtered list to TableView
        facultyTableView.setItems(filteredList);

        // Populate the table and count departments
        for (Faculty faculty : filteredList) {
            int count = 0;
            for (Department department : departmentList.getDepartments()) {
                if (faculty.getFacultyUuid().equals(department.getFacultyUuid())) {
                    count++;
                }
            }
            faculty.setNumDepartments(count);
        }
    }



//    private void showTable(FacultyList facultyList) {
//        idFacultyColumn.setCellValueFactory(new PropertyValueFactory<>("facultyId"));
//        nameFacultyColumn.setCellValueFactory(new PropertyValueFactory<>("facultyName"));
//        numDepartmentColumn.setCellValueFactory(new PropertyValueFactory<>("numDepartments"));
//
//        facultyTableView.getItems().clear();
//
//        int count;
//        for (Faculty faculty : facultyList.getFaculties()) {
//            count = 0;
//
//            for (Department department : departmentList.getDepartments()) {
//                if (faculty.getFacultyUuid().equals(department.getFacultyUuid())) {
//                    count++;
//                }
//            }
//
//            faculty.setNumDepartments(count);
//            facultyTableView.getItems().add(faculty);
//        }
//    }

    @FXML
    public void onButtonDashboardClick() {
        try {
            FXRouter.goTo("dashboard");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void onButtonManageUserClick() {
        try {
            FXRouter.goTo("admin-manage-user");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void onButtonAddFacultyClick() {
        try {
            FXRouter.goTo("admin-add-faculty");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void onButtonAddDepartmentClick() {
        try {
            FXRouter.goTo("admin-add-department");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void onButtonManageOfficerTeacherClick() {
        try {
            FXRouter.goTo("admin-manage-officer-teacher");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void onButtonSettingClick() {
        try {
            FXRouter.goTo("setting");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void onAddNewFacultyClick() {
        try {
            AlertBuilder alert = new AlertBuilder(Alert.AlertType.NONE);
            alert.withContent(FXMLLoader.load(getClass().getResource("/ku/cs/views/admin-pop-up-add-faculty.fxml")));
            alert.show();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
