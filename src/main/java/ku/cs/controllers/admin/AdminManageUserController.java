package ku.cs.controllers.admin;

import javafx.beans.property.SimpleStringProperty;
import javafx.fxml.FXML;
import javafx.scene.control.MenuButton;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;
import ku.cs.models.*;
import ku.cs.services.*;

import java.io.IOException;
import java.time.LocalDateTime;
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
    private TextField searchfield;

    private UserList userList;
//    private AdvisorListFileDatasource advisorListFileDatasource;
//    private DepartmentOfficerListFileDatasource departmentOfficerListFileDatasource;
//    private FacultyOfficerListFileDatasource facultyOfficerListFileDatasource;
//    private StudentListFileDatasource studentListFileDatasource;
//
//    private AdvisorList advisorList;
//    private DepartmentOfficerList departmentOfficerList;
//    private FacultyOfficerList facultyOfficerList;
//    private StudentList studentList;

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
        userList.readUser();
        showTable(userList);
    }

    private void showTable(UserList userList) {
        userNameColumn.setCellValueFactory(new PropertyValueFactory<>("userName"));
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        roleColumn.setCellValueFactory(new PropertyValueFactory<>("role"));
        dateColumn.setCellValueFactory(new PropertyValueFactory<>("date"));
        statusColumn.setCellValueFactory(new PropertyValueFactory<>("status"));

        userTableView.getItems().clear();

        for (User user : userList.getUsers()) {
            userTableView.getItems().add(user);
        }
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
