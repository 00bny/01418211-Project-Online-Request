package ku.cs.controllers.admin;

import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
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
    private MenuButton filterByRoleMenuButton;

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
    private TableColumn<User, String> picImageColumn;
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

        blockButton.setVisible(false);
        unblockButton.setVisible(false);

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

                blockButton.setVisible(true);
                unblockButton.setVisible(true);

                blockButton.setOnAction(event -> {
                    newValue.setStatus("ถูกระงับ");
                    statusLabel.setText("ถูกระงับ");
                    userList.writeUser(userList);
                    userTableView.refresh();
                    if (newValue.getStatus().equals("ถูกระงับ")) {
                        blockButton.setDisable(true);
                        unblockButton.setDisable(false);
                    }
                });

                unblockButton.setOnAction(event -> {
                    newValue.setStatus("ใช้งานได้");
                    statusLabel.setText("ใช้งานได้");
                    userList.writeUser(userList);
                    userTableView.refresh();
                    if (newValue.getStatus().equals("ใช้งานได้")) {
                        blockButton.setDisable(false);
                        unblockButton.setDisable(true);
                    }
                });

                if (newValue.getStatus().equals("ถูกระงับ")) {
                    blockButton.setDisable(true);
                    unblockButton.setDisable(false);
                } else if (newValue.getStatus().equals("ใช้งานได้")) {
                    blockButton.setDisable(false);
                    unblockButton.setDisable(true);
                }

            }
      });
    }

    private void showTable(UserList userList) {
        picImageColumn.setCellValueFactory(new PropertyValueFactory<>("profile"));
        picImageColumn.setCellFactory(column -> {
            return new TableCell<User, String>() { // ต้องเปลี่ยนประเภทของ TableCell ให้ตรงกับประเภทของค่าที่ดึงมา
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

        final ObjectProperty<String> selectedRole = new SimpleObjectProperty<>(null);


        filterByRoleMenuButton.getItems().clear();

        MenuItem allItemFac = new MenuItem("บทบาททั้งหมด");
        allItemFac.setOnAction(all -> {
            searchField.clear();
            selectedRole.set(null);
            filterByRoleMenuButton.setText("บทบาททั้งหมด");
            updatePredicate(filteredData, null, searchField.getText());
        });
        filterByRoleMenuButton.getItems().add(allItemFac);

        ArrayList<String> roles = new ArrayList<>();
        roles.add("นักศึกษา");
        roles.add("อาจารย์ที่ปรึกษา");
        roles.add("เจ้าหน้าที่ภาควิชา");
        roles.add("เจ้าหน้าที่คณะ");

        for(String role : roles) {
            MenuItem menuItem = new MenuItem(role);

            menuItem.setOnAction(fac -> {
                searchField.clear();
                selectedRole.set(role);
                filterByRoleMenuButton.setText(role);
                updatePredicate(filteredData, selectedRole.get(), searchField.getText());
            });

            filterByRoleMenuButton.getItems().add(menuItem);
        }

        searchField.textProperty().addListener((observable, oldValue, newValue) -> {
            updatePredicate(filteredData, selectedRole.get(), newValue);
        });

        userTableView.setItems(filteredData);
    }


    private void updatePredicate(FilteredList<User> filteredData, String role, String searchText) {
        filteredData.setPredicate(user -> {
            boolean rol = true;
            boolean search = true;

            if(role != null && !user.getRole().equals(role)) {
                rol = false;
            }

            if (searchText != null && !searchText.isEmpty()) {
                if (!user.getName().toLowerCase().contains(searchText)) {
                    search = false;
                }
            }

            return rol && search;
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
