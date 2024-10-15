package ku.cs.controllers.departmentOfficer.requestDetail;

import javafx.application.Platform;
import javafx.beans.property.SimpleStringProperty;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;
import javafx.stage.FileChooser;
import ku.cs.models.*;
import ku.cs.services.*;

import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ResourceBundle;
import java.util.UUID;

public class DepartmentOfficerResignRequestController implements Initializable {
    @FXML private ImageView KULogoView;
    @FXML private Circle circle;
    @FXML private ScrollPane scrollPane;
    @FXML private Label nameLabel;
    @FXML private Label roleLabel;

    @FXML private TableView<Request> requestStatusTableView;
    @FXML TableColumn<Request, String> statusColumn;
    @FXML TableColumn<Request, String> secondStatusColumn;
    @FXML TableColumn<Request, String> dateColumn;
    @FXML TableColumn<Request, String> timeColumn;

    @FXML private MenuButton selectApproverMenuButton;
    @FXML private Button addFileButton;
    @FXML private TextArea rejectTextArea;
    @FXML private Button approveButton;
    @FXML private Button sendButton;
    @FXML private Button rejectButton;

    @FXML private Label studentNameLabel;
    @FXML private Label studentIdLabel;
    @FXML private Label studentFacultyLabel;
    @FXML private Label studentDepartmentLabel;
    @FXML private Label reasonLabel;

    private ResignRequestListDatasource resignRequestDatasource;
    private StudentListFileDatasource studentDatasource;
    private FacultyListFileDatasource facultyDatasource;
    private DepartmentListFileDatasource departmentDatasource;
    private ApproverListFileDatasource approverDatasource;
    private DepartmentOfficerListFileDatasource departmentOfficerDatasource;

    private UUID requestUuid;
    private Request request;
    private RequestList requestList;
    private ResignRequestList resignRequestList;
    private ResignRequest resignRequest;

    private StudentList studentList;
    private FacultyList facultyList;
    private DepartmentList departmentList;
    private ApproverList approverList;
    private DepartmentOfficer departmentOfficer;
    private DepartmentOfficerList departmentOfficerList;

    private CustomAlert errorAlert;
    private CustomAlert confirmAlert;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        Image image = new Image(getClass().getResource("/images/ku-white-logo.png").toString());
        KULogoView.setImage(image);

        Image profile = new Image(getClass().getResource("/images/profile.png").toString());
        circle.setFill(new ImagePattern(profile));

        Platform.runLater(() -> {
            scrollPane.setVvalue(0.0);
        });

        requestList = new RequestList();
        requestList.readRequest();

        resignRequestDatasource = new ResignRequestListDatasource("data","request","resignation-request.csv");
        resignRequestList = resignRequestDatasource.readData();

        studentDatasource = new StudentListFileDatasource("data", "role", "student.csv");
        studentList = studentDatasource.readData();

        facultyDatasource = new FacultyListFileDatasource("data", "faculty-and-department", "faculty.csv");
        facultyList = facultyDatasource.readData();

        departmentDatasource = new DepartmentListFileDatasource("data", "faculty-and-department", "department.csv");
        departmentList = departmentDatasource.readData();

        approverDatasource = new ApproverListFileDatasource("data", "approver", "approver.csv");
        approverList = approverDatasource.readData();

        departmentOfficerDatasource = new DepartmentOfficerListFileDatasource("data", "role", "department-officer.csv");
        departmentOfficerList = departmentOfficerDatasource.readData();

        requestUuid = (UUID) FXRouter.getData();
        requestList.sort(new RequestDateComparator());
        request = requestList.findRequestByUuid(requestUuid);
        showRequestDetail(request);

        UUID uuid = FXRouter.getCurrentUserUuid();
        departmentOfficer = departmentOfficerList.findDepartmentOfficerByUuid(uuid);

        nameLabel.setText(departmentOfficer.getName());
        roleLabel.setText(departmentOfficer.getRole());

        showTable(resignRequestList);

        showSelectApproverMenuButton(approverList);

        errorAlert = new CustomAlert(Alert.AlertType.ERROR);
        confirmAlert = new CustomAlert(Alert.AlertType.CONFIRMATION);
    }

    private void showRequestDetail(Request request) {
        resignRequest = (ResignRequest) request;
        reasonLabel.setText(resignRequest.getReason());

        UUID studentUuid = request.getStudentUuid();
        Student student = studentList.findStudentByUuid(studentUuid);
        if (student != null) {
            String studentName = student.getName();
            studentNameLabel.setText(studentName);
            studentIdLabel.setText(student.getId());

            UUID facultyUuid = student.getFacultyUuid();
            Faculty faculty = facultyList.findFacultyByUuid(facultyUuid);
            String facultyName = faculty.getFacultyName();
            studentFacultyLabel.setText(facultyName);

            UUID departmentUuid = student.getDepartmentUuid();
            Department department = departmentList.findDepartmentByUuid(departmentUuid);
            String departmentName = department.getDepartmentName();
            studentDepartmentLabel.setText(departmentName);
        } else {
            studentNameLabel.setText("");
            studentIdLabel.setText("");
            studentFacultyLabel.setText("");
            studentDepartmentLabel.setText("");
        }
        if (request.getRejectionReason() != null) {
            rejectTextArea.setText(request.getRejectionReason());
        }

//        if (!request.getStatus().equals("อนุมัติโดยอาจารย์ที่ปรึกษา") && !request.getSecondStatus().equals("คำร้องส่งต่อให้หัวหน้าภาควิชา")) {
//            setDisable();
//        }
    }

    void setDisable() {
        selectApproverMenuButton.setDisable(true);
        addFileButton.setDisable(true);

        approveButton.setDisable(true);
        sendButton.setDisable(true);
        rejectButton.setDisable(true);
    }

    private void showTable(ResignRequestList resignRequestList) {
        statusColumn.setCellValueFactory(new PropertyValueFactory<>("status"));
        secondStatusColumn.setCellValueFactory(new PropertyValueFactory<>("secondStatus"));

        dateColumn.setCellValueFactory(cellData -> {
            String dateTime = cellData.getValue().getDate();
            return new SimpleStringProperty(dateTime.split("T")[0]);
        });

        timeColumn.setCellValueFactory(cellData -> {
            String dateTime = cellData.getValue().getDate();
            return new SimpleStringProperty(dateTime.split("T")[1]);
        });

        requestStatusTableView.getItems().clear();
        for(Request request: resignRequestList.getResignRequests()) {
            if(request.getUuid().equals(requestUuid)){
                requestStatusTableView.getItems().add(request);
            }
        }
    }

    private void showSelectApproverMenuButton(ApproverList approverList) {
        selectApproverMenuButton.getItems().clear();
        for (Approver approver : approverList.getApprovers()) {
            if (approver.getDepartmentUuid() != null && approver.getDepartmentUuid().equals(departmentOfficer.getDepartmentUuid())) {
                String shownApproverName = approver.getName();
                String position = approver.getPosition();
                MenuItem menuItem = new MenuItem(shownApproverName + " (" + position + ")");
                menuItem.setOnAction(e -> selectApproverMenuButton.setText(shownApproverName + " (" + position + ")"));
                selectApproverMenuButton.getItems().add(menuItem);
            }
        }
    }

    @FXML
    void onAddFileButtonClick(ActionEvent event) {
        FileChooser fileChooser = new FileChooser();
        File selectedFile = fileChooser.showOpenDialog(((Button) event.getSource()).getScene().getWindow());

        if (selectedFile != null) {
            String fileName = selectedFile.getName();
            addFileButton.setText(fileName);
        } else {
            addFileButton.setText("เลือกไฟล์");
        }
    }

    @FXML
    void onApproveButtonClick(ActionEvent event) {
        String approverName = selectApproverMenuButton.getText().split(" \\(")[0];
        UUID approverUuid = approverList.findApproverUuidByName(approverName);

        LocalDateTime currentDateTime = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy'T'HH:mm:ss");
        String formattedDateTime = currentDateTime.format(formatter);

        if (request.getStatus().equals("อนุมัติโดยอาจารย์ที่ปรึกษา") && request.getSecondStatus().equals("คำร้องส่งต่อให้หัวหน้าภาควิชา")) {
            if (!selectApproverMenuButton.getText().equals("เลือกผู้อนุมัติระดับภาควิชา") && !addFileButton.getText().equals("เลือกไฟล์")) {
                resignRequestList.addNewResignRequest(formattedDateTime, "อนุมัติโดยหัวหน้าภาควิชา", "คำร้องดำเนินการครบถ้วน", resignRequest.getType(), resignRequest.getUuid(), resignRequest.getStudentUuid(), approverUuid, null, resignRequest.getReason());
                resignRequestDatasource.writeData(resignRequestList);
                showTable(resignRequestList);
                confirmAlert.showAlert("Done!", "อนุมัติคำร้องเรียบร้อยแล้ว");
                setDisable();
            } else {
                errorAlert.showAlert("Error", "กรุณากรอกข้อมูลให้ครบทุกช่องก่อนอนุมัติคำร้อง");
            }
        }
        else if (request.getSecondStatus().equals("คำร้องดำเนินการครบถ้วน") || request.getSecondStatus().equals("คำร้องถูกปฏิเสธ")) {
            errorAlert.showAlert("Error", "ไม่สามารถอนุมัติคำร้องนี้ได้\nเนื่องจากคำร้องมีการดำเนินการครบถ้วนแล้ว");
        }
        else errorAlert.showAlert("Error","ไม่สามารถอนุมัติคำร้องนี้ได้\nเนื่องจากคำร้องยังไม่ถูกอนุมัติโดยอาจารย์ที่ปรึกษา");
    }

    @FXML
    void onSendButtonClick(ActionEvent event) {
        String approverName = selectApproverMenuButton.getText().split(" \\(")[0];
        UUID approverUuid = approverList.findApproverUuidByName(approverName);

        LocalDateTime currentDateTime = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy'T'HH:mm:ss");
        String formattedDateTime = currentDateTime.format(formatter);

        if (request.getStatus().equals("อนุมัติโดยอาจารย์ที่ปรึกษา") && request.getSecondStatus().equals("คำร้องส่งต่อให้หัวหน้าภาควิชา")) {
            if (!selectApproverMenuButton.getText().equals("เลือกผู้อนุมัติระดับภาควิชา") && !addFileButton.getText().equals("เลือกไฟล์")) {
                resignRequestList.addNewResignRequest(formattedDateTime, "อนุมัติโดยหัวหน้าภาควิชา", "คำร้องส่งต่อให้คณบดี", resignRequest.getType(), resignRequest.getUuid(), resignRequest.getStudentUuid(), approverUuid, null, resignRequest.getReason());
                resignRequestDatasource.writeData(resignRequestList);
                showTable(resignRequestList);
                confirmAlert.showAlert("Done!", "อนุมัติคำร้องเรียบร้อยแล้ว");
                setDisable();
            } else {
                errorAlert.showAlert("Error", "กรุณากรอกข้อมูลให้ครบทุกช่อง");
            }
        }
        else if (request.getSecondStatus().equals("คำร้องดำเนินการครบถ้วน") || request.getSecondStatus().equals("คำร้องถูกปฏิเสธ")) {
            errorAlert.showAlert("Error", "ไม่สามารถอนุมัติคำร้องนี้ได้\nเนื่องจากคำร้องมีการดำเนินการครบถ้วนแล้ว");
        }
        else errorAlert.showAlert("Error","ไม่สามารถอนุมัติคำร้องนี้ได้\nเนื่องจากคำร้องยังไม่ถูกอนุมัติโดยอาจารย์ที่ปรึกษา");
    }

    @FXML
    void onRejectButtonClick(ActionEvent event) {
        String approverName = selectApproverMenuButton.getText().split(" \\(")[0];
        UUID approverUuid = approverList.findApproverUuidByName(approverName);

        LocalDateTime currentDateTime = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy'T'HH:mm:ss");
        String formattedDateTime = currentDateTime.format(formatter);

        String rejectReason = rejectTextArea.getText();

        if (request.getStatus().equals("อนุมัติโดยอาจารย์ที่ปรึกษา") && request.getSecondStatus().equals("คำร้องส่งต่อให้หัวหน้าภาควิชา")) {
            if (!rejectReason.isEmpty()) {
                resignRequestList.addNewResignRequest(formattedDateTime, "ปฏิเสธโดยหัวหน้าภาควิชา", "คำร้องถูกปฏิเสธ", resignRequest.getType(), resignRequest.getUuid(), resignRequest.getStudentUuid(), approverUuid, rejectReason, resignRequest.getReason());
                resignRequestDatasource.writeData(resignRequestList);
                showTable(resignRequestList);
                confirmAlert.showAlert("Done!", "ปฏิเสธคำร้องเรียบร้อยแล้ว");
                setDisable();
            } else {
                errorAlert.showAlert("Error", "กรุณากรอกข้อมูลให้ครบทุกช่อง");
            }
        }
        else if (request.getSecondStatus().equals("คำร้องดำเนินการครบถ้วน") || request.getSecondStatus().equals("คำร้องถูกปฏิเสธ")) {
            errorAlert.showAlert("Error", "ไม่สามารถอนุมัติคำร้องนี้ได้\nเนื่องจากคำร้องมีการดำเนินการครบถ้วนแล้ว");
        }
        else errorAlert.showAlert("Error","ไม่สามารถอนุมัติคำร้องนี้ได้\nเนื่องจากคำร้องยังไม่ถูกอนุมัติโดยอาจารย์ที่ปรึกษา");
    }

    @FXML
    public void onRequestListMenuButtonClick() {
        try {
            FXRouter.goTo("department-officer-request-list-page");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void onApproverMenuButtonClick() {
        try {
            FXRouter.goTo("department-officer-manage-approver-page");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void onManageStudentMenuButtonClick() {
        try {
            FXRouter.goTo("department-officer-manage-student-page");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void onBackButtonClick() {
        try {
            FXRouter.goTo("department-officer-request-list-page");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
