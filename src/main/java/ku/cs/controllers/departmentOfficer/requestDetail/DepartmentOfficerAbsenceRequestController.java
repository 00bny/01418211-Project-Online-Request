//package ku.cs.controllers.departmentOfficer.requestDetail;
//
//import javafx.application.Platform;
//import javafx.beans.property.SimpleStringProperty;
//import javafx.event.ActionEvent;
//import javafx.fxml.FXML;
//import javafx.fxml.Initializable;
//import javafx.scene.control.*;
//import javafx.scene.control.cell.PropertyValueFactory;
//import javafx.scene.image.ImageView;
//import javafx.scene.shape.Circle;
//import javafx.stage.FileChooser;
//import ku.cs.models.*;
//import ku.cs.services.*;
//
//import java.io.File;
//import java.io.IOException;
//import java.net.URL;
//import java.nio.file.Files;
//import java.nio.file.Path;
//import java.nio.file.Paths;
//import java.nio.file.StandardCopyOption;
//import java.time.LocalDateTime;
//import java.time.format.DateTimeFormatter;
//import java.util.ResourceBundle;
//import java.util.UUID;
//
//public class DepartmentOfficerAbsenceRequestController implements Initializable {
//    @FXML
//    private ImageView KULogoView;
//    @FXML private Circle circle;
//    @FXML private ScrollPane scrollPane;
//    @FXML private Label nameLabel;
//    @FXML private Label roleLabel;
//
//    @FXML private TableView<Request> requestStatusTableView;
//    @FXML TableColumn<Request, String> statusColumn;
//    @FXML TableColumn<Request, String> secondStatusColumn;
//    @FXML TableColumn<Request, String> dateColumn;
//    @FXML TableColumn<Request, String> timeColumn;
//
//    @FXML private Button approveButton;
//    @FXML private MenuButton selectApproverMenuButton;
//    @FXML private Button addFileButton;
//    private File selectedFile;
//    @FXML private Button rejectButton;
//    @FXML private TextArea rejectTextArea;
//
//    @FXML private Label studentNameLabel;
//    @FXML private Label studentIdLabel;
//    @FXML private Label studentFacultyLabel;
//    @FXML private Label studentDepartmentLabel;
//    @FXML private Label reasonLabel;
//    @FXML private Label numSemesterLabel;
//    @FXML private Label fromSemesterLabel;
//    @FXML private Label fromYearLabel;
//    @FXML private Label toSemesterLabel;
//    @FXML private Label toYearLabel;
//    @FXML private Label presentSemesterLabel;
//    @FXML private TableView<LeaveOfAbsenceRequestCourse> courseTableView;
//    @FXML private TableColumn<LeaveOfAbsenceRequestCourse, String> courseCodeColumn;
//    @FXML private TableColumn<LeaveOfAbsenceRequestCourse, String> lecturerColumn;
//
//    @FXML
//    private Label presentYearLabel;
//    private LeaveOfAbsenceRequestListFileDatasource leaveOfAbsenceRequestDatasource;
//    private StudentListFileDatasource studentDatasource;
//    private FacultyListFileDatasource facultyDatasource;
//    private DepartmentListFileDatasource departmentDatasource;
//    private ApproverListFileDatasource approverDatasource;
//    private DepartmentOfficerListFileDatasource departmentOfficerDatasource;
//
//    private UUID requestUuid;
//    private Request request;
//    private RequestList requestList;
//    private LeaveOfAbsenceRequestList leaveOfAbsenceRequestList;
//    private LeaveOfAbsenceRequest leaveOfAbsenceRequest;
//    private LeaveOfAbsenceRequestCourseList courses;
//
//    private StudentList studentList;
//    private FacultyList facultyList;
//    private DepartmentList departmentList;
//    private ApproverList approverList;
//    private DepartmentOfficer departmentOfficer;
//    private DepartmentOfficerList departmentOfficerList;
//
//    private CustomAlert errorAlert;
//    private CustomAlert informationAlert;
//
//    @Override
//    public void initialize(URL url, ResourceBundle resourceBundle) {
//        // set the scrollPane to start at the top of page
//        Platform.runLater(() -> {
//            scrollPane.setVvalue(0.0);
//        });
//
//        // load the data
//        requestList = new RequestList();
//        requestList.readRequest();
//
//        leaveOfAbsenceRequestDatasource = new LeaveOfAbsenceRequestListFileDatasource("data","request","leave-of-absence-request.csv");
//        leaveOfAbsenceRequestList = leaveOfAbsenceRequestDatasource.readData();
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
//        approverDatasource = new ApproverListFileDatasource("data", "approver", "approver.csv");
//        approverList = approverDatasource.readData();
//
//        departmentOfficerDatasource = new DepartmentOfficerListFileDatasource("data","role", "department-officer.csv");
//        departmentOfficerList = departmentOfficerDatasource.readData();
//
//        // find current user login and set the menu bar
//        UUID uuid = FXRouter.getCurrentUserUuid();
//        departmentOfficer = departmentOfficerList.findDepartmentOfficerByUuid(uuid);
//
//        MenuUtil.setKULogo(KULogoView);
//        MenuUtil.setUserInfo(circle, nameLabel, roleLabel, departmentOfficer);
//        MenuUtil.createContextMenu(circle);
//
//        // alert initialization
//        errorAlert = new CustomAlert(Alert.AlertType.ERROR);
//        informationAlert = new CustomAlert(Alert.AlertType.INFORMATION);
//
//        // contents shown in this page
//        requestUuid = (UUID) FXRouter.getData();
//        requestList.sort(new RequestDateComparator());
//        request = requestList.findRequestByUuid(requestUuid);
//        showRequestDetail(request);
//
//        showTable(leaveOfAbsenceRequestList);
//
//        showSelectApproverMenuButton(approverList);
//    }
//
//    private void showRequestDetail(Request request) {
//        // show details depending on the request type
//        leaveOfAbsenceRequest = (LeaveOfAbsenceRequest) request;
//        reasonLabel.setText(leaveOfAbsenceRequest.getReason());
//        numSemesterLabel.setText(leaveOfAbsenceRequest.getNumSemester());
//        fromSemesterLabel.setText(leaveOfAbsenceRequest.getFromSemester());
//        fromYearLabel.setText(leaveOfAbsenceRequest.getFromYear());
//        toSemesterLabel.setText(leaveOfAbsenceRequest.getToSemester());
//        toYearLabel.setText(leaveOfAbsenceRequest.getToYear());
//        presentSemesterLabel.setText(leaveOfAbsenceRequest.getPresentSemester());
//        presentYearLabel.setText(leaveOfAbsenceRequest.getPresentYear());
//
//        // showCourseTable
//        courseCodeColumn.setCellValueFactory(new PropertyValueFactory<>("courseCode"));
//        lecturerColumn.setCellValueFactory(new PropertyValueFactory<>("lecturer"));
//        courseTableView.getItems().clear();
//        courseTableView.getItems().addAll(leaveOfAbsenceRequest.getCourses().getLeaveOfAbsenceRequestCourses());
//
//        // all requests show these details
//        UUID studentUuid = request.getStudentUuid();
//        Student student = studentList.findStudentByUuid(studentUuid);
//        if (student != null) {
//            String studentName = student.getName();
//            studentNameLabel.setText(studentName);
//            studentIdLabel.setText(student.getId());
//
//            UUID facultyUuid = student.getFacultyUuid();
//            Faculty faculty = facultyList.findFacultyByUuid(facultyUuid);
//            String facultyName = faculty.getFacultyName();
//            studentFacultyLabel.setText(facultyName);
//
//            UUID departmentUuid = student.getDepartmentUuid();
//            Department department = departmentList.findDepartmentByUuid(departmentUuid);
//            String departmentName = department.getDepartmentName();
//            studentDepartmentLabel.setText(departmentName);
//        } else {
//            studentNameLabel.setText("");
//            studentIdLabel.setText("");
//            studentFacultyLabel.setText("");
//            studentDepartmentLabel.setText("");
//        }
//        if (request.getRejectionReason() != null && !request.getRejectionReason().equals("null")) {
//            rejectTextArea.setText(request.getRejectionReason());
//        }
//    }
//
//    void setDisable() {
//        selectApproverMenuButton.setDisable(true);
//        addFileButton.setDisable(true);
//        rejectTextArea.setDisable(true);
//
//        approveButton.setDisable(true);
//        rejectButton.setDisable(true);
//    }
//
//    private void showTable(LeaveOfAbsenceRequestList leaveOfAbsenceRequestList) {
//        statusColumn.setCellValueFactory(new PropertyValueFactory<>("status"));
//        secondStatusColumn.setCellValueFactory(new PropertyValueFactory<>("secondStatus"));
//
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
//        requestStatusTableView.getItems().clear();
//        for(Request request: leaveOfAbsenceRequestList.getLeaveOfAbsenceRequests()) {
//            if(request.getUuid().equals(requestUuid)){
//                requestStatusTableView.getItems().add(request);
//            }
//        }
//    }
//
//    private void showSelectApproverMenuButton(ApproverList approverList) {
//        selectApproverMenuButton.getItems().clear();
//        for (Approver approver : approverList.getApprovers()) {
//            if (approver.getDepartmentUuid() != null && approver.getDepartmentUuid().equals(departmentOfficer.getDepartmentUuid())) {
//                String shownApproverName = approver.getName();
//                String position = approver.getPosition();
//                MenuItem menuItem = new MenuItem(shownApproverName + " (" + position + ")");
//                menuItem.setOnAction(e -> selectApproverMenuButton.setText(shownApproverName + " (" + position + ")"));
//                selectApproverMenuButton.getItems().add(menuItem);
//            }
//        }
//    }
//
//    @FXML
//    void onAddFileButtonClick(ActionEvent event) {
//        FileChooser fileChooser = new FileChooser();
//        selectedFile = fileChooser.showOpenDialog(((Button) event.getSource()).getScene().getWindow());
//
//        if (selectedFile != null) {
//            String fileName = selectedFile.getName();
//            addFileButton.setText(fileName);
//        } else {
//            addFileButton.setText("เลือกไฟล์");
//        }
//    }
//
//    @FXML
//    void onApproveButtonClick(ActionEvent event) {
//        String approverName = selectApproverMenuButton.getText().split(" \\(")[0];
//        UUID approverUuid = approverList.findApproverUuidByName(approverName);
//
//        LocalDateTime currentDateTime = LocalDateTime.now();
//        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy'T'HH:mm:ss");
//        String formattedDateTime = currentDateTime.format(formatter);
//
//        if (request.getSecondStatus().equals("คำร้องดำเนินการครบถ้วน") || request.getSecondStatus().equals("คำร้องถูกปฏิเสธ")) {
//            errorAlert.showAlert("Error", "ไม่สามารถอนุมัติคำร้องนี้ได้\nเนื่องจากคำร้องมีการดำเนินการครบถ้วนแล้วหรือถูกปฏิเสธ");
//            return;
//        }
//
//        if (!request.getStatus().equals("อนุมัติโดยอาจารย์ที่ปรึกษา") && !request.getSecondStatus().equals("คำร้องส่งต่อให้หัวหน้าภาควิชา")) {
//            errorAlert.showAlert("Error", "ไม่สามารถอนุมัติคำร้องนี้ได้\nเนื่องจากคำร้องยังไม่ถูกอนุมัติโดยอาจารย์ที่ปรึกษา");
//            return;
//        }
//
//        if (selectedFile == null && selectApproverMenuButton.getText().equals("เลือกผู้อนุมัติระดับภาควิชา")) {
//            errorAlert.showAlert("Error", "กรุณากรอกข้อมูลให้ครบทุกช่องก่อนอนุมัติคำร้อง");
//            return;
//        }
//
//        if (selectedFile != null) {
//            File documentsDirectory = new File("data/documents");
//            if (!documentsDirectory.exists()) {
//                documentsDirectory.mkdirs();
//            }
//            Path destinationPath = Paths.get(documentsDirectory.getAbsolutePath(), selectedFile.getName());
//            try {
//                Files.copy(selectedFile.toPath(), destinationPath, StandardCopyOption.REPLACE_EXISTING);
//            } catch (IOException e) {
//                e.printStackTrace();
//                errorAlert.showAlert("Error", "ไม่สามารถบันทึกไฟล์ได้: " + e.getMessage());
//                return;
//            }
//        } else {
//            errorAlert.showAlert("Error", "กรุณาเลือกไฟล์ก่อนอนุมัติคำร้อง");
//            return;
//        }
//
//        if (selectApproverMenuButton.getText().equals("เลือกผู้อนุมัติระดับภาควิชา")) {
//            errorAlert.showAlert("Error", "กรุณาเลือกผู้อนุมัติก่อนอนุมัติคำร้อง");
//            return;
//        }
//
//        if (request.getStatus().equals("อนุมัติโดยอาจารย์ที่ปรึกษา") && request.getSecondStatus().equals("คำร้องส่งต่อให้หัวหน้าภาควิชา")) {
//            leaveOfAbsenceRequestList.addNewLeaveOfAbsenceRequest(formattedDateTime, "อนุมัติโดยหัวหน้าภาควิชา", "คำร้องดำเนินการครบถ้วน", leaveOfAbsenceRequest.getType(), leaveOfAbsenceRequest.getUuid(), leaveOfAbsenceRequest.getStudentUuid(), approverUuid, null, leaveOfAbsenceRequest.getReason(), leaveOfAbsenceRequest.getNumSemester(), leaveOfAbsenceRequest.getFromSemester(), leaveOfAbsenceRequest.getFromYear(), leaveOfAbsenceRequest.getToSemester(), leaveOfAbsenceRequest.getToYear(), leaveOfAbsenceRequest.getPresentSemester(), leaveOfAbsenceRequest.getPresentYear(), courses);
//            leaveOfAbsenceRequestDatasource.writeData(leaveOfAbsenceRequestList);
//            showTable(leaveOfAbsenceRequestList);
//            informationAlert.showAlert("Done!", "อนุมัติคำร้องเรียบร้อยแล้ว");
//            setDisable();
//        }
//    }
//
//    @FXML
//    void onSendButtonClick(ActionEvent event) {
//        String approverName = selectApproverMenuButton.getText().split(" \\(")[0];
//        UUID approverUuid = approverList.findApproverUuidByName(approverName);
//
//        LocalDateTime currentDateTime = LocalDateTime.now();
//        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy'T'HH:mm:ss");
//        String formattedDateTime = currentDateTime.format(formatter);
//
//        if (request.getSecondStatus().equals("คำร้องดำเนินการครบถ้วน") || request.getSecondStatus().equals("คำร้องถูกปฏิเสธ")) {
//            errorAlert.showAlert("Error", "ไม่สามารถอนุมัติคำร้องนี้ได้\nเนื่องจากคำร้องมีการดำเนินการครบถ้วนแล้วหรือถูกปฏิเสธ");
//            return;
//        }
//
//        if (!request.getStatus().equals("อนุมัติโดยอาจารย์ที่ปรึกษา") && !request.getSecondStatus().equals("คำร้องส่งต่อให้หัวหน้าภาควิชา")) {
//            errorAlert.showAlert("Error", "ไม่สามารถอนุมัติคำร้องนี้ได้\nเนื่องจากคำร้องยังไม่ถูกอนุมัติโดยอาจารย์ที่ปรึกษา");
//            return;
//        }
//
//        if (selectedFile == null && selectApproverMenuButton.getText().equals("เลือกผู้อนุมัติระดับภาควิชา")) {
//            errorAlert.showAlert("Error", "กรุณากรอกข้อมูลให้ครบทุกช่องก่อนอนุมัติคำร้อง");
//            return;
//        }
//
//        if (selectedFile != null) {
//            File documentsDirectory = new File("data/documents");
//            if (!documentsDirectory.exists()) {
//                documentsDirectory.mkdirs();
//            }
//            Path destinationPath = Paths.get(documentsDirectory.getAbsolutePath(), selectedFile.getName());
//            try {
//                Files.copy(selectedFile.toPath(), destinationPath, StandardCopyOption.REPLACE_EXISTING);
//            } catch (IOException e) {
//                e.printStackTrace();
//                errorAlert.showAlert("Error", "ไม่สามารถบันทึกไฟล์ได้: " + e.getMessage());
//                return;
//            }
//        } else {
//            errorAlert.showAlert("Error", "กรุณาเลือกไฟล์ก่อนอนุมัติคำร้อง");
//            return;
//        }
//
//        if (selectApproverMenuButton.getText().equals("เลือกผู้อนุมัติระดับภาควิชา")) {
//            errorAlert.showAlert("Error", "กรุณาเลือกผู้อนุมัติก่อนอนุมัติคำร้อง");
//            return;
//        }
//
//        if (request.getStatus().equals("อนุมัติโดยอาจารย์ที่ปรึกษา") && request.getSecondStatus().equals("คำร้องส่งต่อให้หัวหน้าภาควิชา")) {
//            leaveOfAbsenceRequestList.addNewLeaveOfAbsenceRequest(formattedDateTime, "อนุมัติโดยหัวหน้าภาควิชา", "คำร้องส่งต่อให้คณบดี", leaveOfAbsenceRequest.getType(), leaveOfAbsenceRequest.getUuid(), leaveOfAbsenceRequest.getStudentUuid(), approverUuid, null, leaveOfAbsenceRequest.getReason(), leaveOfAbsenceRequest.getNumSemester(), leaveOfAbsenceRequest.getFromSemester(), leaveOfAbsenceRequest.getFromYear(), leaveOfAbsenceRequest.getToSemester(), leaveOfAbsenceRequest.getToYear(), leaveOfAbsenceRequest.getPresentSemester(), leaveOfAbsenceRequest.getPresentYear(), courses);
//            leaveOfAbsenceRequestDatasource.writeData(leaveOfAbsenceRequestList);
//            showTable(leaveOfAbsenceRequestList);
//            informationAlert.showAlert("Done!", "อนุมัติคำร้องเรียบร้อยแล้ว");
//            setDisable();
//        }
//    }
//
//    @FXML
//    void onRejectButtonClick(ActionEvent event) {
//        String rejectReason = rejectTextArea.getText();
//
//        LocalDateTime currentDateTime = LocalDateTime.now();
//        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy'T'HH:mm:ss");
//        String formattedDateTime = currentDateTime.format(formatter);
//
//        String approverName = selectApproverMenuButton.getText().split(" \\(")[0];
//        UUID approverUuid = approverList.findApproverUuidByName(approverName);
//
//        if (request.getSecondStatus().equals("คำร้องดำเนินการครบถ้วน") || request.getSecondStatus().equals("คำร้องถูกปฏิเสธ")) {
//            errorAlert.showAlert("Error", "ไม่สามารถปฏิเสธคำร้องนี้ได้\nเนื่องจากคำร้องมีการดำเนินการครบถ้วนแล้วหรือถูกปฏิเสธ");
//            return;
//        }
//
//        if (!request.getStatus().equals("อนุมัติโดยอาจารย์ที่ปรึกษา") && !request.getSecondStatus().equals("คำร้องส่งต่อให้หัวหน้าภาควิชา")) {
//            errorAlert.showAlert("Error", "ไม่สามารถปฏิเสธคำร้องนี้ได้\nเนื่องจากคำร้องยังไม่ถูกอนุมัติโดยอาจารย์ที่ปรึกษา");
//            return;
//        }
//
//        if (selectApproverMenuButton.getText().equals("เลือกผู้อนุมัติระดับคณะ") && rejectReason.isEmpty()) {
//            errorAlert.showAlert("Error", "กรุณากรอกข้อมูลให้ครบทุกช่องก่อนปฏิเสธคำร้อง");
//            return;
//        }
//
//        if (selectApproverMenuButton.getText().equals("เลือกผู้อนุมัติระดับภาควิชา")) {
//            errorAlert.showAlert("Error", "กรุณาเลือกผู้อนุมัติก่อนปฏิเสธคำร้อง");
//            return;
//        }
//
//        if (rejectReason.isEmpty()) {
//            errorAlert.showAlert("Error", "กรุณากรอกเหตุผลที่ปฏิเสธก่อนปฏิเสธคำร้อง");
//            return;
//        }
//
//        if (request.getStatus().equals("อนุมัติโดยอาจารย์ที่ปรึกษา") && request.getSecondStatus().equals("คำร้องส่งต่อให้หัวหน้าภาควิชา")) {
//            leaveOfAbsenceRequestList.addNewLeaveOfAbsenceRequest(formattedDateTime, "ปฏิเสธโดยหัวหน้าภาควิชา", "คำร้องถูกปฏิเสธ", leaveOfAbsenceRequest.getType(), leaveOfAbsenceRequest.getUuid(), leaveOfAbsenceRequest.getStudentUuid(), approverUuid, rejectReason, leaveOfAbsenceRequest.getReason(), leaveOfAbsenceRequest.getNumSemester(), leaveOfAbsenceRequest.getFromSemester(), leaveOfAbsenceRequest.getFromYear(), leaveOfAbsenceRequest.getToSemester(), leaveOfAbsenceRequest.getToYear(), leaveOfAbsenceRequest.getPresentSemester(), leaveOfAbsenceRequest.getPresentYear(), courses);
//            leaveOfAbsenceRequestDatasource.writeData(leaveOfAbsenceRequestList);
//            showTable(leaveOfAbsenceRequestList);
//            informationAlert.showAlert("Done!", "ปฏิเสธคำร้องเรียบร้อยแล้ว");
//            setDisable();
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
//    public void onBackButtonClick() {
//        try {
//            FXRouter.goTo("department-officer-request-list-page");
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        }
//    }
//
//    @FXML
//    public void onShowPdfButtonClick() {}
//}
