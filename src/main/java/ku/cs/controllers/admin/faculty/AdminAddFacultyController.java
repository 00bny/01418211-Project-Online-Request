package ku.cs.controllers.admin.faculty;

import com.dustinredmond.fxalert.AlertBuilder;
import com.dustinredmond.fxalert.FXAlert;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Alert;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;
import javafx.stage.StageStyle;
import ku.cs.models.Faculty;
import ku.cs.models.FacultyList;
import ku.cs.services.FXRouter;
import ku.cs.services.FacultyListFileDatasource;

import java.io.IOException;

public class AdminAddFacultyController {
    @FXML
    private ImageView KULogoImageView;
    @FXML
    private Circle profileCircle;

    @FXML
    private TableView<Faculty> facultyTableView;

    @FXML
    TableColumn<Faculty, String> idFacultyColumn;
    @FXML
    TableColumn<Faculty, String> nameFacultyColumn;
    @FXML
    TableColumn<Faculty, String> numDepartmentColumn;

    private FacultyListFileDatasource facultyDatasource;
    private FacultyList facultyList;

    @FXML
    public void initialize() {
        Image image = new Image(getClass().getResource("/images/ku-white-logo.png").toString());
        KULogoImageView.setImage(image);

        Image profile = new Image(getClass().getResource("/images/profile.png").toString());
        profileCircle.setFill(new ImagePattern(profile));

        facultyDatasource = new FacultyListFileDatasource("data", "faculty-and-department", "faculty.csv");
        facultyList = facultyDatasource.readData();

        showTable(facultyList);
    }

    private void showTable(FacultyList facultyList){
        idFacultyColumn.setCellValueFactory(new PropertyValueFactory<>("facultyId"));
        nameFacultyColumn.setCellValueFactory(new PropertyValueFactory<>("facultyName"));

        numDepartmentColumn.setCellValueFactory(new PropertyValueFactory<>("numDepartment"));

        facultyTableView.getItems().clear();

        for(Faculty faculty: facultyList.getFaculties()) {
            facultyTableView.getItems().add(faculty);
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

    @FXML
    public void onButtonSettingClick() {
        try {
            FXRouter.goTo("setting");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void onAddNewFacultyClick() {
        try {
            AlertBuilder alert = new AlertBuilder(Alert.AlertType.NONE);
            alert.withContent(FXMLLoader.load(getClass().getResource("/ku/cs/views/admin-pop-up-add-faculty.fxml")));
            alert.show();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

}
