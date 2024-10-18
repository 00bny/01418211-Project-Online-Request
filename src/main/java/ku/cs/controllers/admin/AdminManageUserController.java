package ku.cs.controllers.admin;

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
    private Label nameMenuLabel;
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
        menuUtil.setUserInfo(circle, nameMenuLabel, roleLabel, admin);
        menuUtil.createContextMenu(circle);
        // --------------------------------------------------- //

        userList = new UserList();
        showTable(userList);

        userTableView.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null) {
                selectedNameLabel.setText(newValue.getName());
                userNameLabel.setText(newValue.getUsername());
                selectedRoleLabel.setText(newValue.getRole());
                statusLabel.setText(newValue.getStatus());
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
        dateColumn.setCellValueFactory(new PropertyValueFactory<>("date"));
        statusColumn.setCellValueFactory(new PropertyValueFactory<>("status"));

        // Handle null values for userNameColumn
        userNameColumn.setCellFactory(column -> new TableCell<User, String>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null || item.trim().isEmpty()) {
                    setText("");
                } else if ("null".equals(item)) {
                    setText("-");
                } else {
                    setText(item);
                }
            }
        });

        // Handle null values for dateColumn
        dateColumn.setCellFactory(column -> new TableCell<User, String>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null || item.trim().isEmpty()) {
                    setText("");
                } else if ("null".equals(item)) {
                    setText("-");
                } else {
                    setText(item);
                }
            }
        });

        ArrayList<User> allUsers = userList.readUser();

        userList.sort(new UserDateComparator());

        ObservableList<User> observableUsers = FXCollections.observableArrayList(
                allUsers.stream().filter(user -> !user.getRole().equals("ผู้ดูแลระบบ")).toList()
        );

        FilteredList<User> filteredData = new FilteredList<>(observableUsers, p -> true);

        filterBydepartmentMenuButton.setDisable(true);
        filterByFacultyMenuButton.getItems().clear();

        for (Faculty faculty : facultyList.getFaculties()) {
            String shownFacultyName = faculty.getFacultyName();
            MenuItem menuItem = new MenuItem(shownFacultyName);

            menuItem.setOnAction(fac -> {
                filterByFacultyMenuButton.setText(shownFacultyName);

                filterBydepartmentMenuButton.setText("ภาควิชา");
                filterBydepartmentMenuButton.setDisable(false);
                filterBydepartmentMenuButton.getItems().clear();

                MenuItem allItemDec = new MenuItem("ทั้งหมด");
                allItemDec.setOnAction(all -> {
                    filteredData.setPredicate(user -> {
                        if (user instanceof Student) {
                            Student student = (Student) user;
                            return student.getFacultyUuid().equals(faculty.getFacultyUuid());
                        }
                        if (user instanceof Advisor) {
                            Advisor advisor = (Advisor) user;
                            return advisor.getFacultyUuid().equals(faculty.getFacultyUuid());
                        }
                        if (user instanceof FacultyOfficer) {
                            FacultyOfficer facultyOfficer = (FacultyOfficer) user;
                            return facultyOfficer.getFacultyUuid().equals(faculty.getFacultyUuid());
                        }
                        return false;
                    });
                    filterBydepartmentMenuButton.setText("ทั้งหมด");
                    userTableView.refresh();
                });
                filterBydepartmentMenuButton.getItems().add(allItemDec);

                for (Department department : departmentList.getDepartments()) {
                    if (department.getFacultyUuid().equals(faculty.getFacultyUuid())) {
                        String shownDepartmentName = department.getDepartmentName();
                        MenuItem menuItemDep = new MenuItem(shownDepartmentName);

                        menuItemDep.setOnAction(dep -> {
                            filterBydepartmentMenuButton.setText(shownDepartmentName);
                            filteredData.setPredicate(user -> {
                                if (user instanceof Advisor) {
                                    Advisor advisor = (Advisor) user;
                                    return advisor.getDepartmentUuid().equals(department.getDepartmentUuid());
                                }
                                if (user instanceof Student) {
                                    Student student = (Student) user;
                                    return student.getDepartmentUuid().equals(department.getDepartmentUuid());
                                }
                                if (user instanceof DepartmentOfficer) {
                                    DepartmentOfficer departmentOfficer = (DepartmentOfficer) user;
                                    return departmentOfficer.getDepartmentUuid().equals(department.getDepartmentUuid());
                                }
                                return false;
                            });
                            userTableView.refresh();
                        });
                        filterBydepartmentMenuButton.getItems().add(menuItemDep);
                    }
                }

                filteredData.setPredicate(user -> {
                    if (user instanceof Student) {
                        Student student = (Student) user;
                        return student.getFacultyUuid().equals(faculty.getFacultyUuid());
                    }
                    if (user instanceof Advisor) {
                        Advisor advisor = (Advisor) user;
                        return advisor.getFacultyUuid().equals(faculty.getFacultyUuid());
                    }
                    if (user instanceof FacultyOfficer) {
                        FacultyOfficer facultyOfficer = (FacultyOfficer) user;
                        return facultyOfficer.getFacultyUuid().equals(faculty.getFacultyUuid());
                    }
                    return false;
                });
                userTableView.refresh();
            });

            filterByFacultyMenuButton.getItems().add(menuItem);
        }

        MenuItem allItemFac = new MenuItem("ทั้งหมด");
        allItemFac.setOnAction(all -> {
            filterBydepartmentMenuButton.setDisable(true);
            filterByFacultyMenuButton.setText("ทั้งหมด");
            filteredData.setPredicate(user -> true);
            userTableView.refresh();
        });
        filterByFacultyMenuButton.getItems().add(allItemFac);

        searchField.textProperty().addListener((observable, oldValue, newValue) -> {
            filteredData.setPredicate(user -> {
                if (newValue == null || newValue.isEmpty()) {
                    return true;
                }

                String lowerCaseFilter = newValue.toLowerCase();

                if (user.getUsername().toLowerCase().contains(lowerCaseFilter)) {
                    return true;
                } else if (user.getName().toLowerCase().contains(lowerCaseFilter)) {
                    return true;
                } else if (user.getRole().toLowerCase().contains(lowerCaseFilter)) {
                    return true;
                } else if (user.getStatus().toLowerCase().contains(lowerCaseFilter)) {
                    return true;
                }
                return false;
            });
        });

        SortedList<User> sortedData = new SortedList<>(filteredData);

        sortedData.comparatorProperty().bind(userTableView.comparatorProperty());

        userTableView.setItems(sortedData);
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
