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

public class AdminManageUserController {
    @FXML
    private ImageView KULogoImageView;
    @FXML
    private Circle profileCircle;
    @FXML
    private Circle profileUserCircle;

    @FXML
    private MenuButton facultyMenuButton;
    @FXML
    private TextField searchField;

    @FXML
    private Label nameLabel;
    @FXML
    private Label idLabel;
    @FXML
    private Label usernameLabel;
    @FXML
    private Label emailLabel;
    @FXML
    private Label facultyLabel;
    @FXML
    private Label departmentLabel;
    @FXML
    private Label roleLabel;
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
    private TableColumn<User, LocalDateTime> dateColumn;
    @FXML
    private TableColumn<User, String> statusColumn;

    private UserList userList;

    @FXML
    public void initialize() {
        Image image = new Image(getClass().getResource("/images/ku-white-logo.png").toString());
        KULogoImageView.setImage(image);

        Image profile = new Image(getClass().getResource("/images/profile.png").toString());
        profileCircle.setFill(new ImagePattern(profile));
        profileUserCircle.setFill(new ImagePattern(profile));

        userList = new UserList();
        showTable(userList);

        userTableView.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null) {
                nameLabel.setText(newValue.getName());
//                idLabel.setText(newValue.getId());
                usernameLabel.setText(newValue.getUsername());
//                emailLabel.setText(newValue.getEmail());
//                facultyLabel.setText(newValue.getFaculty());
//                departmentLabel.setText(newValue.getDepartment());
                roleLabel.setText(newValue.getRole());
                statusLabel.setText(newValue.getStatus());
            }

            // Check instanceof of select user
//            if (newValue instanceof Department){
//                Department department = (Department) newValue;
//
//                nameLabel.setText(department.getName());
//                idLabel.setText(department.getId());
//                usernameLabel.setText(department.getUsername());
//                emailLabel.setText(department.getEmail());
//                facultyLabel.setText(department.getFaculty());
//                departmentLabel.setText(department.getDepartment());
//                roleLabel.setText(department.getRole());
//                statusLabel.setText(department.getStatus());
//            }
      });
    }

    private void showTable(UserList userList) {
        userNameColumn.setCellValueFactory(new PropertyValueFactory<>("username"));
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        roleColumn.setCellValueFactory(new PropertyValueFactory<>("role"));
        dateColumn.setCellValueFactory(new PropertyValueFactory<>("date"));
        statusColumn.setCellValueFactory(new PropertyValueFactory<>("status"));

        ArrayList<User> allUsers = userList.readUser();

        ObservableList<User> observableUsers = FXCollections.observableArrayList(
                allUsers.stream().filter(user -> !user.getRole().equals("ผู้ดูแลระบบ")).toList()
        );

        FilteredList<User> filteredData = new FilteredList<>(observableUsers, p -> true);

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
    private void handleSciFaculty() {
        facultyMenuButton.setText("คณะวิทยาศาสตร์");
    }

    @FXML
    private void handleEngFaculty() {
        facultyMenuButton.setText("คณะวิศวกรรมศาสตร์");
    }

    @FXML
    private void handleHumFaculty() {
        facultyMenuButton.setText("คณะมนุษยศาสตร์");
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
