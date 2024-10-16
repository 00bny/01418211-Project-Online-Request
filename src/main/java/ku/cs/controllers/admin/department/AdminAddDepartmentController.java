//package ku.cs.controllers.admin.department;
//
//import com.dustinredmond.fxalert.AlertBuilder;
//import com.dustinredmond.fxalert.FXAlert;
//import javafx.beans.property.SimpleStringProperty;
//import javafx.collections.FXCollections;
//import javafx.collections.ObservableList;
//import javafx.collections.transformation.FilteredList;
//import javafx.fxml.FXML;
//import javafx.fxml.FXMLLoader;
//import javafx.scene.control.Alert;
//import javafx.scene.control.TableColumn;
//import javafx.scene.control.TableView;
//import javafx.scene.control.TextField;
//import javafx.scene.control.cell.PropertyValueFactory;
//import javafx.scene.image.Image;
//import javafx.scene.image.ImageView;
//import javafx.scene.paint.ImagePattern;
//import javafx.scene.shape.Circle;
//import ku.cs.models.*;
//import ku.cs.services.DepartmentListFileDatasource;
//import ku.cs.services.FXRouter;
//import ku.cs.services.FacultyListFileDatasource;
//
//import java.io.IOException;
//import java.util.UUID;
//
//public class AdminAddDepartmentController {
//    @FXML
//    private ImageView KULogoImageView;
//    @FXML
//    private Circle profileCircle;
//
//    @FXML
//    private TableView<Department> departmentTableView;
//    @FXML
//    TableColumn<Department, String> idDepartmentColumn;
//    @FXML
//    TableColumn<Department, String> nameDepartmentColumn;
//    @FXML
//    TableColumn<Department, String> nameFacultyColumn;
//    @FXML
//    TextField nameOldFacultyTextField;
//    @FXML
//    TextField nameOldDepartmentTextField;
//    @FXML
//    TextField idOldDepartmentTextField;
//
//    @FXML
//    TextField searchField;
//
//    private FacultyListFileDatasource facultyDatasource;
//    private DepartmentListFileDatasource departmentDatasource;
//
//    private FacultyList facultyList;
//    private DepartmentList departmentList;
//
//    @FXML
//    public void initialize() {
//        Image image = new Image(getClass().getResource("/images/ku-white-logo.png").toString());
//        KULogoImageView.setImage(image);
//
//        Image profile = new Image(getClass().getResource("/images/profile.png").toString());
//        profileCircle.setFill(new ImagePattern(profile));
//
//        facultyDatasource = new FacultyListFileDatasource("data", "faculty-and-department", "faculty.csv");
//        facultyList = facultyDatasource.readData();
//
//        departmentDatasource = new DepartmentListFileDatasource("data", "faculty-and-department", "department.csv");
//        departmentList = departmentDatasource.readData();
//
//        showTable(departmentList);
//
//        // Listener สำหรับเมื่อเลือกแถวใน TableView
//        departmentTableView.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
//            if (newSelection != null) {
//                // นำข้อมูลจากแถวที่เลือกมาแสดงใน TextField
//                idOldDepartmentTextField.setText(newSelection.getDepartmentId());
//                nameOldDepartmentTextField.setText(newSelection.getDepartmentName());
//                Faculty selectedFaculty = facultyList.findFacultyByUuid(newSelection.getFacultyUuid());
//                if (selectedFaculty != null) {
//                    nameOldFacultyTextField.setText(selectedFaculty.getFacultyName());
//                }
//            }
//        });
//    }
//
//    private void showTable(DepartmentList departmentList) {
//        idDepartmentColumn.setCellValueFactory(new PropertyValueFactory<>("departmentId"));
//        nameDepartmentColumn.setCellValueFactory(new PropertyValueFactory<>("departmentName"));
//
//        nameFacultyColumn.setCellValueFactory(cellData -> {
//            UUID facultyUuid = cellData.getValue().getFacultyUuid();
//            Faculty faculty = facultyList.findFacultyByUuid(facultyUuid);
//            String facultyName = faculty.getFacultyName();
//            return new SimpleStringProperty(facultyName);
//        });
//
//        departmentTableView.getItems().clear();
//
//        for (Department d : departmentList.getDepartments()) {
//            departmentTableView.getItems().add(d);
//        }
//
//        // Create ObservableList
//        ObservableList<Department> observableDepartmentList = FXCollections.observableArrayList(departmentList.getDepartments());
//
//        // Create FilteredList
//        FilteredList<Department> filteredList = new FilteredList<>(observableDepartmentList, p -> true);
//
//        // Add a listener for search field
//        searchField.textProperty().addListener((observable, oldValue, newValue) -> {
//            filteredList.setPredicate(department -> {
//                if (newValue == null || newValue.isEmpty()) {
//                    return true;
//                }
//
//                String lowerCaseFilter = newValue.toLowerCase();
//
//                if (department.getDepartmentId().toLowerCase().contains(lowerCaseFilter)) {
//                    return true; // Match department ID
//                } else if (department.getDepartmentName().toLowerCase().contains(lowerCaseFilter)) {
//                    return true; // Match department name
//                } else if (facultyList.findFacultyByUuid(department.getFacultyUuid()).getFacultyName().toLowerCase().contains(lowerCaseFilter)) {
//                    return true; // Match faculty name
//                }
//                return false;
//            });
//        });
//
//        // Bind filtered list to TableView
//        departmentTableView.setItems(filteredList);
//    }
//
//    @FXML
//    public void onButtonDashboardClick() {
//        try {
//            FXRouter.goTo("dashboard");
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        }
//    }
//
//    @FXML
//    public void onButtonManageUserClick() {
//        try {
//            FXRouter.goTo("admin-manage-user");
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        }
//    }
//
//    @FXML
//    public void onButtonAddFacultyClick() {
//        try {
//            FXRouter.goTo("admin-add-faculty");
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        }
//    }
//
//    @FXML
//    public void onButtonAddDepartmentClick() {
//        try {
//            FXRouter.goTo("admin-add-department");
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        }
//    }
//
//    @FXML
//    public void onButtonManageOfficerTeacherClick() {
//        try {
//            FXRouter.goTo("admin-manage-officer-teacher");
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        }
//    }
//
//    @FXML
//    public void onButtonSettingClick() {
//        try {
//            FXRouter.goTo("setting");
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        }
//    }
//
//    @FXML
//    public void onAddNewDepartmentClick() {
//        try {
//            AlertBuilder alert = new AlertBuilder(Alert.AlertType.NONE);
//            alert.withContent(FXMLLoader.load(getClass().getResource("/ku/cs/views/admin-pop-up-add-department.fxml")));
//            alert.show();
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        }
//    }
//}
