package ku.cs.controllers.admin;

import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;
import javafx.util.Pair;
import ku.cs.models.*;
import ku.cs.services.*;

import java.io.IOException;
import java.util.Optional;
import java.util.UUID;

public class AdminAddFacultyController {
    @FXML
    private ImageView KULogoView;
    @FXML
    private Circle circle;
    @FXML
    private Label nameLabel;
    @FXML
    private Label roleLabel;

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

    @FXML
    Button saveButton;

    private Admin admin;

    private AdminListFileDatasource adminListFileDatasource;
    private FacultyListFileDatasource facultyDatasource;
    private DepartmentListFileDatasource departmentDatasource;

    private AdminList adminList;
    private FacultyList facultyList;
    private DepartmentList departmentList;

    private UUID userUuid;

    private CustomDialog addDialog;

    @FXML
    public void initialize() {
        facultyDatasource = new FacultyListFileDatasource("data", "faculty-and-department", "faculty.csv");
        facultyList = facultyDatasource.readData();

        departmentDatasource = new DepartmentListFileDatasource("data", "faculty-and-department", "department.csv");
        departmentList = departmentDatasource.readData();

        adminListFileDatasource = new AdminListFileDatasource("data", "role", "admin.csv");
        adminList = adminListFileDatasource.readData();

        PassData passData = (PassData) FXRouter.getData();
        userUuid = passData.getUserUuid();
        admin = adminList.findAdminByUuid(userUuid);

        MenuUtil menuUtil = new MenuUtil(userUuid);
        menuUtil.setKULogo(KULogoView);
        menuUtil.setUserInfo(circle, nameLabel, roleLabel, admin);
        menuUtil.createContextMenu(circle);

        addDialog = new CustomDialog("เพิ่มคณะ", "ระบุชื่อคณะ", "ระบุรหัสคณะ",null, null);

        showTable();

        facultyTableView.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null) {
                // แสดงข้อมูลใน TextField เมื่อเลือกแถว
                idOldFacultytTextField.setText(newValue.getFacultyId());
                nameOldFacultytTextField.setText(newValue.getFacultyName());
                saveButton.setOnAction(event -> onSaveButtonClick(newValue));

            }
        });

    }

    private void showTable() {
        facultyDatasource = new FacultyListFileDatasource("data", "faculty-and-department", "faculty.csv");
        facultyList = facultyDatasource.readData();

        departmentDatasource = new DepartmentListFileDatasource("data", "faculty-and-department", "department.csv");
        departmentList = departmentDatasource.readData();

        idFacultyColumn.setCellValueFactory(new PropertyValueFactory<>("facultyId"));
        nameFacultyColumn.setCellValueFactory(new PropertyValueFactory<>("facultyName"));
        numDepartmentColumn.setCellValueFactory(new PropertyValueFactory<>("numDepartments"));

        // Create ObservableList
        ObservableList<Faculty> observableFacultyList = FXCollections.observableArrayList(facultyList.getFaculties());

        // Create FilteredList
        FilteredList<Faculty> filteredList = new FilteredList<>(observableFacultyList, p -> true);

//        // Add a listener for search field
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

    @FXML
    public void onAddNewFacultyClick() {
        Optional<DialogResult> result = addDialog.showDialog(false,false,null);
        result.ifPresent(c -> addNewFaculty(c.getFirstText(), c.getSecondText()));
    }

    public void addNewFaculty(String facultyName, String facultyId) {
        UUID newUuid = UUID.randomUUID();
        facultyList.addNewFaculty(newUuid, facultyId, facultyName);
        facultyDatasource.writeData(facultyList);
        showTable();
    }

    public void onSaveButtonClick(Faculty faculty) {
        // Get the updated ID and name from the text fields
        String updatedId = idOldFacultytTextField.getText();
        String updatedName = nameOldFacultytTextField.getText();

        // Update the selected faculty's fields
        faculty.setFacultyId(updatedId);
        faculty.setFacultyName(updatedName);

        // Save the changes to the data source
        facultyDatasource.writeData(facultyList);

        // Refresh the table to show updated data
        showTable();

        faculty = null;
        idOldFacultytTextField.clear();
        nameOldFacultytTextField.clear();
    }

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


}
