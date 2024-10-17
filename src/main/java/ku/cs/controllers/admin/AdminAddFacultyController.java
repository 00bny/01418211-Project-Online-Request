package ku.cs.controllers.admin;

import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;
import javafx.util.Pair;
import ku.cs.models.*;
import ku.cs.services.CustomDialog;
import ku.cs.services.DepartmentListFileDatasource;
import ku.cs.services.FXRouter;
import ku.cs.services.FacultyListFileDatasource;

import java.io.IOException;
import java.util.Optional;
import java.util.UUID;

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

    @FXML
    Button saveButton;

    private FacultyListFileDatasource facultyDatasource;
    private DepartmentListFileDatasource departmentDatasource;

    private FacultyList facultyList;
    private DepartmentList departmentList;

    private CustomDialog addDialog;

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

        addDialog = new CustomDialog("เพิ่มคณะ", "ระบุชื่อคณะ", "ระบุรหัสคณะ");

        showTable();

//        facultyTableView.getSelectionModel().selectedItemProperty().addListener(new ChangeListener<Faculty>() {
//            @Override
//            public void changed(ObservableValue observable, Faculty oldValue, Faculty newSelectedFaculty) {
//                if (newSelectedFaculty != null) {
//                    try {
//                        selectedFaculty = newSelectedFaculty;
//
//                        idOldFacultytTextField.setText(selectedFaculty.getFacultyId());
//                        nameOldFacultytTextField.setText(selectedFaculty.getFacultyName());
//
//                    } catch (Exception e) {
//                        throw new RuntimeException(e);
//                    }
//                }
//            }
//        });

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
        for(Faculty faculty : filteredList) {
            System.out.println(faculty.getFacultyId());
        }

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
