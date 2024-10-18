package ku.cs.controllers.admin;

import com.dustinredmond.fxalert.AlertBuilder;
import com.dustinredmond.fxalert.FXAlert;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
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
import java.util.Optional;
import java.util.UUID;

public class AdminAddDepartmentController {
    @FXML
    private ImageView KULogoView;
    @FXML
    private Circle circle;
    @FXML
    private Label nameLabel;
    @FXML
    private Label roleLabel;

    @FXML
    private TableView<Department> departmentTableView;
    @FXML
    TableColumn<Department, String> idDepartmentColumn;
    @FXML
    TableColumn<Department, String> nameDepartmentColumn;
    @FXML
    TableColumn<Department, String> nameFacultyColumn;

    @FXML
    private Label nameOldFacultyLabel;
    @FXML
    TextField nameOldDepartmentTextField;
    @FXML
    TextField idOldDepartmentTextField;

    @FXML
    TextField searchField;

    @FXML
    private Button saveButton;

    private AdminListFileDatasource adminListFileDatasource;
    private FacultyListFileDatasource facultyDatasource;
    private DepartmentListFileDatasource departmentDatasource;

    private AdminList adminList;
    private FacultyList facultyList;
    private DepartmentList departmentList;

    private UUID userUuid;
    private Admin admin;

    @FXML
    public void initialize() {
        facultyDatasource = new FacultyListFileDatasource("data", "faculty-and-department", "faculty.csv");
        facultyList = facultyDatasource.readData();

        departmentDatasource = new DepartmentListFileDatasource("data", "faculty-and-department", "department.csv");
        departmentList = departmentDatasource.readData();

        // -------------------------------------------------- //
        adminListFileDatasource = new AdminListFileDatasource("data", "role", "admin.csv");
        adminList = adminListFileDatasource.readData();

        PassData passData = (PassData) FXRouter.getData();
        userUuid = passData.getUserUuid();
        admin = adminList.findAdminByUuid(userUuid);

        MenuUtil menuUtil = new MenuUtil(userUuid);
        menuUtil.setKULogo(KULogoView);
        menuUtil.setUserInfo(circle, nameLabel, roleLabel, admin);
        menuUtil.createContextMenu(circle);
        // --------------------------------------------------- //

        showTable(departmentList);

        // Listener สำหรับเมื่อเลือกแถวใน TableView
        departmentTableView.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            if (newSelection != null) {
                // นำข้อมูลจากแถวที่เลือกมาแสดงใน TextField
                idOldDepartmentTextField.setText(newSelection.getDepartmentId());
                nameOldDepartmentTextField.setText(newSelection.getDepartmentName());
                Faculty selectedFaculty = facultyList.findFacultyByUuid(newSelection.getFacultyUuid());
                if (selectedFaculty != null) {
                    nameOldFacultyLabel.setText(selectedFaculty.getFacultyName());
                }
                saveButton.setOnAction(event -> onSaveButtonClick(newSelection));
            }
        });
    }

    private void showTable(DepartmentList departmentList) {
        idDepartmentColumn.setCellValueFactory(new PropertyValueFactory<>("departmentId"));
        nameDepartmentColumn.setCellValueFactory(new PropertyValueFactory<>("departmentName"));

        nameFacultyColumn.setCellValueFactory(cellData -> {
            UUID facultyUuid = cellData.getValue().getFacultyUuid();
            Faculty faculty = facultyList.findFacultyByUuid(facultyUuid);
            String facultyName = faculty.getFacultyName();
            return new SimpleStringProperty(facultyName);
        });

        // Create ObservableList
        ObservableList<Department> observableDepartmentList = FXCollections.observableArrayList(departmentList.getDepartments());

        // Create FilteredList
        FilteredList<Department> filteredList = new FilteredList<>(observableDepartmentList, p -> true);

        // Add a listener for search field
        searchField.textProperty().addListener((observable, oldValue, newValue) -> {
            filteredList.setPredicate(department -> {
                if (newValue == null || newValue.isEmpty()) {
                    return true;
                }

                String lowerCaseFilter = newValue.toLowerCase();

                if (department.getDepartmentId().toLowerCase().contains(lowerCaseFilter)) {
                    return true; // Match department ID
                } else if (department.getDepartmentName().toLowerCase().contains(lowerCaseFilter)) {
                    return true; // Match department name
                } else if (facultyList.findFacultyByUuid(department.getFacultyUuid()).getFacultyName().toLowerCase().contains(lowerCaseFilter)) {
                    return true; // Match faculty name
                }
                return false;
            });
        });

        departmentTableView.getItems().clear();
        // Bind filtered list to TableView
        departmentTableView.setItems(filteredList);
    }

    @FXML
    public void onAddNewDepartmentClick() {
        String[] options = new String[facultyList.getFaculties().size()];
        int index = 0;
        for(Faculty faculty : facultyList.getFaculties()) {
            options[index] = faculty.getFacultyName();
            index++;
        }

        CustomDialog dialogWithDropdown = new CustomDialog("เพิ่มภาควิชา", "รหัสภาควิชา", "ชื่อภาควิชา","คณะ","เลือกคณะ");
        Optional<DialogResult> resultWithDropdown = dialogWithDropdown.showDialog(false, true, options);

        resultWithDropdown.ifPresent(result -> {
            UUID newDepartmentUuid = UUID.randomUUID();
            Faculty faculty = facultyList.findFacultyByName(result.getDropdownValue());
            departmentList.addNewDepartment(newDepartmentUuid,result.getFirstText(), result.getSecondText(), faculty.getFacultyUuid());
            departmentDatasource.writeData(departmentList);
            ObservableList<Department> observableDepartmentList = FXCollections.observableArrayList(departmentList.getDepartments());
            departmentTableView.setItems(observableDepartmentList);
        });
    }



    public void onSaveButtonClick(Department department) {
        String updatedId = idOldDepartmentTextField.getText();
        String updatedName = nameOldDepartmentTextField.getText();

        department.setDepartmentId(updatedId);
        department.setDepartmentName(updatedName);

        departmentDatasource.writeData(departmentList);

        departmentTableView.refresh();

        idOldDepartmentTextField.clear();
        nameOldDepartmentTextField.clear();
    }

    //Navigation Bar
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

}
