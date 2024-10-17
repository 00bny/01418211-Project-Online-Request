package ku.cs.controllers.admin.officerTeacher;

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
import ku.cs.services.DepartmentListFileDatasource;
import ku.cs.services.FXRouter;
import ku.cs.services.FacultyListFileDatasource;
import ku.cs.services.MenuUtil;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.ArrayList;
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
    private MenuButton departmentMenuButton;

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

    private UserList userList;
    private Admin admin;
    private AdminList adminList;

    private FacultyListFileDatasource facultyDatasource;
    private DepartmentListFileDatasource departmentDatasource;

    private FacultyList facultyList;
    private DepartmentList departmentList;

    private UUID userUuid;

    private String selectedFaculty = "";

    @FXML
    public void initialize() {
        Image image = new Image(getClass().getResource("/images/ku-white-logo.png").toString());
        KULogoView.setImage(image);

        Image profile = new Image(getClass().getResource("/images/profile.png").toString());
        circle.setFill(new ImagePattern(profile));
//        // find current user login and set the menu bar
//        PassData passData = (PassData) FXRouter.getData();
//        userUuid = passData.getUserUuid();
//        admin = adminList.findAdminByUuid(userUuid);
//
//        MenuUtil menuUtil = new MenuUtil(userUuid);
//        menuUtil.setKULogo(KULogoView);
//        menuUtil.setUserInfo(circle, nameLabel, roleLabel, admin);
//        menuUtil.createContextMenu(circle);

        facultyDatasource = new FacultyListFileDatasource("data", "faculty-and-department", "faculty.csv");
        facultyList = facultyDatasource.readData();

        departmentDatasource = new DepartmentListFileDatasource("data", "faculty-and-department", "department.csv");
        departmentList = departmentDatasource.readData();

        userList = new UserList();
        showTable(userList);

        officerTeacherTableView.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null) {
                selectedNameLabel.setText(newValue.getName());
                userNameLabel.setText(newValue.getUsername());
                selectedRoleLabel.setText(newValue.getRole());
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

//        searchFilterByFacultyMenuButton(facultyList);
    }

    private void showTable(UserList userList) {
        userNameColumn.setCellValueFactory(new PropertyValueFactory<>("username"));
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        roleColumn.setCellValueFactory(new PropertyValueFactory<>("role"));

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
            return new SimpleStringProperty(""); // Return empty string if student is not found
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
            return new SimpleStringProperty(""); // Return empty string if student is not found
        });

        ArrayList<User> allUsers = userList.readUser();

        ObservableList<User> observableUsers = FXCollections.observableArrayList(
                allUsers.stream().filter(user -> !user.getRole().equals("นักศึกษา") && !user.getRole().equals("ผู้ดูแลระบบ")).toList()
        );

//        if (filterByFacultyMenuButton.getText().equals("คณะ")) {
//            observableUsers.addAll(userList.getUsers());
//        }
//        else {
//            String facultyName = selectedFaculty;  // ใช้ selectedFaculty ซึ่งอัปเดตไว้แล้ว
//            for (User user : userList.getUsers()) {
//                String userFaculty = "";  // ประกาศตัวแปรเพื่อเก็บคณะของผู้ใช้แต่ละคน
//                if (user instanceof Student) {
//                    userFaculty = facultyList.findFacultyByUuid(((Student) user).getFacultyUuid()).getFacultyName();
//                } else if (user instanceof Advisor) {
//                    userFaculty = facultyList.findFacultyByUuid(((Advisor) user).getFacultyUuid()).getFacultyName();
//                } else if (user instanceof DepartmentOfficer) {
//                    userFaculty = facultyList.findFacultyByUuid(((DepartmentOfficer) user).getFacultyUuid()).getFacultyName();
//                } else if (user instanceof FacultyOfficer) {
//                    userFaculty = facultyList.findFacultyByUuid(((FacultyOfficer) user).getFacultyUuid()).getFacultyName();
//                }
//
//                if (userFaculty.equals(facultyName)) {
//                    observableUsers.add(user);
//                }
//            }
//        }

        FilteredList<User> filteredData = new FilteredList<>(observableUsers, p -> true);

        departmentMenuButton.setDisable(true);
        filterByFacultyMenuButton.getItems().clear();

        for (Faculty faculty : facultyList.getFaculties()) {
            String shownFacultyName = faculty.getFacultyName();
            MenuItem menuItem = new MenuItem(shownFacultyName);

            menuItem.setOnAction(fac -> {
                filterByFacultyMenuButton.setText(shownFacultyName);

                departmentMenuButton.setText("ภาควิชา");
                departmentMenuButton.setDisable(false);
                departmentMenuButton.getItems().clear();

                MenuItem allItemDec = new MenuItem("ทั้งหมด");
                allItemDec.setOnAction(all -> {
                    filteredData.setPredicate(user -> {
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
                    departmentMenuButton.setText("ทั้งหมด");
                    officerTeacherTableView.refresh();
                });
                departmentMenuButton.getItems().add(allItemDec);

                for (Department department : departmentList.getDepartments()) {
                    if (department.getFacultyUuid().equals(faculty.getFacultyUuid())) {
                        String shownDepartmentName = department.getDepartmentName();
                        MenuItem menuItemDep = new MenuItem(shownDepartmentName);

                        menuItemDep.setOnAction(dep -> {
                            departmentMenuButton.setText(shownDepartmentName);
                            filteredData.setPredicate(user -> {
                                if (user instanceof Advisor) {
                                    Advisor advisor = (Advisor) user;
                                    return advisor.getDepartmentUuid().equals(department.getDepartmentUuid());
                                }
                                return false;
                            });
                            officerTeacherTableView.refresh();
                        });
                        departmentMenuButton.getItems().add(menuItemDep);
                    }
                }

                filteredData.setPredicate(user -> {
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
                officerTeacherTableView.refresh();
            });

            filterByFacultyMenuButton.getItems().add(menuItem);
        }

        MenuItem allItemFac = new MenuItem("ทั้งหมด");
        allItemFac.setOnAction(all -> {
            departmentMenuButton.setDisable(true);
            filterByFacultyMenuButton.setText("ทั้งหมด");
            filteredData.setPredicate(user -> true);
            officerTeacherTableView.refresh();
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

        sortedData.comparatorProperty().bind(officerTeacherTableView.comparatorProperty());

        officerTeacherTableView.getItems().clear();
        officerTeacherTableView.setItems(sortedData);
    }

    private void searchFilterByFacultyMenuButton(FacultyList facultyList) {
        filterByFacultyMenuButton.getItems().clear();
        for (Faculty faculty : facultyList.getFaculties()) {
            String shownFacultyName = faculty.getFacultyName();
            MenuItem menuItem = new MenuItem(shownFacultyName);
            menuItem.setOnAction(e -> {
                filterByFacultyMenuButton.setText(shownFacultyName);
                selectedFaculty = shownFacultyName; // อัปเดตคณะที่ถูกเลือก
                officerTeacherTableView.refresh();  // รีเฟรชตารางเพื่อตรวจสอบการกรองข้อมูลใหม่
            });
            filterByFacultyMenuButton.getItems().add(menuItem);
        }
    }

    @FXML
    public void onButtonGoToEditOfficerTeacherPageClick() {
        try {
            FXRouter.goTo("admin-edit-officer-teacher");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

//Navigation bar
    @FXML
    public void onButtonSettingClick() {
        try {
            FXRouter.goTo("setting");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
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

}