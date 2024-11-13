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

public class FacultyOfficerRequestListController {
    @FXML private ImageView KULogoView;
    @FXML private Circle circle;

    private StudentListFileDatasource studentDatasource;
    private FacultyListFileDatasource facultyDatasource;
    private DepartmentListFileDatasource departmentDatasource;
    private FacultyOfficerListFileDatasource facultyOfficerDatasource;

    private RequestList requestList;
    private StudentList studentList;
    private FacultyList facultyList;
    private DepartmentList departmentList;

    private FacultyOfficer facultyOfficer;
    private FacultyOfficerList facultyOfficerList;

    @FXML private Label nameLabel;
    @FXML private Label roleLabel;

    @FXML TableView<Request> requestsTableView;
    @FXML TableColumn<Request, String> dateColumn;
    @FXML TableColumn<Request, String> timeColumn;
    @FXML TableColumn<Request, String> senderNameColumn;
    @FXML TableColumn<Request, String> senderFacultyColumn;
    @FXML TableColumn<Request, String> senderDepartmentColumn;
    @FXML TableColumn<Request, String> typeColumn;
    @FXML TableColumn<Request, String> statusColumn;
    @FXML TableColumn<Request, String> secondStatusColumn;

    private UUID userUuid;

    @FXML
    public void initialize() {
        // load the data
        requestList = new RequestList();
        requestList.readRequest();

        studentDatasource = new StudentListFileDatasource("data","role","student.csv");
        studentList = studentDatasource.readData();

        facultyDatasource = new FacultyListFileDatasource("data", "faculty-and-department", "faculty.csv");
        facultyList = facultyDatasource.readData();

        departmentDatasource = new DepartmentListFileDatasource("data", "faculty-and-department", "department.csv");
        departmentList = departmentDatasource.readData();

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

        // sort the content in table by most recent date of request
        requestList.sort(new RequestDateComparator());
        showTable(requestList);

        // change page upto the subtype of selected request
        requestsTableView.getSelectionModel().selectedItemProperty().addListener(new ChangeListener<Request>() {
            @Override
            public void changed(ObservableValue observable, Request oldValue, Request selectedRequest) {
                if (selectedRequest != null) {
                    try {
                        String requestType = selectedRequest.getType();
                        if (requestType.equals("คำร้องทั่วไปTใบแทนปริญญาบัตร"))
                            FXRouter.goTo("faculty-officer-replace-certificate-request-page", new PassData(userUuid,selectedRequest.getUuid()));
                        else if (requestType.equals("คำร้องทั่วไปTเปลี่ยนชื่อตัว"))
                            FXRouter.goTo("faculty-officer-change-name-request-page", new PassData(userUuid,selectedRequest.getUuid()));
                        else if (requestType.equals("คำร้องทั่วไปTเปลี่ยนชื่อสกุล"))
                            FXRouter.goTo("faculty-officer-change-surname-request-page", new PassData(userUuid,selectedRequest.getUuid()));
                        else if (requestType.equals("คำร้องทั่วไปTอื่นๆ"))
                            FXRouter.goTo("faculty-officer-other-request-page", new PassData(userUuid,selectedRequest.getUuid()));
                        else if (requestType.equals("คำร้องขอลาพักการศึกษา"))
                            FXRouter.goTo("faculty-officer-absence-request-page", new PassData(userUuid,selectedRequest.getUuid()));
                        else if (requestType.equals("คำร้องขอลาออก"))
                            FXRouter.goTo("faculty-officer-resign-request-page", new PassData(userUuid,selectedRequest.getUuid()));
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        });
    }

    private void showTable(RequestList requestList) {
        dateColumn.setCellValueFactory(cellData -> {
            String dateTime = cellData.getValue().getDate();
            return new SimpleStringProperty(dateTime.split("T")[0]);
        });

        timeColumn.setCellValueFactory(cellData -> {
            String dateTime = cellData.getValue().getDate();
            return new SimpleStringProperty(dateTime.split("T")[1]);
        });

        senderNameColumn.setCellValueFactory(cellData -> {
            UUID studentUuid = cellData.getValue().getStudentUuid();
            Student student = studentList.findStudentByUuid(studentUuid);
            if (student != null) {
                String studentName = student.getName();
                return new SimpleStringProperty(studentName);
            }
            return new SimpleStringProperty(""); // Return empty string if student is not found
        });

        senderFacultyColumn.setCellValueFactory(cellData -> {
            UUID studentUuid = cellData.getValue().getStudentUuid();
            Student student = studentList.findStudentByUuid(studentUuid);
            if (student != null) {
                UUID facultyUuid = student.getFacultyUuid();
                Faculty faculty = facultyList.findFacultyByUuid(facultyUuid);
                String facultyName = faculty.getFacultyName();
                return new SimpleStringProperty(facultyName);
            }
            return new SimpleStringProperty(""); // Return empty string if student is not found
        });

        senderDepartmentColumn.setCellValueFactory(cellData -> {
            UUID studentUuid = cellData.getValue().getStudentUuid();
            Student student = studentList.findStudentByUuid(studentUuid);
            if (student != null) {
                UUID departmentUuid = student.getDepartmentUuid();
                Department department = departmentList.findDepartmentByUuid(departmentUuid);
                String departmentName = department.getDepartmentName();
                return new SimpleStringProperty(departmentName);
            }
            return new SimpleStringProperty(""); // Return empty string if student is not found
        });

        typeColumn.setCellValueFactory(cellData -> {
            String type = cellData.getValue().getType();
            String mainType = type.split("T")[0];
            return new SimpleStringProperty(mainType);
        });

        statusColumn.setCellValueFactory(new PropertyValueFactory<>("status"));
        secondStatusColumn.setCellValueFactory(new PropertyValueFactory<>("secondStatus"));

        requestsTableView.getItems().clear();
        for(Request request: requestList.getRequests()) {
            UUID studentUuid = request.getStudentUuid();
            Student student = studentList.findStudentByUuid(studentUuid);
            UUID facultyUuid = student.getFacultyUuid();
            if(facultyUuid.equals(facultyOfficer.getFacultyUuid()) && request.getDate().equals(requestList.getRequestLatestDate(request.getUuid()).getDate())
                    && request.getStatus().equals("อนุมัติโดยหัวหน้าภาควิชา") && request.getSecondStatus().equals("คำร้องส่งต่อให้คณบดี")){
                requestsTableView.getItems().add(request);
            }
        }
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