package ku.cs.controllers.departmentOfficer;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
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
import java.util.UUID;

public class DepartmentOfficerManageApproverController {
    @FXML private ImageView KULogoView;
    @FXML private Circle circle;
    @FXML private MenuButton selectPositionMenuButton;
    @FXML private MenuButton changePositionMenuButton;
    @FXML private Label nameLabel;
    @FXML private Label roleLabel;
    @FXML private TextField nameApproverTextField;

    private ApproverList approverList;
    private FacultyList facultyList;
    private DepartmentList departmentList;
    private DepartmentOfficer departmentOfficer;
    private DepartmentOfficerList departmentOfficerList;

    private ApproverListFileDatasource approverDatasource;
    private FacultyListFileDatasource facultyDatasource;
    private DepartmentListFileDatasource departmentDatasource;
    private DepartmentOfficerListFileDatasource departmentOfficerDatasource;

    @FXML private TableView<Approver> approverTableView;
    @FXML TableColumn<Approver, String> nameColumn;
    @FXML TableColumn<Approver, String> positionColumn;
    @FXML TableColumn<Approver, String> facultyColumn;
    @FXML TableColumn<Approver, String> departmentColumn;

    @FXML
    public void initialize() {
        Image image = new Image(getClass().getResource("/images/ku-white-logo.png").toString());
        KULogoView.setImage(image);

        Image profile = new Image(getClass().getResource("/images/profile.png").toString());
        circle.setFill(new ImagePattern(profile));

        approverDatasource = new ApproverListFileDatasource("data", "approver", "approver.csv");
        approverList = approverDatasource.readData();

        facultyDatasource = new FacultyListFileDatasource("data", "faculty-and-department", "faculty.csv");
        facultyList = facultyDatasource.readData();

        departmentDatasource = new DepartmentListFileDatasource("data", "faculty-and-department", "department.csv");
        departmentList = departmentDatasource.readData();

        departmentOfficerDatasource = new DepartmentOfficerListFileDatasource("data", "role", "department-officer.csv");
        departmentOfficerList = departmentOfficerDatasource.readData();

        UUID uuid = FXRouter.getCurrentUserUuid();
        departmentOfficer = departmentOfficerList.findDepartmentOfficerByUuid(uuid);

        nameLabel.setText(departmentOfficer.getName());
        roleLabel.setText(departmentOfficer.getRole());

        showSelectPositionMenuButton(departmentOfficer);
        showChangePositionMenuButton(departmentOfficer);
        showTable(approverList);

        approverTableView.getSelectionModel().selectedItemProperty().addListener(new ChangeListener<Approver>() {
            @Override
            public void changed(ObservableValue observable, Approver oldValue, Approver selectedApprover) {
                if (selectedApprover != null) {
                    try {
                        nameApproverTextField.setText(selectedApprover.getName());
                        changePositionMenuButton.setText(selectedApprover.getPosition());
                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        });

    }

    private void showSelectPositionMenuButton(DepartmentOfficer departmentOfficer) {
        // faculty uuid from the current department officer
        UUID departmentUuid = departmentOfficer.getDepartmentUuid();
        // find department(object) from uuid
        Department department = departmentList.findDepartmentByUuid(departmentUuid);
        String departmentName = department.getDepartmentName();

        // add menuItems to select approver position
        selectPositionMenuButton.getItems().clear();

        MenuItem menuItem1 = new MenuItem("หัวหน้าภาควิชา" + departmentName);
        menuItem1.setOnAction(e -> selectPositionMenuButton.setText("หัวหน้าภาควิชา" + departmentName));

        MenuItem menuItem2 = new MenuItem("รองหัวหน้าภาควิชา" + departmentName);
        menuItem2.setOnAction(e -> selectPositionMenuButton.setText("รองหัวหน้าภาควิชา" + departmentName));

        MenuItem menuItem3 = new MenuItem("รักษาการณ์แทนหัวหน้าภาควิชา" + departmentName);
        menuItem3.setOnAction(e -> selectPositionMenuButton.setText("รักษาการณ์แทนหัวหน้าภาควิชา" + departmentName));

        selectPositionMenuButton.getItems().addAll(menuItem1, menuItem2, menuItem3);
    }

    private void showChangePositionMenuButton(DepartmentOfficer departmentOfficer) {
        // faculty uuid from the current department officer
        UUID departmentUuid = departmentOfficer.getDepartmentUuid();
        // find department(object) from uuid
        Department department = departmentList.findDepartmentByUuid(departmentUuid);
        String departmentName = department.getDepartmentName();

        // add menuItems to select approver position
        changePositionMenuButton.getItems().clear();

        MenuItem menuItem1 = new MenuItem("หัวหน้าภาควิชา" + departmentName);
        menuItem1.setOnAction(e -> changePositionMenuButton.setText("หัวหน้าภาควิชา" + departmentName));

        MenuItem menuItem2 = new MenuItem("รองหัวหน้าภาควิชา" + departmentName);
        menuItem2.setOnAction(e -> changePositionMenuButton.setText("รองหัวหน้าภาควิชา" + departmentName));

        MenuItem menuItem3 = new MenuItem("รักษาการณ์แทนหัวหน้าภาควิชา" + departmentName);
        menuItem3.setOnAction(e -> changePositionMenuButton.setText("รักษาการณ์แทนหัวหน้าภาควิชา" + departmentName));

        changePositionMenuButton.getItems().addAll(menuItem1, menuItem2, menuItem3);
    }

    private void showTable(ApproverList approverList) {
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        positionColumn.setCellValueFactory(new PropertyValueFactory<>("position"));
        facultyColumn.setCellValueFactory(cellData -> {
            UUID facultyUuid = cellData.getValue().getFacultyUuid();
            Faculty faculty = facultyList.findFacultyByUuid(facultyUuid);
            if (faculty != null) {
                String facultyName = faculty.getFacultyName();
                return new SimpleStringProperty(facultyName);
            }
            return new SimpleStringProperty("");
        });
        departmentColumn.setCellValueFactory(cellData -> {
            UUID departmentUuid = cellData.getValue().getDepartmentUuid();
            Department department = departmentList.findDepartmentByUuid(departmentUuid);
            if (department != null) {
                String departmentName = department.getDepartmentName();
                return new SimpleStringProperty(departmentName);
            }
            return new SimpleStringProperty("");
        });

        approverTableView.getItems().clear();
        for (Approver approver : approverList.getApprovers()) {
            if (approver.getDepartmentUuid()!=null && approver.getDepartmentUuid().equals(departmentOfficer.getDepartmentUuid())) {
                approverTableView.getItems().add(approver);
            }
        }
    }

    @FXML
    public void onAddButtonClick() {}
    @FXML
    public void onEditButtonClick() {}

    @FXML
    public void onRequestListMenuButtonClick() {
        try {
            FXRouter.goTo("department-officer-request-list-page");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void onApproverMenuButtonClick() {
        try {
            FXRouter.goTo("department-officer-manage-approver-page");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void onManageStudentMenuButtonClick() {
        try {
            FXRouter.goTo("department-officer-manage-student-page");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML public void onSettingButtonClick() {}
}