package ku.cs.controllers.admin;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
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
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.UUID;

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

    @FXML
    private TextField searchField;

    private UserList userList;

    @FXML
    public void initialize() {
        Image image = new Image(getClass().getResource("/images/ku-white-logo.png").toString());
        KULogoImageView.setImage(image);

        Image profile = new Image(getClass().getResource("/images/profile.png").toString());
        profileCircle.setFill(new ImagePattern(profile));
        profileUserCircle.setFill(new ImagePattern(profile));

//        advisorListFileDatasource = new AdvisorListFileDatasource("data","role","advisor.csv");
//        advisorList = advisorListFileDatasource.readData();
//
//        departmentOfficerListFileDatasource = new DepartmentOfficerListFileDatasource("data","role","department-officer.csv");
//        departmentOfficerList = departmentOfficerListFileDatasource.readData();
//
//        facultyOfficerListFileDatasource = new FacultyOfficerListFileDatasource("data","role","faculty-officer.csv");
//        facultyOfficerList = facultyOfficerListFileDatasource.readData();
//
//        studentListFileDatasource = new StudentListFileDatasource("data","role","student.csv");
//        studentList = studentListFileDatasource.readData();

        userList = new UserList();
        showTable(userList);
    }

    private void showTable(UserList userList) {
        userNameColumn.setCellValueFactory(new PropertyValueFactory<>("username"));
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        roleColumn.setCellValueFactory(new PropertyValueFactory<>("role"));
        dateColumn.setCellValueFactory(new PropertyValueFactory<>("date"));
        statusColumn.setCellValueFactory(new PropertyValueFactory<>("status"));

        // Clear existing items
        userTableView.getItems().clear();

        // Read all users from different lists
        ArrayList<User> allUsers = userList.readUser();

        // Create an ObservableList from the ArrayList
        ObservableList<User> observableUsers = FXCollections.observableArrayList(allUsers);

        // Set items to the table
        userTableView.setItems(observableUsers);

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
