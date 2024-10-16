//package ku.cs.controllers.facultyOfficer;
//
//import javafx.application.Application;
//import javafx.beans.property.SimpleStringProperty;
//import javafx.beans.value.ChangeListener;
//import javafx.beans.value.ObservableValue;
//import javafx.fxml.FXML;
//import javafx.scene.control.*;
//import javafx.scene.control.cell.PropertyValueFactory;
//import javafx.scene.image.Image;
//import javafx.scene.image.ImageView;
//import javafx.scene.paint.ImagePattern;
//import javafx.scene.shape.Circle;
//import javafx.stage.Stage;
//import ku.cs.models.*;
//import ku.cs.services.*;
//
//import java.io.IOException;
//import java.util.UUID;
//
//public class FacultyOfficerRequestListController {
//    @FXML private ImageView KULogoView;
//    @FXML private Circle circle;
//
//    private RequestListFileDatasource requestDatasource;
//    private StudentListFileDatasource studentDatasource;
//    private FacultyListFileDatasource facultyDatasource;
//    private DepartmentListFileDatasource departmentDatasource;
//    private FacultyOfficerListFileDatasource facultyOfficerDatasource;
//
//    private RequestList requestList;
//    private StudentList studentList;
//    private FacultyList facultyList;
//    private DepartmentList departmentList;
//
//    private FacultyOfficer facultyOfficer;
//    private FacultyOfficerList facultyOfficerList;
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
//        // Create the context menu and add actions
//        ContextMenu contextMenu = new ContextMenu();
//
//        MenuItem settings = new MenuItem("Settings");
//        MenuItem theme = new MenuItem("Change Theme");
//        MenuItem information = new MenuItem("Information");
//        MenuItem about = new MenuItem("About Us");
//        MenuItem signOut = new MenuItem("Sign Out");
//
//        contextMenu.getItems().addAll(settings, theme, information, about, signOut);
//
//        // Define actions for each menu item
//        settings.setOnAction(event -> {
//            System.out.println("Settings clicked!");
//        });
//
//        signOut.setOnAction(event -> {
//            System.out.println("Sign Out clicked!");
//            // Add sign out logic here
//        });
//
//        information.setOnAction(event -> {
//            System.out.println("Information clicked!");
//            // Add information logic here
//        });
//
//        circle.setOnMouseEntered(event -> {
//                circle.setStyle("-fx-stroke: white; -fx-stroke-width: 3;"); // Example styling on hover
//        });
//
//        // Show context menu when the circle is pressed
//        circle.setOnMousePressed(event -> {
//            System.out.println("Mouse is pressing the circle!");
//            circle.setStyle("-fx-stroke: white; -fx-stroke-width: 3;"); // Example styling on hover
//            contextMenu.show(circle, event.getScreenX(), event.getScreenY()); // Show the menu at the mouse location
//        });
//
//        // Set action when the mouse exits the circle area
//        circle.setOnMouseExited(event -> {
//            System.out.println("Mouse left the circle!");
//            circle.setStyle(""); // Reset styling when the mouse leaves
//            contextMenu.hide();
//        });
//
//        requestList = new RequestList();
//        requestList.readRequest();
//
////        requestDatasource = new RequestListFileDatasource("data", "request");
////        requestList = requestDatasource.readData();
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
//        facultyOfficerDatasource = new FacultyOfficerListFileDatasource("data", "role", "faculty-officer.csv");
//        facultyOfficerList = facultyOfficerDatasource.readData();
//
//        UUID uuid = FXRouter.getCurrentUserUuid();
//        facultyOfficer = facultyOfficerList.findFacultyOfficerByUuid(uuid);
//
//        nameLabel.setText(facultyOfficer.getName());
//        roleLabel.setText(facultyOfficer.getRole());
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
//                        if (requestType.equals("คำร้องทั่วไปTใบแทนปริญญาบัตรสูญหาย/ชำรุด"))
//                            FXRouter.goTo("faculty-officer-replace-certificate-request-page", selectedRequest.getUuid());
//                        else if (requestType.equals("คำร้องทั่วไปTเปลี่ยนชื่อตัว"))
//                            FXRouter.goTo("faculty-officer-change-name-request-page", selectedRequest.getUuid());
//                        else if (requestType.equals("คำร้องทั่วไปTเปลี่ยนชื่อสกุล"))
//                            FXRouter.goTo("faculty-officer-change-surname-request-page", selectedRequest.getUuid());
//                        else if (requestType.equals("คำร้องทั่วไปTอื่นๆ"))
//                            FXRouter.goTo("faculty-officer-other-request-page", selectedRequest.getUuid());
//                        else if (requestType.equals("คำร้องขอลาพักการศึกษา"))
//                            FXRouter.goTo("faculty-officer-absence-request-page", selectedRequest.getUuid());
//                        else if (requestType.equals("คำร้องขอลาออก"))
//                            FXRouter.goTo("faculty-officer-resign-request-page", selectedRequest.getUuid());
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
//            UUID facultyUuid = student.getFacultyUuid();
//            if(facultyUuid.equals(facultyOfficer.getFacultyUuid()) && request.getDate().equals(requestList.getRequestLatestDate(request.getUuid()).getDate())){
//                requestsTableView.getItems().add(request);
//            }
//        }
//    }
//
//    @FXML
//    public void onRequestListMenuButtonClick() {
//        try {
//            FXRouter.goTo("faculty-officer-request-list-page");
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        }
//    }
//
//    @FXML
//    public void onApproverMenuButtonClick() {
//        try {
//            FXRouter.goTo("faculty-officer-manage-approver-page");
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