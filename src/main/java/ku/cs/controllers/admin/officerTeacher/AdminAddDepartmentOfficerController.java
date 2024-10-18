package ku.cs.controllers.admin.officerTeacher;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;
import ku.cs.models.*;
import ku.cs.services.*;

import java.io.IOException;
import java.util.UUID;

public class AdminAddDepartmentOfficerController {
    @FXML
    private ImageView KULogoView;
    @FXML
    private Circle circle;
    @FXML
    private Label nameLabel;
    @FXML
    private Label roleLabel;

    @FXML
    private Circle profileNewUserCircle;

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
        adminListFileDatasource = new AdminListFileDatasource("data", "role", "admin.csv");
        adminList = adminListFileDatasource.readData();

        PassData passData = (PassData) FXRouter.getData();
        userUuid = passData.getUserUuid();
        admin = adminList.findAdminByUuid(userUuid);

        MenuUtil menuUtil = new MenuUtil(userUuid);
        menuUtil.setKULogo(KULogoView);
        menuUtil.setUserInfo(circle, nameLabel, roleLabel, admin);
        menuUtil.createContextMenu(circle);
    }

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

    @FXML
    public void onButtonBackClick() {
        try {
            FXRouter.goTo("admin-manage-officer-teacher",new PassData(userUuid));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

}
