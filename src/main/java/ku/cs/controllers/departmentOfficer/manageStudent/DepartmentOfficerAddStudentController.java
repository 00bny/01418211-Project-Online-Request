//package ku.cs.controllers.departmentOfficer.manageStudent;
//
//import at.favre.lib.crypto.bcrypt.BCrypt;
//import javafx.fxml.FXML;
//import javafx.scene.control.Label;
//import javafx.scene.control.MenuButton;
//import javafx.scene.control.MenuItem;
//import javafx.scene.control.TextField;
//import javafx.scene.image.Image;
//import javafx.scene.image.ImageView;
//import javafx.scene.paint.ImagePattern;
//import javafx.scene.shape.Circle;
//import ku.cs.models.*;
//import ku.cs.services.*;
//
//import java.io.IOException;
//import java.time.LocalDateTime;
//import java.util.UUID;
//
//public class DepartmentOfficerAddStudentController {
//    @FXML private ImageView KULogoView;
//    @FXML private Circle circle;
//    @FXML private Label nameLabel;
//    @FXML private Label roleLabel;
//    @FXML private TextField studentIdTextField;
//    @FXML private TextField studentNameTextField;
//    @FXML private TextField studentSurnameTextField;
//    @FXML private TextField studentEmailTextField;
//    @FXML private Label studentFacultyLabel;
//    @FXML private Label studentDepartmentLabel;
//    @FXML private MenuButton selectAdvisorMenuButton;
//
//    private Student student;
//    private StudentList studentList;
//    private FacultyList facultyList;
//    private DepartmentList departmentList;
//    private AdvisorList advisorList;
//    private DepartmentOfficer departmentOfficer;
//    private DepartmentOfficerList departmentOfficerList;
//
//    private StudentListFileDatasource studentDatasource;
//    private FacultyListFileDatasource facultyDatasource;
//    private DepartmentListFileDatasource departmentDatasource;
//    private AdvisorListFileDatasource advisorDatasource;
//    private DepartmentOfficerListFileDatasource departmentOfficerDatasource;
//
//    @FXML
//    public void initialize() {
//        Image image = new Image(getClass().getResource("/images/ku-white-logo.png").toString());
//        KULogoView.setImage(image);
//
//        Image profile = new Image(getClass().getResource("/images/profile.png").toString());
//        circle.setFill(new ImagePattern(profile));
//
//        studentDatasource = new StudentListFileDatasource("data","role","student.csv");
//        studentList = studentDatasource.readData();
//
//        facultyDatasource = new FacultyListFileDatasource("data", "faculty-and-department", "faculty.csv");
//        facultyList = facultyDatasource.readData();
//
//        departmentDatasource = new DepartmentListFileDatasource("data", "faculty-and-department", "department.csv");
//        departmentList = departmentDatasource.readData();
//
//        advisorDatasource = new AdvisorListFileDatasource("data","role","advisor.csv");
//        advisorList = advisorDatasource.readData();
//
//        departmentOfficerDatasource = new DepartmentOfficerListFileDatasource("data", "role", "department-officer.csv");
//        departmentOfficerList = departmentOfficerDatasource.readData();
//
//        UUID studentUuid = (UUID) FXRouter.getData();
//        student = studentList.findStudentByUuid(studentUuid);
//
//        UUID uuid = FXRouter.getCurrentUserUuid();
//        departmentOfficer = departmentOfficerList.findDepartmentOfficerByUuid(uuid);
//
//        nameLabel.setText(departmentOfficer.getName());
//        roleLabel.setText(departmentOfficer.getRole());
//
//        UUID departmentUuid = departmentOfficer.getDepartmentUuid();
//        Department departmentFromUuid = departmentList.findDepartmentByUuid(departmentUuid);
//        String department = departmentFromUuid.getDepartmentName();
//
//        UUID facultyUuid = departmentOfficer.getFacultyUuid();
//        Faculty facultyFromUuid = facultyList.findFacultyByUuid(facultyUuid);
//        String faculty = facultyFromUuid.getFacultyName();
//
//        studentFacultyLabel.setText("  " + faculty);
//        studentDepartmentLabel.setText("  " + department);
//
//        showSelectAdvisorMenuButton(advisorList);
//    }
//
//    private void showSelectAdvisorMenuButton(AdvisorList advisorlist) {
//        selectAdvisorMenuButton.getItems().clear();
//        for (Advisor advisor : advisorlist.getAdvisors()) {
//            if (advisor.getFacultyUuid().equals(departmentOfficer.getFacultyUuid()) && advisor.getDepartmentUuid().equals(departmentOfficer.getDepartmentUuid())) {
//                String shownAdvisorName = advisor.getName();
//                MenuItem menuItem = new MenuItem(shownAdvisorName);
//                menuItem.setOnAction(e -> selectAdvisorMenuButton.setText(shownAdvisorName));
//                selectAdvisorMenuButton.getItems().add(menuItem);
//            }
//        }
//    }
//
//    @FXML
//    public void onSaveButtonClick() {
//        String id = studentIdTextField.getText();
//        String name = studentNameTextField.getText() + " " + studentSurnameTextField.getText();
//        String email = studentEmailTextField.getText();
//
//        UUID advisorUuid = null;
//        if (selectAdvisorMenuButton.getText().equals("เลือกอาจารย์ที่ปรึกษา")) {
//            advisorUuid = UUID.fromString("00000000-0000-0000-0000-000000000000");
//        } else {
//            String advisorName = selectAdvisorMenuButton.getText();
//            for (Advisor advisor : advisorList.getAdvisors()) {
//                if (advisorName.equals(advisor.getName())) {
//                    advisorUuid = advisor.getUuid();
//                }
//            }
//        }
//
//        // localDateTime and profile must be modified later
//        studentList.addNewStudent(null, null, name, null, "inactive", null, "นักศึกษา", UUID.randomUUID(), id, departmentOfficer.getFacultyUuid(), departmentOfficer.getDepartmentUuid(), email, advisorUuid);
//        studentDatasource.writeData(studentList);
//
//        try {
//            FXRouter.goTo("department-officer-manage-student-page");
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        }
//    }
//
//    @FXML
//    public void onCancelButtonClick() {
//        studentIdTextField.clear();
//        studentNameTextField.clear();
//        studentSurnameTextField.clear();
//        studentEmailTextField.clear();
//        selectAdvisorMenuButton.setText("เลือกอาจารย์ที่ปรึกษา");
//    }
//
//    @FXML
//    public void onRequestListMenuButtonClick() {
//        try {
//            FXRouter.goTo("department-officer-request-list-page");
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        }
//    }
//
//    @FXML
//    public void onApproverMenuButtonClick() {
//        try {
//            FXRouter.goTo("department-officer-manage-approver-page");
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        }
//    }
//
//    @FXML
//    public void onManageStudentMenuButtonClick() {
//        try {
//            FXRouter.goTo("department-officer-manage-student-page");
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        }
//    }
//
//    @FXML
//    public void onBackButtonClick() {
//        try {
//            FXRouter.goTo("department-officer-manage-student-page");
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        }
//    }
//}
