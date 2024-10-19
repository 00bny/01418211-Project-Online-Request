package ku.cs.controllers.admin.officerTeacher;

import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;
import javafx.fxml.FXML;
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
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Map;
import java.util.UUID;

public class AdminManageOfficerTeacherController {
    @FXML
    private ImageView KULogoView;
    @FXML
    private Circle circle;
    @FXML
    private Label roleLabel;
    @FXML
    private Label nameLabel;

    @FXML
    private TextField searchField;
    @FXML
    private MenuButton filterByFacultyMenuButton;
    @FXML
    private MenuButton filterBydepartmentMenuButton;

    @FXML
    private MenuButton addNewAccountMenuButton;

    @FXML
    private Label selectedNameLabel;
    @FXML
    private Label userNameLabel;
    @FXML
    private Label emailLabel;
    @FXML
    private Label facultyLabel;
    @FXML
    private Label departmentLabel;
    @FXML
    private Label selectedRoleLabel;
    @FXML
    private Circle profileUserCircle;

    @FXML
    private TableView<User> officerTeacherTableView;
    @FXML
    TableColumn<User, String> userNameColumn;
    @FXML
    TableColumn<User, String> nameColumn;
    @FXML
    TableColumn<User, String> roleColumn;
    @FXML
    TableColumn<User, String> facultyColumn;
    @FXML
    TableColumn<User, String> departmentColumn;

    private User selectedUser;
    private UserList userList;
    private Admin admin;
    private AdminList adminList;

    private AdminListFileDatasource adminListFileDatasource;
    private FacultyListFileDatasource facultyDatasource;
    private DepartmentListFileDatasource departmentDatasource;

    private FacultyList facultyList;
    private DepartmentList departmentList;

    private UUID userUuid;
    private CustomAlert errorAlert;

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

        errorAlert = new CustomAlert(Alert.AlertType.ERROR);
        userList = new UserList();
        showTable(userList);

        selectedNameLabel.setVisible(false);
        selectedNameLabel.setVisible(false);
        userNameLabel.setVisible(false);
        selectedRoleLabel.setVisible(false);
        emailLabel.setVisible(false);
        facultyLabel.setVisible(false);
        departmentLabel.setVisible(false);

        officerTeacherTableView.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null) {
                selectedNameLabel.setVisible(true);
                selectedNameLabel.setVisible(true);
                userNameLabel.setVisible(true);
                selectedRoleLabel.setVisible(true);
                emailLabel.setVisible(true);
                facultyLabel.setVisible(true);
                departmentLabel.setVisible(true);

                selectedUser = newValue;
                selectedNameLabel.setText(newValue.getName());
                userNameLabel.setText(newValue.getUsername());
                selectedRoleLabel.setText(newValue.getRole());

                File profilePictureFile = new File(newValue.getProfile());
                Image userPicture = new Image(profilePictureFile.toURI().toString());
                profileUserCircle.setFill(new ImagePattern(userPicture));

                if(newValue instanceof Student) {
                    emailLabel.setText(((Student)newValue).getEmail());
                    Faculty faculty = facultyList.findFacultyByUuid(((Student)newValue).getFacultyUuid());
                    facultyLabel.setText(faculty.getFacultyName());
                    Department department = departmentList.findDepartmentByUuid(((Student)newValue).getDepartmentUuid());
                    departmentLabel.setText(department.getDepartmentName());
                }else if(newValue instanceof Advisor) {
                    emailLabel.setText(((Advisor)newValue).getEmail());
                    Faculty faculty = facultyList.findFacultyByUuid(((Advisor)newValue).getFacultyUuid());
                    facultyLabel.setText(faculty.getFacultyName());
                    Department department = departmentList.findDepartmentByUuid(((Advisor)newValue).getDepartmentUuid());
                    departmentLabel.setText(department.getDepartmentName());
                }else if(newValue instanceof DepartmentOfficer) {
                    emailLabel.setText(((DepartmentOfficer)newValue).getEmail());
                    Faculty faculty = facultyList.findFacultyByUuid(((DepartmentOfficer)newValue).getFacultyUuid());
                    facultyLabel.setText(faculty.getFacultyName());
                    Department department = departmentList.findDepartmentByUuid(((DepartmentOfficer)newValue).getDepartmentUuid());
                    departmentLabel.setText(department.getDepartmentName());
                }else if(newValue instanceof FacultyOfficer) {
                    emailLabel.setText(((FacultyOfficer)newValue).getEmail());
                    Faculty faculty = facultyList.findFacultyByUuid(((FacultyOfficer)newValue).getFacultyUuid());
                    facultyLabel.setText(faculty.getFacultyName());
                    departmentLabel.setText("-");
                }
            }
        });

        setupAddNewAccountMenuButton();
    }

    private void showTable(UserList userList) {
        userNameColumn.setCellValueFactory(new PropertyValueFactory<>("username"));
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        roleColumn.setCellValueFactory(new PropertyValueFactory<>("role"));

        userNameColumn.setCellValueFactory(cellData -> {
            String username = cellData.getValue().getUsername();
            if (!username.equals("null")) {
                return new SimpleStringProperty(username);
            }
            return new SimpleStringProperty("-");
        });


        facultyColumn.setCellValueFactory(cellData -> {
            UUID userUuid = cellData.getValue().getUuid();
            User user = userList.findUserByUuid(userUuid);
            String facultyName = "";
            if (user != null) {
                if(user instanceof Student) {
                    UUID facultyUuid = ((Student)user).getFacultyUuid();
                    facultyName = facultyList.findFacultyByUuid(facultyUuid).getFacultyName();
                }else if(user instanceof Advisor) {
                    UUID facultyUuid = ((Advisor)user).getFacultyUuid();
                    facultyName = facultyList.findFacultyByUuid(facultyUuid).getFacultyName();
                }else if(user instanceof DepartmentOfficer) {
                    UUID facultyUuid = ((DepartmentOfficer)user).getFacultyUuid();
                    facultyName = facultyList.findFacultyByUuid(facultyUuid).getFacultyName();
                }else if(user instanceof FacultyOfficer) {
                    UUID facultyUuid = ((FacultyOfficer)user).getFacultyUuid();
                    facultyName = facultyList.findFacultyByUuid(facultyUuid).getFacultyName();
                }
                return new SimpleStringProperty(facultyName);
            }
            return new SimpleStringProperty("");
        });

        departmentColumn.setCellValueFactory(cellData -> {
            UUID userUuid = cellData.getValue().getUuid();
            User user = userList.findUserByUuid(userUuid);
            String departmentName = "";
            if (user != null) {
                if(user instanceof Student) {
                    UUID departmentUuid = ((Student)user).getDepartmentUuid();
                    departmentName = departmentList.findDepartmentByUuid(departmentUuid).getDepartmentName();
                }else if(user instanceof Advisor) {
                    UUID departmentUuid = ((Advisor)user).getDepartmentUuid();
                    departmentName = departmentList.findDepartmentByUuid(departmentUuid).getDepartmentName();
                }else if(user instanceof DepartmentOfficer) {
                    UUID departmentUuid = ((DepartmentOfficer)user).getDepartmentUuid();
                    departmentName = departmentList.findDepartmentByUuid(departmentUuid).getDepartmentName();
                }else if(user instanceof FacultyOfficer) {
                    departmentName = "-";
                }
                return new SimpleStringProperty(departmentName);
            }
            return new SimpleStringProperty("");
        });

        ArrayList<User> allUsers = userList.readUser();
        userList.sort(new UserNameComparator());

        ObservableList<User> observableUsers = FXCollections.observableArrayList(
                allUsers.stream().filter(user -> !user.getRole().equals("ผู้ดูแลระบบ") && !user.getRole().equals("นักศึกษา")).toList()
        );

        FilteredList<User> filteredData = new FilteredList<>(observableUsers, p -> true);

        final ObjectProperty<Faculty> selectedFaculty = new SimpleObjectProperty<>(null);
        final ObjectProperty<Department> selectedDepartment = new SimpleObjectProperty<>(null);

        filterByFacultyMenuButton.getItems().clear();
        filterBydepartmentMenuButton.setDisable(true);

        MenuItem allItemFac = new MenuItem("ทั้งหมด");
        allItemFac.setOnAction(all -> {
            searchField.clear();
            selectedFaculty.set(null);
            selectedDepartment.set(null);
            filterByFacultyMenuButton.setText("ทั้งหมด");
            filterBydepartmentMenuButton.setDisable(true);
            updatePredicate(filteredData, null, null, searchField.getText());
        });
        filterByFacultyMenuButton.getItems().add(allItemFac);

        for (Faculty faculty : facultyList.getFaculties()) {
            String shownFacultyName = faculty.getFacultyName();
            MenuItem menuItem = new MenuItem(shownFacultyName);

            menuItem.setOnAction(fac -> {
                searchField.clear();
                selectedFaculty.set(faculty);
                selectedDepartment.set(null);
                filterByFacultyMenuButton.setText(shownFacultyName);

                filterBydepartmentMenuButton.setText("ภาควิชา");
                filterBydepartmentMenuButton.setDisable(false);
                filterBydepartmentMenuButton.getItems().clear();

                MenuItem allItemDep = new MenuItem("ทั้งหมด");
                allItemDep.setOnAction(all -> {
                    searchField.clear();
                    selectedDepartment.set(null);
                    filterBydepartmentMenuButton.setText("ทั้งหมด");
                    updatePredicate(filteredData, selectedFaculty.get(), null, searchField.getText());
                });
                filterBydepartmentMenuButton.getItems().add(allItemDep);

                for (Department department : departmentList.getDepartments()) {
                    if (department.getFacultyUuid().equals(faculty.getFacultyUuid())) {
                        String shownDepartmentName = department.getDepartmentName();
                        MenuItem menuItemDep = new MenuItem(shownDepartmentName);

                        menuItemDep.setOnAction(dep -> {
                            searchField.clear();
                            selectedDepartment.set(department);
                            filterBydepartmentMenuButton.setText(shownDepartmentName);
                            updatePredicate(filteredData, selectedFaculty.get(), selectedDepartment.get(), searchField.getText());
                        });
                        filterBydepartmentMenuButton.getItems().add(menuItemDep);
                    }
                }

                updatePredicate(filteredData, selectedFaculty.get(), null, searchField.getText());
            });

            filterByFacultyMenuButton.getItems().add(menuItem);
        }

        searchField.textProperty().addListener((observable, oldValue, newValue) -> {
            updatePredicate(filteredData, selectedFaculty.get(), selectedDepartment.get(), newValue);
        });

        officerTeacherTableView.setItems(filteredData);
    }

    private void updatePredicate(FilteredList<User> filteredData, Faculty faculty, Department department, String searchText) {
        filteredData.setPredicate(user -> {
            if (faculty != null) {
                if (user instanceof Student) {
                    if (!((Student) user).getFacultyUuid().equals(faculty.getFacultyUuid())) {
                        return false;
                    }
                } else if (user instanceof Advisor) {
                    if (!((Advisor) user).getFacultyUuid().equals(faculty.getFacultyUuid())) {
                        return false;
                    }
                } else if (user instanceof FacultyOfficer) {
                    if (!((FacultyOfficer) user).getFacultyUuid().equals(faculty.getFacultyUuid())) {
                        return false;
                    }
                }
            }

            if (department != null) {
                if (user instanceof Student) {
                    if (!((Student) user).getDepartmentUuid().equals(department.getDepartmentUuid())) {
                        return false;
                    }
                } else if (user instanceof Advisor) {
                    if (!((Advisor) user).getDepartmentUuid().equals(department.getDepartmentUuid())) {
                        return false;
                    }
                } else if (user instanceof DepartmentOfficer) {
                    if (!((DepartmentOfficer) user).getDepartmentUuid().equals(department.getDepartmentUuid())) {
                        return false;
                    }
                }
            }

            if (searchText != null && !searchText.isEmpty()) {
                if (user.getName().toLowerCase().contains(searchText)) {
                    return true;
                }
                return false;
            }

            return true;
        });
    }


    private void setupAddNewAccountMenuButton() {
        MenuItem addTeacherItem = new MenuItem("อาจารย์");
        MenuItem addFacultyOfficerItem = new MenuItem("เจ้าหน้าที่คณะ");
        MenuItem addDepartmentOfficerItem = new MenuItem("เจ้าหน้าที่ภาควิชา");

        addTeacherItem.setOnAction(event -> {
            try {
                FXRouter.goTo("admin-add-teacher",new PassData(userUuid));
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        });

        addFacultyOfficerItem.setOnAction(event -> {
            try {
                FXRouter.goTo("admin-add-faculty-officer",new PassData(userUuid));
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        });

        addDepartmentOfficerItem.setOnAction(event -> {
            try {
                FXRouter.goTo("admin-add-officer-teacher",new PassData(userUuid));
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        });

        addNewAccountMenuButton.getItems().addAll(addTeacherItem, addFacultyOfficerItem, addDepartmentOfficerItem);
    }

    @FXML
    public void onButtonGoToEditPageClick() {
        if (selectedUser != null) {
            try {
                FXRouter.goTo("admin-edit-officer-teacher", new PassData(userUuid ,selectedUser.getUuid()));
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        } else {
            errorAlert.showAlert("Error", "กรุณาเลือกผู้ใช้งานเพื่อแก้ไข");
        }
    }

    //Navigation bar
    @FXML
    public void onButtonDashboardClick() {
        try {
            FXRouter.goTo("dashboard",new PassData(userUuid));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void onButtonManageUserClick() {
        try {
            FXRouter.goTo("admin-manage-user",new PassData(userUuid));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void onButtonManageFacultyClick() {
        try {
            FXRouter.goTo("admin-add-faculty",new PassData(userUuid));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void onButtonManageDepartmentClick() {
        try {
            FXRouter.goTo("admin-add-department",new PassData(userUuid));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void onButtonManageOfficerTeacherClick() {
        try {
            FXRouter.goTo("admin-manage-officer-teacher",new PassData(userUuid));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

}