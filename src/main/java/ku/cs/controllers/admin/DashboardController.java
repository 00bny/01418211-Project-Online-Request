package ku.cs.controllers.admin;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.MenuButton;
import javafx.scene.control.MenuItem;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;
import ku.cs.models.*;
import ku.cs.services.*;

import java.io.IOException;
import java.util.UUID;

public class DashboardController {
    @FXML
    private MenuButton facultyMenuButton;

    @FXML
    private MenuButton departmentMenuButton;

    @FXML
    private MenuButton facultyRequestMenuButton;

    @FXML
    private MenuButton departmentRequestMenuButton;

    @FXML
    private ImageView KULogoView;
    @FXML
    private Circle circle;
    @FXML
    private Label nameLabel;
    @FXML
    private Label roleLabel;

    @FXML
    private Label numAllUserLabel;

    @FXML
    private Label numNisitUserLabel;

    @FXML
    private Label numTeacherUserLabel;

    @FXML
    private Label numFacultyOfficerUserLabel;

    @FXML
    private Label numDepartmentOfficerUserLabel;

    @FXML
    private Label allPetitionLabel;

    @FXML
    private Label numAllApproveLabel;

    @FXML
    private Label numAllRejectLabel;

    @FXML
    private Label numAllWaitingLabel;

    @FXML
    private Label numApporvedByFacAndDeLabel;

    private UserList userList;
    private RequestList requestList;

    private AdminListFileDatasource adminListFileDatasource;
    private DepartmentListFileDatasource departmentListFileDatasource;
    private DepartmentList departmentList;

    private FacultyListFileDatasource facultyListFileDatasource;
    private FacultyList facultyList;

    private StudentListFileDatasource studentListFileDatasource;
    private StudentList studentList;

    private AdvisorListFileDatasource advisorListFileDatasource;
    private AdvisorList advisorList;

    private DepartmentOfficerListFileDatasource departmentOfficerListFileDatasource;
    private DepartmentOfficerList departmentOfficerList;

    private FacultyOfficerListFileDatasource facultyOfficerListFileDatasource;
    private FacultyOfficerList facultyOfficerList;

    private AdminList adminList;
    private UUID userUuid;
    private Admin admin;

    @FXML
    public void initialize() {
        departmentListFileDatasource = new DepartmentListFileDatasource("data", "faculty-and-department", "department.csv");
        departmentList = departmentListFileDatasource.readData();

        facultyListFileDatasource = new FacultyListFileDatasource("data", "faculty-and-department", "faculty.csv");
        facultyList = facultyListFileDatasource.readData();

        studentListFileDatasource = new StudentListFileDatasource("data","role","student.csv");
        studentList = studentListFileDatasource.readData();

        advisorListFileDatasource = new AdvisorListFileDatasource("data","role","advisor.csv");
        advisorList = advisorListFileDatasource.readData();

        departmentOfficerListFileDatasource = new DepartmentOfficerListFileDatasource("data","role","department-officer.csv");
        departmentOfficerList = departmentOfficerListFileDatasource.readData();

        facultyOfficerListFileDatasource = new FacultyOfficerListFileDatasource("data","role","faculty-officer.csv");
        facultyOfficerList = facultyOfficerListFileDatasource.readData();

        userList = new UserList();
        userList.readUser();

        // -------------------------------------------------- //
        adminListFileDatasource = new AdminListFileDatasource("data", "role", "admin.csv");
        adminList = adminListFileDatasource.readData();

        PassData passData = (PassData) FXRouter.getData();
        userUuid = passData.getUserUuid();
        admin = adminList.findAdminByUuid(userUuid);

        MenuUtil menuUtil = new MenuUtil(userUuid);
        menuUtil.setKULogo(KULogoView);
        menuUtil.setUserInfo(circle, nameLabel, roleLabel, admin);
        menuUtil.createContextMenu(circle);
        // --------------------------------------------------- //

        requestList = new RequestList();
        requestList.readRequest();

        showUser();
        showRequest();
    }

    public void showUser() {
        numAllUserLabel.setText(Integer.toString(userList.countUserWithoutAdmin()));

        departmentMenuButton.setDisable(true);
        numNisitUserLabel.setText(Integer.toString(studentList.getStudents().size()));
        numTeacherUserLabel.setText(Integer.toString(advisorList.getAdvisors().size()));
        numDepartmentOfficerUserLabel.setText(Integer.toString(departmentOfficerList.getDepartmentOfficers().size()));
        numFacultyOfficerUserLabel.setText(Integer.toString(facultyOfficerList.getFacultyOfficers().size()));

        // Add "ทั้งหมด" option for faculty
        MenuItem allItemFac = new MenuItem("ทั้งหมด");
        allItemFac.setOnAction(all -> {
            departmentMenuButton.setDisable(true);
            departmentMenuButton.setText("ทั้งหมด");
            facultyMenuButton.setText("ทั้งหมด");
            numAllUserLabel.setText(Integer.toString(userList.countUserWithoutAdmin()));
            numNisitUserLabel.setText(Integer.toString(studentList.getStudents().size()));
            numTeacherUserLabel.setText(Integer.toString(advisorList.getAdvisors().size()));
            numDepartmentOfficerUserLabel.setText(Integer.toString(departmentOfficerList.getDepartmentOfficers().size()));
            numFacultyOfficerUserLabel.setText(Integer.toString(facultyOfficerList.getFacultyOfficers().size()));
        });
        facultyMenuButton.getItems().add(allItemFac);

        for (Faculty faculty : facultyList.getFaculties()) {
            MenuItem menuFac = new MenuItem(faculty.getFacultyName());
            menuFac.setOnAction(fac -> {
                facultyMenuButton.setText(faculty.getFacultyName());
                departmentMenuButton.setText("ทั้งหมด"); // Reset department selection
                departmentMenuButton.setDisable(false);
                numNisitUserLabel.setVisible(true);
                numTeacherUserLabel.setVisible(true);
                numDepartmentOfficerUserLabel.setVisible(true);
                numFacultyOfficerUserLabel.setVisible(true);

                // Update counts for the selected faculty
                numAllUserLabel.setText(Integer.toString(userList.countUserByFaculty(faculty.getFacultyUuid())));
                numNisitUserLabel.setText(Integer.toString(studentList.countStudentByFaculty(faculty.getFacultyUuid())));
                numTeacherUserLabel.setText(Integer.toString(advisorList.countAdvisorByFaculty(faculty.getFacultyUuid())));
                numDepartmentOfficerUserLabel.setText(Integer.toString(departmentOfficerList.countDepartmentOfficerByFaculty(faculty.getFacultyUuid())));
                numFacultyOfficerUserLabel.setText(Integer.toString(facultyOfficerList.countFacultyOfficerByFaculty(faculty.getFacultyUuid())));

                departmentMenuButton.getItems().clear(); // Clear previous department items

                // Add "ทั้งหมด" option for department
                MenuItem allItemDec = new MenuItem("ทั้งหมด");
                allItemDec.setOnAction(all -> {
                    departmentMenuButton.setText("ทั้งหมด");
                    // Update counts for all departments in the selected faculty
                    numAllUserLabel.setText(Integer.toString(userList.countUserByFaculty(faculty.getFacultyUuid())));
                    numNisitUserLabel.setText(Integer.toString(studentList.countStudentByFaculty(faculty.getFacultyUuid())));
                    numTeacherUserLabel.setText(Integer.toString(advisorList.countAdvisorByFaculty(faculty.getFacultyUuid())));
                    numDepartmentOfficerUserLabel.setText(Integer.toString(departmentOfficerList.countDepartmentOfficerByFaculty(faculty.getFacultyUuid())));
                    numFacultyOfficerUserLabel.setText(Integer.toString(facultyOfficerList.countFacultyOfficerByFaculty(faculty.getFacultyUuid())));
                });
                departmentMenuButton.getItems().add(allItemDec);

                // Add department items based on selected faculty
                for (Department department : departmentList.getDepartments()) {
                    if (department.getFacultyUuid().equals(faculty.getFacultyUuid())) {
                        MenuItem menuDep = new MenuItem(department.getDepartmentName());
                        menuDep.setOnAction(dep -> {
                            numAllUserLabel.setText(Integer.toString(userList.countUserByDepartment(department.getDepartmentUuid())));
                            numNisitUserLabel.setText(Integer.toString(studentList.countStudentByDepartment(department.getDepartmentUuid())));
                            numTeacherUserLabel.setText(Integer.toString(advisorList.countAdvisorByDepartment(department.getDepartmentUuid())));
                            numDepartmentOfficerUserLabel.setText(Integer.toString(departmentOfficerList.countDepartmentOfficerByDepartment(department.getDepartmentUuid())));
                            numFacultyOfficerUserLabel.setText("0");
                            departmentMenuButton.setText(department.getDepartmentName());
                        });
                        departmentMenuButton.getItems().add(menuDep);
                    }
                }
            });
            facultyMenuButton.getItems().add(menuFac);
        }
    }


    public void showRequest() {
        allPetitionLabel.setText(Integer.toString(requestList.countAllRequest()));
        numAllApproveLabel.setText(Integer.toString(requestList.countApproveRequest()));
        numAllWaitingLabel.setText(Integer.toString(requestList.countInProgressRequest()));
        numAllRejectLabel.setText(Integer.toString(requestList.countRejectRequest()));

        departmentRequestMenuButton.setDisable(true);
        numApporvedByFacAndDeLabel.setText(Integer.toString(requestList.countApproveRequest()));

        // Add "ทั้งหมด" option for faculty
        MenuItem allItemFac = new MenuItem("ทั้งหมด");
        allItemFac.setOnAction(all -> {
            departmentRequestMenuButton.setDisable(true);
            departmentRequestMenuButton.setText("ทั้งหมด");
            facultyRequestMenuButton.setText("ทั้งหมด");
            numApporvedByFacAndDeLabel.setText(Integer.toString(requestList.countApproveRequest()));
        });
        facultyRequestMenuButton.getItems().add(allItemFac);

        for (Faculty faculty : facultyList.getFaculties()) {
            MenuItem menuFac = new MenuItem(faculty.getFacultyName());
            menuFac.setOnAction(fac -> {
                departmentRequestMenuButton.setDisable(false);
                facultyRequestMenuButton.setText(faculty.getFacultyName());
                departmentRequestMenuButton.setText("ทั้งหมด"); // Reset department selection
                numApporvedByFacAndDeLabel.setVisible(true);

                // Update counts for the selected faculty
                numApporvedByFacAndDeLabel.setText(Integer.toString(requestList.countApproveRequestByFaculty(faculty.getFacultyUuid(),studentList)));

                departmentRequestMenuButton.getItems().clear(); // Clear previous department items

                // Add "ทั้งหมด" option for department
                MenuItem allItemDec = new MenuItem("ทั้งหมด");
                allItemDec.setOnAction(all -> {
                    departmentRequestMenuButton.setText("ทั้งหมด");
                    numApporvedByFacAndDeLabel.setText(Integer.toString(requestList.countApproveRequestByFaculty(faculty.getFacultyUuid(),studentList)));

                });
                departmentRequestMenuButton.getItems().add(allItemDec);

                // Add department items based on selected faculty
                for (Department department : departmentList.getDepartments()) {
                    if (department.getFacultyUuid().equals(faculty.getFacultyUuid())) {
                        MenuItem menuDep = new MenuItem(department.getDepartmentName());
                        menuDep.setOnAction(dep -> {
                            numApporvedByFacAndDeLabel.setText(Integer.toString(requestList.countApproveRequestByDepartment(department.getDepartmentUuid(),studentList)));

                            departmentRequestMenuButton.setText(department.getDepartmentName());
                        });
                        departmentRequestMenuButton.getItems().add(menuDep);
                    }
                }
            });
            facultyRequestMenuButton.getItems().add(menuFac);
        }
    }

    //Navigation bar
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



}
