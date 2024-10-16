//package ku.cs.controllers.departmentOfficer;
//
//import javafx.beans.property.SimpleStringProperty;
//import javafx.beans.value.ChangeListener;
//import javafx.beans.value.ObservableValue;
//import javafx.fxml.FXML;
//import javafx.scene.control.Label;
//import javafx.scene.control.TableColumn;
//import javafx.scene.control.TableView;
//import javafx.scene.control.cell.PropertyValueFactory;
//import javafx.scene.image.Image;
//import javafx.scene.image.ImageView;
//import javafx.scene.paint.ImagePattern;
//import javafx.scene.shape.Circle;
//import ku.cs.models.*;
//import ku.cs.services.*;
//
//import java.io.IOException;
//import java.time.LocalDateTime;
//import java.util.ArrayList;
//import java.util.UUID;
//import java.util.stream.Collectors;
//
//public class DepartmentOfficerRequestListController {
//    @FXML private ImageView KULogoView;
//    @FXML private Circle circle;
//
//    private StudentListFileDatasource studentDatasource;
//    private FacultyListFileDatasource facultyDatasource;
//    private DepartmentListFileDatasource departmentDatasource;
//    private DepartmentOfficerListFileDatasource departmentOfficerDatasource;
//
//    private RequestList requestList;
//    private StudentList studentList;
//    private FacultyList facultyList;
//    private DepartmentList departmentList;
//
//    private DepartmentOfficer departmentOfficer;
//    private DepartmentOfficerList departmentOfficerList;
//
//    @FXML private Label nameLabel;
//    @FXML private Label roleLabel;
//
//    @FXML TableView<Request> requestsTableView;
//    @FXML TableColumn<Request, String> dateColumn;
//    @FXML TableColumn<Request, String> timeColumn;
//    @FXML TableColumn<Request, String> senderNameColumn;
//    @FXML TableColumn<Request, String> senderFacultyColumn;
//    @FXML TableColumn<Request, String> senderDepartmentColumn;
//    @FXML TableColumn<Request, String> typeColumn;
//    @FXML TableColumn<Request, String> statusColumn;
//    @FXML TableColumn<Request, String> secondStatusColumn;
//
//    @FXML
//    public void initialize() {
//        Image image = new Image(getClass().getResource("/images/ku-white-logo.png").toString());
//        KULogoView.setImage(image);
//
//        Image profile = new Image(getClass().getResource("/images/profile.png").toString());
//        circle.setFill(new ImagePattern(profile));
//
//        requestList = new RequestList();
//        requestList.readRequest();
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
//        departmentOfficerDatasource = new DepartmentOfficerListFileDatasource("data", "role", "department-officer.csv");
//        departmentOfficerList = departmentOfficerDatasource.readData();
//
//        UUID uuid = FXRouter.getCurrentUserUuid();
//        departmentOfficer = departmentOfficerList.findDepartmentOfficerByUuid(uuid);
//
//        nameLabel.setText(departmentOfficer.getName());
//        roleLabel.setText(departmentOfficer.getRole());
//
//        requestList.sort(new RequestDateComparator());
//        showTable(requestList);
//
//        requestsTableView.getSelectionModel().selectedItemProperty().addListener(new ChangeListener<Request>() {
//            @Override
//            public void changed(ObservableValue observable, Request oldValue, Request selectedRequest) {
//                if (selectedRequest != null) {
//                    try {
//                        String requestType = selectedRequest.getType();
//                        if (requestType.equals("คำร้องทั่วไปTใบแทนปริญญาบัตร"))
//                            FXRouter.goTo("department-officer-replace-certificate-request-page", selectedRequest.getUuid());
//                        else if (requestType.equals("คำร้องทั่วไปTเปลี่ยนชื่อตัว"))
//                            FXRouter.goTo("department-officer-change-name-request-page", selectedRequest.getUuid());
//                        else if (requestType.equals("คำร้องทั่วไปTเปลี่ยนชื่อสกุล"))
//                            FXRouter.goTo("department-officer-change-surname-request-page", selectedRequest.getUuid());
//                        else if (requestType.equals("คำร้องทั่วไปTอื่นๆ"))
//                            FXRouter.goTo("department-officer-other-request-page", selectedRequest.getUuid());
//                        else if (requestType.equals("คำร้องขอลาพักการศึกษา"))
//                            FXRouter.goTo("department-officer-absence-request-page", selectedRequest.getUuid());
//                        else if (requestType.equals("คำร้องขอลาออก"))
//                            FXRouter.goTo("department-officer-resign-request-page", selectedRequest.getUuid());
//                    } catch (IOException e) {
//                        throw new RuntimeException(e);
//                    }
//                }
//            }
//        });
//    }
//
//    private void showTable(RequestList requestList) {
//        dateColumn.setCellValueFactory(cellData -> {
//            String dateTime = cellData.getValue().getDate();
//            return new SimpleStringProperty(dateTime.split("T")[0]);
//        });
//
//        timeColumn.setCellValueFactory(cellData -> {
//            String dateTime = cellData.getValue().getDate();
//            return new SimpleStringProperty(dateTime.split("T")[1]);
//        });
//
//        senderNameColumn.setCellValueFactory(cellData -> {
//            UUID studentUuid = cellData.getValue().getStudentUuid();
//            Student student = studentList.findStudentByUuid(studentUuid);
//            if (student != null) {
//                String studentName = student.getName();
//                return new SimpleStringProperty(studentName);
//            }
//            return new SimpleStringProperty(""); // Return empty string if student is not found
//        });
//
//        senderFacultyColumn.setCellValueFactory(cellData -> {
//            UUID studentUuid = cellData.getValue().getStudentUuid();
//            Student student = studentList.findStudentByUuid(studentUuid);
//            if (student != null) {
//                UUID facultyUuid = student.getFacultyUuid();
//                Faculty faculty = facultyList.findFacultyByUuid(facultyUuid);
//                String facultyName = faculty.getFacultyName();
//                return new SimpleStringProperty(facultyName);
//            }
//            return new SimpleStringProperty(""); // Return empty string if student is not found
//        });
//
//        senderDepartmentColumn.setCellValueFactory(cellData -> {
//            UUID studentUuid = cellData.getValue().getStudentUuid();
//            Student student = studentList.findStudentByUuid(studentUuid);
//            if (student != null) {
//                UUID departmentUuid = student.getDepartmentUuid();
//                Department department = departmentList.findDepartmentByUuid(departmentUuid);
//                String departmentName = department.getDepartmentName();
//                return new SimpleStringProperty(departmentName);
//            }
//            return new SimpleStringProperty(""); // Return empty string if student is not found
//        });
//
//        typeColumn.setCellValueFactory(cellData -> {
//            String type = cellData.getValue().getType();
//            String mainType = type.split("T")[0];
//            return new SimpleStringProperty(mainType);
//        });
//
//        statusColumn.setCellValueFactory(new PropertyValueFactory<>("status"));
//        secondStatusColumn.setCellValueFactory(new PropertyValueFactory<>("secondStatus"));
//
//        requestsTableView.getItems().clear();
//        for(Request request: requestList.getRequests()) {
//            UUID studentUuid = request.getStudentUuid();
//            Student student = studentList.findStudentByUuid(studentUuid);
//            UUID departmentUuid = student.getDepartmentUuid();
//            if(departmentUuid.equals(departmentOfficer.getDepartmentUuid()) && request.getDate().equals(requestList.getRequestLatestDate(request.getUuid()).getDate())){
//                requestsTableView.getItems().add(request);
//            }
//        }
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
//    public void onSettingButtonClick() {
//        try {
//            FXRouter.goTo("setting");
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        }
//    }
//}