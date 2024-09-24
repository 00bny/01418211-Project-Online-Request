package ku.cs.controllers.facultyOfficer;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;
import ku.cs.models.*;
import ku.cs.services.*;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.UUID;

public class FacultyOfficerRequestListController {
    @FXML
    private ImageView KULogoView;
    @FXML
    private Circle circle;

    private RequestListFileDatasource requestDatasource;
    private StudentListFileDatasource studentDatasource;
    private FacultyListFileDatasource facultyDatasource;
    private DepartmentListFileDatasource departmentDatasource;
    private RequestList requestListContainer;
//    private ArrayList<Request> requestList;

    private FacultyOfficer facultyOfficer;
    private FacultyOfficerList facultyOfficerList = new FacultyOfficerList();

    private StudentList studentList = new StudentList();
    private FacultyList facultyList = new FacultyList();
    private DepartmentList departmentList = new DepartmentList();

//    private ArrayList<Request> filteredRequestList;
    @FXML private Label nameLabel;
    @FXML private Label roleLabel;

    @FXML private TableView<Request> requestsTableView;
    @FXML TableColumn<Request, String> dateColumn;
    @FXML TableColumn<Request, String> timeColumn;
    @FXML TableColumn<Request, String> idColumn;
    @FXML TableColumn<Request, String> senderNameColumn;
    @FXML TableColumn<Request, String> senderFacultyColumn;
    @FXML TableColumn<Request, String> senderDepartmentColumn;
    @FXML TableColumn<Request, String> typeColumn;
    @FXML TableColumn<Request, String> statusColumn;

    @FXML
    public void initialize() {
        Image image = new Image(getClass().getResource("/images/ku-white-logo.png").toString());
        KULogoView.setImage(image);

        Image profile = new Image(getClass().getResource("/images/profile.png").toString());
        circle.setFill(new ImagePattern(profile));

        UUID uuid = FXRouter.getCurrentUserUuid();
        facultyOfficer = facultyOfficerList.findFacultyOfficerByUuid(uuid);

        nameLabel.setText(facultyOfficer.getName());
        roleLabel.setText(facultyOfficer.getRole());

        requestDatasource = new RequestListFileDatasource("data", "request");
        requestListContainer = requestDatasource.readData();

        studentDatasource = new StudentListFileDatasource("data","role","student.csv");
        studentList = studentDatasource.readData();

        facultyDatasource = new FacultyListFileDatasource("data", "faculty-and-department", "faculty.csv");
        facultyList = facultyDatasource.readData();

        departmentDatasource = new DepartmentListFileDatasource("data", "faculty-and-department", "department.csv");
        departmentList = departmentDatasource.readData();

//        requestList = requestListContainer.getRequests();
//        requestList.sort(new RequestDateComparator());


        showTable(requestListContainer);

//        filteredRequestList = requestList.stream()
//                .filter(request -> {
//                    UUID studentUuid = request.getStudentUuid();
//                    Student student = studentList.findStudentByUuid(studentUuid);
//                    if (student != null) {
//                        UUID facultyUuid = student.getFacultyUuid();
//                        Faculty faculty = facultyList.findFacultyByUuid(facultyUuid);
//                        String facultyName = faculty.getFacultyName();
//                        return faculty != null && userFaculty.equals(facultyName);
//                    }
//                    return false;
//                })
//                .collect(Collectors.toCollection(ArrayList::new));
//
//        showTable(filteredRequestList);

//        filteredRequestList = requestList.stream()
//                .filter(request -> userFaculty.equals(request.getSenderFaculty()))
//                .collect(Collectors.toCollection(ArrayList::new));
//
//        showTable(filteredRequestList);


        requestsTableView.getSelectionModel().selectedItemProperty().addListener(new ChangeListener<Request>() {
            @Override
            public void changed(ObservableValue observable, Request oldValue, Request selectedRequest) {
                if (selectedRequest != null) {
                    try {
                        String requestType = selectedRequest.getType();
                        if (requestType.equals("คำร้องทั่วไป (ใบแทนปริญญาบัตรสูญหาย/ชำรุด)"))
                            FXRouter.goTo("faculty-officer-replace-certificate-request-page", selectedRequest.getUuid());
                        else if (requestType.equals("คำร้องทั่วไป (เปลี่ยนชื่อตัว)"))
                            FXRouter.goTo("faculty-officer-change-name-request-page", selectedRequest.getUuid());
                        else if (requestType.equals("คำร้องทั่วไป (เปลี่ยนชื่อสกุล)"))
                            FXRouter.goTo("faculty-officer-change-surname-request-page", selectedRequest.getUuid());
                        else if (requestType.equals("คำร้องทั่วไป (อื่นๆ)"))
                            FXRouter.goTo("faculty-officer-other-request-page", selectedRequest.getUuid());
                        else if (requestType.equals("คำร้องขอลาพักการศึกษา"))
                            FXRouter.goTo("faculty-officer-absence-request-page", selectedRequest.getUuid());
                        else if (requestType.equals("คำร้องขอลาออก"))
                            FXRouter.goTo("faculty-officer-resign-request-page", selectedRequest.getUuid());
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        });
    }

    @FXML
    public void onRequestListMenuButtonClick() {
        try {
            FXRouter.goTo("faculty-officer-request-list-page");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void onApproverMenuButtonClick() {
        try {
            FXRouter.goTo("faculty-officer-manage-approver-page");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private void showTable(RequestList requestList) {
        dateColumn.setCellValueFactory(cellData -> {
            LocalDateTime dateTime = cellData.getValue().getDate();
            return new SimpleStringProperty(dateTime.toLocalDate().toString());
        });

        timeColumn.setCellValueFactory(cellData -> {
            LocalDateTime dateTime = cellData.getValue().getDate();
            return new SimpleStringProperty(dateTime.toLocalTime().toString());
        });

        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));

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

        typeColumn.setCellValueFactory(new PropertyValueFactory<>("type"));
        statusColumn.setCellValueFactory(new PropertyValueFactory<>("status"));

        requestsTableView.getItems().clear();

        for(Request request: requestList.getRequests()) {
            // filter it to only show user request and the latest update of it
            UUID studentUuid = request.getStudentUuid();
            Student student = studentList.findStudentByUuid(studentUuid);
            UUID facultyUuid = student.getFacultyUuid();
            if(facultyUuid.equals(facultyOfficer.getUuid()) && request.getDate().equals(requestList.getRequestLatestDate(request.getUuid()).getDate())){
                requestsTableView.getItems().add(request);
            }
        }

        requestsTableView.getItems().addAll(requestList);
    }
}
