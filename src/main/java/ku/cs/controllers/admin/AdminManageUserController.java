package ku.cs.controllers.admin;

import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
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
import java.util.Comparator;
import java.util.UUID;

public class AdminManageUserController {
    @FXML
    private ImageView KULogoView;
    @FXML
    private Circle circle;
    @FXML
    private Label nameLabel;
    @FXML
    private Label roleLabel;

    @FXML
    private TextField searchField;
    @FXML
    private MenuButton filterByFacultyMenuButton;
    @FXML
    private MenuButton filterBydepartmentMenuButton;

    @FXML
    private Circle profileUserCircle;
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
    private Label statusLabel;

    @FXML
    private TableView<User> userTableView;
    @FXML
    private TableColumn<User, String> userNameColumn;
    @FXML
    private TableColumn<User, String> nameColumn;
    @FXML
    private TableColumn<User, String> roleColumn;
    @FXML
    private TableColumn<User, String> dateColumn;
    @FXML
    private TableColumn<User, String> statusColumn;

    @FXML
    private Button blockButton;
    @FXML
    private Button unblockButton;

    private UserList userList;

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

        userList = new UserList();
        showTable(userList);

        selectedNameLabel.setVisible(false);
        selectedNameLabel.setVisible(false);
        userNameLabel.setVisible(false);
        selectedRoleLabel.setVisible(false);
        emailLabel.setVisible(false);
        facultyLabel.setVisible(false);
        departmentLabel.setVisible(false);
        statusLabel.setVisible(false);

        userTableView.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null) {
                selectedNameLabel.setVisible(true);
                selectedNameLabel.setVisible(true);
                userNameLabel.setVisible(true);
                selectedRoleLabel.setVisible(true);
                emailLabel.setVisible(true);
                facultyLabel.setVisible(true);
                departmentLabel.setVisible(true);
                statusLabel.setVisible(true);

                selectedNameLabel.setText(newValue.getName());
                userNameLabel.setText(newValue.getUsername());
                selectedRoleLabel.setText(newValue.getRole());
                statusLabel.setText(newValue.getStatus());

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

                blockButton.setOnAction(event -> {
                    newValue.setStatus("ถูกระงับ");
                    statusLabel.setText("ถูกระงับ");
                    userList.writeUser(userList);
                    userTableView.refresh();
                });

                unblockButton.setOnAction(event -> {
                    newValue.setStatus("ใช้งานได้");
                    statusLabel.setText("ใช้งานได้");
                    userList.writeUser(userList);
                    userTableView.refresh();
                });
            }
      });
    }

    private void showTable(UserList userList) {
        userNameColumn.setCellValueFactory(new PropertyValueFactory<>("username"));
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        roleColumn.setCellValueFactory(new PropertyValueFactory<>("role"));
        statusColumn.setCellValueFactory(new PropertyValueFactory<>("status"));

        dateColumn.setCellValueFactory(cellData -> {
            String dateTime = cellData.getValue().getDate();
            if (!dateTime.equals("null")) {
                return new SimpleStringProperty(dateTime.split("T")[1] + "   " + dateTime.split("T")[0]);
            }
            return new SimpleStringProperty("-");
        });

        userNameColumn.setCellValueFactory(cellData -> {
            String username = cellData.getValue().getUsername();
            if (!username.equals("null")) {
                return new SimpleStringProperty(username);
            }
            return new SimpleStringProperty("-");
        });

        ArrayList<User> allUsers = userList.readUser();
        userList.sort(new UserDateComparator());

        ObservableList<User> observableUsers = FXCollections.observableArrayList(
                allUsers.stream().filter(user -> !user.getRole().equals("ผู้ดูแลระบบ")).toList()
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

        userTableView.setItems(filteredData);
    }

    private void updatePredicate(FilteredList<User> filteredData, Faculty faculty, Department department, String searchText) {
        filteredData.setPredicate(user -> {
            boolean dep = true;
            boolean fac = true;
            boolean search = true;

            if (department != null) {
                if(user instanceof Student){
                    if (!((Student) user).getDepartmentUuid().equals(department.getDepartmentUuid())) {
                        dep = false;
                    }
                } else if (user instanceof Advisor) {
                    if (!((Advisor) user).getDepartmentUuid().equals(department.getDepartmentUuid())) {
                        dep = false;
                    }
                } else if (user instanceof DepartmentOfficer) {
                    if (!((DepartmentOfficer) user).getDepartmentUuid().equals(department.getDepartmentUuid())) {
                        dep = false;
                    }
                }  else if (user instanceof FacultyOfficer) {
                    dep = false;
                }
            }

            if (faculty != null) {
                if(user instanceof Student){
                    if (!((Student) user).getFacultyUuid().equals(faculty.getFacultyUuid())) {
                        fac = false;
                    }
                } else if (user instanceof Advisor) {
                    if (!((Advisor) user).getFacultyUuid().equals(faculty.getFacultyUuid())) {
                        fac = false;
                    }
                } else if (user instanceof DepartmentOfficer) {
                    if (!((DepartmentOfficer) user).getFacultyUuid().equals(faculty.getFacultyUuid())) {
                        fac = false;
                    }
                }else if (user instanceof FacultyOfficer) {
                    if (!((FacultyOfficer) user).getFacultyUuid().equals(faculty.getFacultyUuid())) {
                        fac = false;
                    }
                }
            }

            if (searchText != null && !searchText.isEmpty()) {
                if (!user.getName().toLowerCase().contains(searchText)) {
                    search = false;
                }
            }

            return dep && fac && search;
        });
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
    public void onButtonAddFacultyClick() {
        try {
            FXRouter.goTo("admin-add-faculty",new PassData(userUuid));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void onButtonAddDepartmentClick() {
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
