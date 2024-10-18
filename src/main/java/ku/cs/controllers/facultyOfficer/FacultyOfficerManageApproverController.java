package ku.cs.controllers.facultyOfficer;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.ImageView;
import javafx.scene.shape.Circle;
import ku.cs.models.*;
import ku.cs.services.*;

import java.io.IOException;
import java.util.UUID;

public class FacultyOfficerManageApproverController {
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
    private FacultyOfficer facultyOfficer;
    private FacultyOfficerList facultyOfficerList;

    private ApproverListFileDatasource approverDatasource;
    private FacultyListFileDatasource facultyDatasource;
    private FacultyOfficerListFileDatasource facultyOfficerDatasource;

    @FXML private TableView<Approver> approverTableView;
    @FXML TableColumn<Approver, String> nameColumn;
    @FXML TableColumn<Approver, String> positionColumn;
    @FXML TableColumn<Approver, String> facultyColumn;

    private CustomAlert errorAlert;
    private CustomAlert informationAlert;

    private UUID userUuid;

    @FXML
    public void initialize() {
        // load the data
        approverDatasource = new ApproverListFileDatasource("data", "approver", "approver.csv");
        approverList = approverDatasource.readData();

        facultyDatasource = new FacultyListFileDatasource("data", "faculty-and-department", "faculty.csv");
        facultyList = facultyDatasource.readData();

        facultyOfficerDatasource = new FacultyOfficerListFileDatasource("data", "role", "faculty-officer.csv");
        facultyOfficerList = facultyOfficerDatasource.readData();

        // find current user login and set the menu bar
        PassData passData = (PassData) FXRouter.getData();
        userUuid = passData.getUserUuid();
        facultyOfficer = facultyOfficerList.findFacultyOfficerByUuid(userUuid);

        MenuUtil menuUtil = new MenuUtil(userUuid);
        menuUtil.setKULogo(KULogoView);
        menuUtil.setUserInfo(circle, nameLabel, roleLabel, facultyOfficer);
        menuUtil.createContextMenu(circle);

        // alert initialization
        errorAlert = new CustomAlert(Alert.AlertType.ERROR);
        informationAlert = new CustomAlert(Alert.AlertType.INFORMATION);

        // contents shown in this page
        showSelectPositionMenuButton(facultyOfficer);
        showChangePositionMenuButton(facultyOfficer);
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

    private void showSelectPositionMenuButton(FacultyOfficer facultyOfficer) {
        // faculty uuid from the current faculty officer
        UUID facultyUuid = facultyOfficer.getFacultyUuid();
        // find faculty(object) from uuid
        Faculty faculty = facultyList.findFacultyByUuid(facultyUuid);
        String facultyName = faculty.getFacultyName();

        // add menuItems to select approver position
        selectPositionMenuButton.getItems().clear();

        MenuItem menuItem1 = new MenuItem("คณบดีคณะ" + facultyName);
        menuItem1.setOnAction(e -> selectPositionMenuButton.setText("คณบดีคณะ" + facultyName));

        MenuItem menuItem2 = new MenuItem("รองคณบดีฝ่ายวิชาการคณะ" + facultyName);
        menuItem2.setOnAction(e -> selectPositionMenuButton.setText("รองคณบดีฝ่ายวิชาการคณะ" + facultyName));

        MenuItem menuItem3 = new MenuItem("รองคณบดีฝ่ายกิจการนิสิตคณะ" + facultyName);
        menuItem3.setOnAction(e -> selectPositionMenuButton.setText("รองคณบดีฝ่ายกิจการนิสิตคณะ" + facultyName));

        MenuItem menuItem4 = new MenuItem("รองคณบดีฝ่ายวิเทศสัมพันธ์คณะ" + facultyName);
        menuItem4.setOnAction(e -> selectPositionMenuButton.setText("รองคณบดีฝ่ายวิเทศสัมพันธ์คณะ" + facultyName));

        MenuItem menuItem5 = new MenuItem("รักษาการณ์แทนคณบดีคณะ" + facultyName);
        menuItem5.setOnAction(e -> selectPositionMenuButton.setText("รักษาการณ์แทนคณบดีคณะ" + facultyName));

        selectPositionMenuButton.getItems().addAll(menuItem1, menuItem2, menuItem3, menuItem4, menuItem5);
    }

    private void showChangePositionMenuButton(FacultyOfficer facultyOfficer) {
        // faculty uuid from the current faculty officer
        UUID facultyUuid = facultyOfficer.getFacultyUuid();
        // find faculty(object) from uuid
        Faculty faculty = facultyList.findFacultyByUuid(facultyUuid);
        String facultyName = faculty.getFacultyName();

        // add menuItems to select approver position
        changePositionMenuButton.getItems().clear();

        MenuItem menuItem1 = new MenuItem("คณบดีคณะ" + facultyName);
        menuItem1.setOnAction(e -> changePositionMenuButton.setText("คณบดีคณะ" + facultyName));

        MenuItem menuItem2 = new MenuItem("รองคณบดีฝ่ายวิชาการคณะ" + facultyName);
        menuItem2.setOnAction(e -> changePositionMenuButton.setText("รองคณบดีฝ่ายวิชาการคณะ" + facultyName));

        MenuItem menuItem3 = new MenuItem("รองคณบดีฝ่ายกิจการนิสิตคณะ" + facultyName);
        menuItem3.setOnAction(e -> changePositionMenuButton.setText("รองคณบดีฝ่ายกิจการนิสิตคณะ" + facultyName));

        MenuItem menuItem4 = new MenuItem("รองคณบดีฝ่ายวิเทศสัมพันธ์คณะ" + facultyName);
        menuItem4.setOnAction(e -> changePositionMenuButton.setText("รองคณบดีฝ่ายวิเทศสัมพันธ์คณะ" + facultyName));

        MenuItem menuItem5 = new MenuItem("รักษาการณ์แทนคณบดีคณะ" + facultyName);
        menuItem5.setOnAction(e -> changePositionMenuButton.setText("รักษาการณ์แทนคณบดีคณะ" + facultyName));

        changePositionMenuButton.getItems().addAll(menuItem1, menuItem2, menuItem3, menuItem4, menuItem5);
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

        approverTableView.getItems().clear();
        for (Approver approver : approverList.getApprovers()) {
            if (approver.getFacultyUuid().equals(facultyOfficer.getFacultyUuid()) && approver.getDepartmentUuid()==null) {
                approverTableView.getItems().add(approver);
            }
        }
    }

    @FXML
    public void onAddButtonClick() {
        if (addNameTextField.toString().isEmpty() || addSurnameTextField.toString().isEmpty() || selectPositionMenuButton.getText().equals("เลือกตำแหน่งของผู้อนุมัติ")) {
            errorAlert.showAlert("Error","กรุณากรอกข้อมูลให้ครบทุกช่อง");
            return;
        }

        if (addNameTextField.getText().contains(" ") || addSurnameTextField.getText().contains(" ")) {
            errorAlert.showAlert("Error", "กรุณากรอกชื่อและนามสกุล โดยไม่มีเว้นวรรค");
            return;
        }

        String name = addNameTextField.getText() + " " + addSurnameTextField.getText();
        String position = selectPositionMenuButton.getText();

        approverList.addNewApprover(UUID.randomUUID(), name, position, facultyOfficer.getFacultyUuid());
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
            FXRouter.goTo("faculty-officer-request-list-page",new PassData(userUuid));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void onApproverMenuButtonClick() {
        try {
            FXRouter.goTo("faculty-officer-manage-approver-page",new PassData(userUuid));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}