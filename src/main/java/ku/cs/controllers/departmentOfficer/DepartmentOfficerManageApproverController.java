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
    @FXML private TextField addNameTextField;
    @FXML private TextField addSurnameTextField;
    @FXML private TextField editNameTextField;
    @FXML private TextField editSurnameTextField;

    private Approver selectedApprover;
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

    private UUID userUuid;

    private CustomAlert errorAlert;
    private CustomAlert informationAlert;

    @FXML
    public void initialize() {
        // load the data
        approverDatasource = new ApproverListFileDatasource("data", "approver", "approver.csv");
        approverList = approverDatasource.readData();

        facultyDatasource = new FacultyListFileDatasource("data", "faculty-and-department", "faculty.csv");
        facultyList = facultyDatasource.readData();

        departmentDatasource = new DepartmentListFileDatasource("data", "faculty-and-department", "department.csv");
        departmentList = departmentDatasource.readData();

        departmentOfficerDatasource = new DepartmentOfficerListFileDatasource("data", "role", "department-officer.csv");
        departmentOfficerList = departmentOfficerDatasource.readData();

        // find current user login and set the menu bar
        PassData passData = (PassData) FXRouter.getData();
        userUuid = passData.getUserUuid();
        departmentOfficer = departmentOfficerList.findDepartmentOfficerByUuid(userUuid);

        MenuUtil menuUtil = new MenuUtil(userUuid);
        menuUtil.setKULogo(KULogoView);
        menuUtil.setUserInfo(circle, nameLabel, roleLabel, departmentOfficer);
        menuUtil.createContextMenu(circle);

        // alert initialization
        errorAlert = new CustomAlert(Alert.AlertType.ERROR);
        informationAlert = new CustomAlert(Alert.AlertType.INFORMATION);

        // contents shown in this page
        showSelectPositionMenuButton(departmentOfficer);
        showChangePositionMenuButton(departmentOfficer);
        showTable(approverList);

        approverTableView.getSelectionModel().selectedItemProperty().addListener(new ChangeListener<Approver>() {
            @Override
            public void changed(ObservableValue observable, Approver oldValue, Approver newSelectedApprover) {
                if (newSelectedApprover != null) {
                    try {
                        selectedApprover = newSelectedApprover;

                        String approverName = selectedApprover.getName();
                        editNameTextField.setText(approverName.split(" ")[0]);
                        editSurnameTextField.setText(approverName.split(" ")[1]);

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
    public void onAddButtonClick() {
        if (addNameTextField.getText().isEmpty() || addSurnameTextField.getText().isEmpty() || selectPositionMenuButton.getText().equals("เลือกตำแหน่งของผู้อนุมัติ")) {
            errorAlert.showAlert("Error","กรุณากรอกข้อมูลให้ครบทุกช่อง");
            return;
        }

        if (addNameTextField.getText().contains(" ") || addSurnameTextField.getText().contains(" ")) {
            errorAlert.showAlert("Error", "กรุณากรอกชื่อและนามสกุล โดยไม่มีเว้นวรรค");
            return;
        }

        String name = addNameTextField.getText() + " " + addSurnameTextField.getText();
        String position = selectPositionMenuButton.getText();

        approverList.addNewApprover(UUID.randomUUID(), name, position, departmentOfficer.getFacultyUuid(), departmentOfficer.getDepartmentUuid());
        approverDatasource.writeData(approverList);
        showTable(approverList);

        addNameTextField.clear();
        addSurnameTextField.clear();
        selectPositionMenuButton.setText("เลือกตำแหน่งของผู้อนุมัติ");

        informationAlert.showAlert("Done!", "เพิ่มผู้อนุมัติเรียบร้อยแล้ว");
    }

    @FXML
    public void onEditButtonClick() {
        if (selectedApprover == null) {
            errorAlert.showAlert("Error","กรุณาเลือกผู้อนุมัติจากตารางก่อนแก้ไขข้อมูล");
            return;
        }

        if (editNameTextField.getText().isEmpty() || editSurnameTextField.getText().isEmpty() || changePositionMenuButton.getText().equals("เลือกตำแหน่งของผู้อนุมัติ")) {
            errorAlert.showAlert("Error", "กรุณากรอกข้อมูลให้ครบทุกช่อง");
            return;
        }

        if (editNameTextField.getText().contains(" ") || editSurnameTextField.getText().contains(" ")) {
            errorAlert.showAlert("Error", "กรุณากรอกชื่อและนามสกุล โดยไม่มีเว้นวรรค");
            return;
        }

        String name = editNameTextField.getText() + " " + editSurnameTextField.getText();
        String position = changePositionMenuButton.getText();

        selectedApprover.setName(name);
        selectedApprover.setPosition(position);

        approverDatasource.writeData(approverList);
        showTable(approverList);

        selectedApprover = null;
        editNameTextField.clear();
        editSurnameTextField.clear();
        changePositionMenuButton.setText("แก้ไขตำแหน่งของผู้อนุมัติ");

        informationAlert.showAlert("Done!", "แก้ไขผู้อนุมัติเรียบร้อยแล้ว");
    }

    @FXML
    public void onRequestListMenuButtonClick() {
        try {
            FXRouter.goTo("department-officer-request-list-page",new PassData(userUuid));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void onApproverMenuButtonClick() {
        try {
            FXRouter.goTo("department-officer-manage-approver-page",new PassData(userUuid));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void onManageStudentMenuButtonClick() {
        try {
            FXRouter.goTo("department-officer-manage-student-page",new PassData(userUuid));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}