package ku.cs.controllers.departmentOfficer.manageStudent;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.image.ImageView;
import javafx.scene.shape.Circle;
import ku.cs.models.*;
import ku.cs.services.*;

import java.io.IOException;
import java.util.UUID;

public class DepartmentOfficerAddStudentController {
    @FXML private ImageView KULogoView;
    @FXML private Circle circle;
    @FXML private Label nameLabel;
    @FXML private Label roleLabel;
    @FXML private TextField studentIdTextField;
    @FXML private TextField studentNameTextField;
    @FXML private TextField studentSurnameTextField;
    @FXML private TextField studentEmailTextField;
    @FXML private Label studentFacultyLabel;
    @FXML private Label studentDepartmentLabel;
    @FXML private MenuButton selectAdvisorMenuButton;

    private Student student;
    private StudentList studentList;
    private FacultyList facultyList;
    private DepartmentList departmentList;
    private AdvisorList advisorList;
    private DepartmentOfficer departmentOfficer;
    private DepartmentOfficerList departmentOfficerList;

    private StudentListFileDatasource studentDatasource;
    private FacultyListFileDatasource facultyDatasource;
    private DepartmentListFileDatasource departmentDatasource;
    private AdvisorListFileDatasource advisorDatasource;
    private DepartmentOfficerListFileDatasource departmentOfficerDatasource;

    private UUID userUuid;

    private CustomAlert errorAlert;

    @FXML
    public void initialize() {
        // load the data
        studentDatasource = new StudentListFileDatasource("data","role","student.csv");
        studentList = studentDatasource.readData();

        facultyDatasource = new FacultyListFileDatasource("data", "faculty-and-department", "faculty.csv");
        facultyList = facultyDatasource.readData();

        departmentDatasource = new DepartmentListFileDatasource("data", "faculty-and-department", "department.csv");
        departmentList = departmentDatasource.readData();

        advisorDatasource = new AdvisorListFileDatasource("data","role","advisor.csv");
        advisorList = advisorDatasource.readData();

        departmentOfficerDatasource = new DepartmentOfficerListFileDatasource("data", "role", "department-officer.csv");
        departmentOfficerList = departmentOfficerDatasource.readData();

        // find current user login and set the menu bar
        PassData passData = (PassData) FXRouter.getData();
        userUuid = passData.getUserUuid();
        UUID studentUuid;
        if(passData.getData() instanceof UUID){
            studentUuid = (UUID)passData.getData();
        }else{
            studentUuid = new UUID(0L, 0L);;
        }

        student = studentList.findStudentByUuid(studentUuid);

        departmentOfficer = departmentOfficerList.findDepartmentOfficerByUuid(userUuid);

        MenuUtil menuUtil = new MenuUtil(userUuid, studentUuid);
        menuUtil.setKULogo(KULogoView);
        menuUtil.setUserInfo(circle, nameLabel, roleLabel, departmentOfficer);
        menuUtil.createContextMenu(circle);

        // alert initialization
        errorAlert = new CustomAlert(Alert.AlertType.ERROR);

        // contents shown in this page
        UUID departmentUuid = departmentOfficer.getDepartmentUuid();
        Department departmentFromUuid = departmentList.findDepartmentByUuid(departmentUuid);
        String department = departmentFromUuid.getDepartmentName();

        UUID facultyUuid = departmentOfficer.getFacultyUuid();
        Faculty facultyFromUuid = facultyList.findFacultyByUuid(facultyUuid);
        String faculty = facultyFromUuid.getFacultyName();

        studentFacultyLabel.setText("  " + faculty);
        studentDepartmentLabel.setText("  " + department);

        showSelectAdvisorMenuButton(advisorList);
    }

    private void showSelectAdvisorMenuButton(AdvisorList advisorlist) {
        selectAdvisorMenuButton.getItems().clear();
        for (Advisor advisor : advisorlist.getAdvisors()) {
            if (advisor.getFacultyUuid().equals(departmentOfficer.getFacultyUuid()) && advisor.getDepartmentUuid().equals(departmentOfficer.getDepartmentUuid())) {
                String shownAdvisorName = advisor.getName();
                MenuItem menuItem = new MenuItem(shownAdvisorName);
                menuItem.setOnAction(e -> selectAdvisorMenuButton.setText(shownAdvisorName));
                selectAdvisorMenuButton.getItems().add(menuItem);
            }
        }

        MenuItem noneMenuItem = new MenuItem("ไม่มีอาจารย์ที่ปรึกษา");
        noneMenuItem.setOnAction(e -> selectAdvisorMenuButton.setText("ไม่มีอาจารย์ที่ปรึกษา"));
        selectAdvisorMenuButton.getItems().add(noneMenuItem);

    }

    @FXML
    public void onSaveButtonClick(){
        if (studentIdTextField.getText().isEmpty() || studentNameTextField.getText().isEmpty() || studentSurnameTextField.getText().isEmpty() || studentEmailTextField.getText().isEmpty() || selectAdvisorMenuButton.getText().equals("เลือกอาจารย์ที่ปรึกษา")) {
            errorAlert.showAlert("Error","กรุณากรอกข้อมูลให้ครบทุกช่อง");
            return;
        }

        if (studentNameTextField.getText().contains(" ") || studentSurnameTextField.getText().contains(" ")) {
            errorAlert.showAlert("Error", "กรุณากรอกชื่อและนามสกุล โดยไม่มีเว้นวรรค");
            return;
        }

        String id = studentIdTextField.getText();
        String name = studentNameTextField.getText() + " " + studentSurnameTextField.getText();
        String email = studentEmailTextField.getText();

        for (Student std: studentList.getStudents()) {
            if (id.equals(std.getId())) {
                errorAlert.showAlert("Error", "รหัสนิสิตนี้มีอยู่ในระบบแล้ว กรุณาระบุรหัสนิสิตใหม่");
                return;
            }
        }

        UUID advisorUuid = null;
        if (selectAdvisorMenuButton.getText().equals("ไม่มีอาจารย์ที่ปรึกษา")) {
            advisorUuid = UUID.fromString("00000000-0000-0000-0000-000000000000");
        } else {
            String advisorName = selectAdvisorMenuButton.getText();
            for (Advisor advisor : advisorList.getAdvisors()) {
                if (advisorName.equals(advisor.getName())) {
                    advisorUuid = advisor.getUuid();
                }
            }
        }

        String defaultProfilePath = "data/image/profile.png";
        studentList.addNewStudent(null, null, name, null, "ใช้งานได้", defaultProfilePath, "นักศึกษา", UUID.randomUUID(), id, departmentOfficer.getFacultyUuid(), departmentOfficer.getDepartmentUuid(), email, advisorUuid);
        studentDatasource.writeData(studentList);

        try {
            FXRouter.goTo("department-officer-manage-student-page");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void onCancelButtonClick() {
        studentIdTextField.clear();
        studentNameTextField.clear();
        studentSurnameTextField.clear();
        studentEmailTextField.clear();
        selectAdvisorMenuButton.setText("เลือกอาจารย์ที่ปรึกษา");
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

    @FXML
    public void onBackButtonClick() {
        try {
            FXRouter.goTo("department-officer-manage-student-page",new PassData(userUuid));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}