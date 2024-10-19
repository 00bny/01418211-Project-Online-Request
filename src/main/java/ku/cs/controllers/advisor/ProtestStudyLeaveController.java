package ku.cs.controllers.advisor;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;
import ku.cs.controllers.student.LeaveOfAbsenceRequestDetailController;
import ku.cs.models.*;
import ku.cs.services.*;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.font.PDType0Font;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

public class ProtestStudyLeaveController {
    @FXML private Circle circle;
    @FXML private ImageView KULogoView;
    @FXML private Circle studentProfileCircle;
    @FXML private Label nameLabel;
    @FXML private Label roleLabel;

    private AdvisorListFileDatasource advisorListDatasource;
    private StudentListFileDatasource studentDatasource;
    private FacultyListFileDatasource facultyDatasource;
    private DepartmentListFileDatasource departmentDatasource;
    private LeaveOfAbsenceRequestListFileDatasource leaveOfAbsenceRequestDatasource;

    private AdvisorList advisorList;
    private StudentList studentList;
    private FacultyList facultyList;
    private DepartmentList departmentList;
    private RequestList requestList;
    private LeaveOfAbsenceRequestList leaveOfAbsenceRequestList;

    private UUID userUuid;
    private UUID requestUuid;
    private UUID studentUuid;

    private Advisor advisor;
    private LeaveOfAbsenceRequest leaveOfAbsenceRequest;
    private Request request;
    private Student student;
    private Faculty faculty;
    private Department department;

    @FXML private Label studentnameLabel;
    @FXML private Label studentidLabel;
    @FXML private Label studentfacultyLabel;
    @FXML private Label studentdepartmentLabel;
    @FXML private Label studentemailLabel;

    @FXML private Label requestDateLabel;
    @FXML private Label requestTimeLabel;
    @FXML private Label requestStatusLabel;

    @FXML private Label studentLeaveReasonLabel;
    @FXML private Label studentLeaveNumLabel;
    @FXML private Label studentLeaveFirstSemesterLabel;
    @FXML private Label studentLeaveFirstYearLabel;
    @FXML private Label studentLeaveLastSemesterLabel;
    @FXML private Label studentLeaveLastYearLabel;
    @FXML private Label studentLeaveRegisterSemesterLabel;
    @FXML private Label studentLeaveRegisterYearLabel;

    @FXML private TableView<LeaveOfAbsenceRequestCourse> courseTableView;
    @FXML TableColumn<LeaveOfAbsenceRequestCourse, String> courseCodeColumn;
    @FXML TableColumn<LeaveOfAbsenceRequestCourse, String> lecturerColumn;

    @FXML private TextArea rejectTextArea;
    private CustomAlert errorAlert;

    @FXML
    private void initialize() {
        advisorListDatasource = new AdvisorListFileDatasource("data","role","advisor.csv");
        advisorList = advisorListDatasource.readData();

        studentDatasource = new StudentListFileDatasource("data","role","student.csv");
        studentList = studentDatasource.readData();

        facultyDatasource = new FacultyListFileDatasource("data", "faculty-and-department", "faculty.csv");
        facultyList = facultyDatasource.readData();

        departmentDatasource = new DepartmentListFileDatasource("data", "faculty-and-department", "department.csv");
        departmentList = departmentDatasource.readData();

        leaveOfAbsenceRequestDatasource = new LeaveOfAbsenceRequestListFileDatasource("data", "request", "leave-of-absence-request.csv");
        leaveOfAbsenceRequestList = leaveOfAbsenceRequestDatasource.readData();

        PassData passData = (PassData) FXRouter.getData();
        userUuid = passData.getUserUuid();

        if(passData.getData() instanceof UUID){
            requestUuid = (UUID)passData.getData();
        }else{
            requestUuid = new UUID(0L, 0L);;
        }

        advisor = advisorList.findAdvisorByUuid(userUuid);

        MenuUtil menuUtil = new MenuUtil(userUuid, requestUuid);
        menuUtil.setKULogo(KULogoView);
        menuUtil.setUserInfo(circle, nameLabel, roleLabel, advisor);
        menuUtil.createContextMenu(circle);

        requestList = new RequestList();
        requestList.readRequest();

        request = requestList.findRequestByUuid(requestUuid);
        showRequest(request);

        student = studentList.findStudentByUuid(studentUuid);
        showStudent(request);

        if(request instanceof LeaveOfAbsenceRequest) {
            leaveOfAbsenceRequest = (LeaveOfAbsenceRequest)request;
        }

        errorAlert = new CustomAlert(Alert.AlertType.ERROR);
    }

    @FXML
    public void onApproveProtestButtonClick() {
        LocalDateTime currentDateTime = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy'T'HH:mm:ss");
        String formattedDateTime = currentDateTime.format(formatter);

        leaveOfAbsenceRequestList.addNewLeaveOfAbsenceRequest(formattedDateTime, "อนุมัติโดยอาจารย์ที่ปรึกษา", "คำร้องส่งต่อให้หัวหน้าภาควิชา", leaveOfAbsenceRequest.getType(), leaveOfAbsenceRequest.getUuid(), leaveOfAbsenceRequest.getStudentUuid(), userUuid, null, leaveOfAbsenceRequest.getReason(), leaveOfAbsenceRequest.getNumSemester(), leaveOfAbsenceRequest.getFromSemester(), leaveOfAbsenceRequest.getFromYear(), leaveOfAbsenceRequest.getToSemester(), leaveOfAbsenceRequest.getToYear(), leaveOfAbsenceRequest.getPresentSemester(), leaveOfAbsenceRequest.getPresentYear(), leaveOfAbsenceRequest.getCourses());
        leaveOfAbsenceRequestDatasource.writeData(leaveOfAbsenceRequestList);
        generatedPdf(leaveOfAbsenceRequest.getUuid(), currentDateTime, leaveOfAbsenceRequest.getReason(), leaveOfAbsenceRequest.getNumSemester(), leaveOfAbsenceRequest.getFromSemester(), leaveOfAbsenceRequest.getFromYear(), leaveOfAbsenceRequest.getToSemester(), leaveOfAbsenceRequest.getToYear(), leaveOfAbsenceRequest.getPresentSemester(), leaveOfAbsenceRequest.getPresentYear());

        try {
            FXRouter.goTo("protest-approve-page", new PassData(userUuid, leaveOfAbsenceRequest.getUuid()));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void onRejectProtestButtonClick() {
        String rejectReasonWithNewline = rejectTextArea.getText();
        String rejectReason = rejectReasonWithNewline.replace("\n", " ").replace("\r", " ");

        LocalDateTime currentDateTime = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy'T'HH:mm:ss");
        String formattedDateTime = currentDateTime.format(formatter);

        if (rejectReason.isEmpty()) {
            errorAlert.showAlert("Error", "กรุณากรอกเหตุผลที่ปฏิเสธก่อนปฏิเสธคำร้อง");
            return;
        }

        leaveOfAbsenceRequestList.addNewLeaveOfAbsenceRequest(formattedDateTime, "ปฏิเสธโดยอาจารย์ที่ปรึกษา", "คำร้องถูกปฏิเสธ", leaveOfAbsenceRequest.getType(), leaveOfAbsenceRequest.getUuid(), leaveOfAbsenceRequest.getStudentUuid(), userUuid, rejectReason, leaveOfAbsenceRequest.getReason(), leaveOfAbsenceRequest.getNumSemester(), leaveOfAbsenceRequest.getFromSemester(), leaveOfAbsenceRequest.getFromYear(), leaveOfAbsenceRequest.getToSemester(), leaveOfAbsenceRequest.getToYear(), leaveOfAbsenceRequest.getPresentSemester(), leaveOfAbsenceRequest.getPresentYear(), leaveOfAbsenceRequest.getCourses());
        leaveOfAbsenceRequestDatasource.writeData(leaveOfAbsenceRequestList);
        try {
            FXRouter.goTo("protest-approve-page", new PassData(userUuid, leaveOfAbsenceRequest.getUuid()));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void onBackToAdviserPageButtonClick() {
        try {
            FXRouter.goTo("advisor-page");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void onSettingButtonClick() {
        try {
            FXRouter.goTo("setting");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void onRequestListButtonClick() {
        try {
            FXRouter.goTo("advisor-request-list", new PassData(userUuid));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void showRequest(Request request) {
        String dateTime = request.getDate();
        String[] parts = dateTime.split("T");

        if (parts.length == 2) {
            String date = parts[0];
            String time = parts[1];

            requestDateLabel.setText(date);
            requestTimeLabel.setText(time);
        } else {
            requestDateLabel.setText("Invalid date");
            requestTimeLabel.setText("Invalid time");
        }
        requestStatusLabel.setText(request.getStatus());
        studentLeaveReasonLabel.setText(((LeaveOfAbsenceRequest)request).getReason());
        studentLeaveNumLabel.setText(((LeaveOfAbsenceRequest)request).getNumSemester());
        studentLeaveFirstSemesterLabel.setText(((LeaveOfAbsenceRequest)request).getFromSemester());
        studentLeaveFirstYearLabel.setText(((LeaveOfAbsenceRequest)request).getFromYear());
        studentLeaveLastSemesterLabel.setText(((LeaveOfAbsenceRequest)request).getToSemester());
        studentLeaveLastYearLabel.setText(((LeaveOfAbsenceRequest)request).getToYear());
        studentLeaveRegisterSemesterLabel.setText(((LeaveOfAbsenceRequest)request).getPresentSemester());
        studentLeaveRegisterYearLabel.setText(((LeaveOfAbsenceRequest)request).getPresentYear());

        showCourseTableView(request);
    }

    public void showStudent(Request request) {
        studentUuid = request.getStudentUuid();
        Student student = studentList.findStudentByUuid(studentUuid);

        studentnameLabel.setText(student.getName());
        studentidLabel.setText(student.getId());

        String studentProfilePath;
        if (student.getProfile() == null || student.getProfile().equals("null")) {
            studentProfilePath = "data/image/profile.png";
        } else {
            studentProfilePath = student.getProfile();
        }

        File profilePictureFile = new File(studentProfilePath);
        Image userPicture = new Image(profilePictureFile.toURI().toString());
        studentProfileCircle.setFill(new ImagePattern(userPicture));

        Faculty faculty = facultyList.findFacultyByUuid(student.getFacultyUuid());
        studentfacultyLabel.setText(faculty.getFacultyName());

        Department department = departmentList.findDepartmentByUuid(student.getDepartmentUuid());
        studentdepartmentLabel.setText(department.getDepartmentName());

        studentemailLabel.setText(student.getEmail());
    }

    public void showCourseTableView(Request request) {
        courseCodeColumn.setCellValueFactory(new PropertyValueFactory<>("courseCode"));
        lecturerColumn.setCellValueFactory(new PropertyValueFactory<>("lecturer"));

        courseTableView.getItems().clear();
        courseTableView.getItems().addAll(((LeaveOfAbsenceRequest)request).getCourses().getLeaveOfAbsenceRequestCourses());
    }

    public void generatedPdf(UUID newRequestUuid, LocalDateTime currentDateTime, String reason, String numSemester, String fromSemester, String fromYear, String toSemester, String toYear, String presentSemester, String presentYear) {
        try {
            File file = new File("data/request-pdf/Request-for-Leave-of-Absence-Request.pdf");
            PDDocument document = PDDocument.load(file);

            // Get the page you want to modify (0-based index)
            PDPage page = document.getPage(0);

            File fontFile = new File("data/font/THSarabunNew.ttf");
            PDType0Font thaiFont = PDType0Font.load(document, fontFile);

            PDPageContentStream contentStream = new PDPageContentStream(document, page, PDPageContentStream.AppendMode.APPEND, true, true);

            contentStream.setFont(thaiFont, 12);

            // Advisor
            Advisor advisor = advisorList.findAdvisorByUuid(student.getAdvisorUuid());
            contentStream.beginText();
            contentStream.newLineAtOffset(79, 715);
            contentStream.showText(advisor.getName());
            contentStream.endText();

            // Day
            contentStream.beginText();
            contentStream.newLineAtOffset(458, 727);
            contentStream.showText(String.valueOf(currentDateTime.getDayOfMonth()));
            contentStream.endText();

            // Month
            contentStream.beginText();
            contentStream.newLineAtOffset(493, 727);
            contentStream.showText(String.valueOf(currentDateTime.getMonthValue()));
            contentStream.endText();

            // Year
            contentStream.beginText();
            contentStream.newLineAtOffset(538, 727);
            contentStream.showText(String.valueOf(currentDateTime.getYear()));
            contentStream.endText();

            // Name
            contentStream.beginText();
            contentStream.newLineAtOffset(191, 680);
            contentStream.showText(student.getName());
            contentStream.endText();

            // Id
            int posX = 123;
            for (char ch : student.getId().toCharArray()) {
                contentStream.beginText();
                contentStream.newLineAtOffset(posX, 646);
                contentStream.showText(String.valueOf(ch));
                contentStream.endText();
                posX += 18;
            }

            // Faculty
            contentStream.beginText();
            contentStream.newLineAtOffset(417, 644);
            contentStream.showText(faculty.getFacultyName());
            contentStream.endText();

            // Department
            contentStream.beginText();
            contentStream.newLineAtOffset(94, 614);
            contentStream.showText(department.getDepartmentName());
            contentStream.endText();

            // Reason
            contentStream.beginText();
            contentStream.newLineAtOffset(92, 566);
            contentStream.showText(reason);
            contentStream.endText();

            // NumSemester
            contentStream.beginText();
            contentStream.newLineAtOffset(212, 531);
            contentStream.showText(numSemester);
            contentStream.endText();

            // fromSemester
            contentStream.beginText();
            contentStream.newLineAtOffset(334, 531);
            contentStream.showText(fromSemester);
            contentStream.endText();

            // fromYear
            contentStream.beginText();
            contentStream.newLineAtOffset(412, 531);
            contentStream.showText(fromYear);
            contentStream.endText();

            // toSemester
            contentStream.beginText();
            contentStream.newLineAtOffset(472, 531);
            contentStream.showText(toSemester);
            contentStream.endText();

            // toYear
            contentStream.beginText();
            contentStream.newLineAtOffset(547, 531);
            contentStream.showText(toYear);
            contentStream.endText();

            // presentSemester
            contentStream.beginText();
            contentStream.newLineAtOffset(199, 500);
            contentStream.showText(presentSemester);
            contentStream.endText();

            // presentYear
            contentStream.beginText();
            contentStream.newLineAtOffset(279, 500);
            contentStream.showText(presentYear);
            contentStream.endText();


            // Courses
            int posY = 427;
            int count = 1;
            for(LeaveOfAbsenceRequestCourse course : ((LeaveOfAbsenceRequest)request).getCourses().getLeaveOfAbsenceRequestCourses()) {
                if(count <= 5) {
                    contentStream.beginText();
                    contentStream.newLineAtOffset(52, posY);
                    contentStream.showText(course.getCourseCode());
                    contentStream.endText();

                    contentStream.beginText();
                    contentStream.newLineAtOffset(130, posY);
                    contentStream.showText(course.getLecturer());
                    contentStream.endText();
                }

                if(count == 6){
                    posY = 427;
                }

                if(count > 5){
                    contentStream.beginText();
                    contentStream.newLineAtOffset(317, posY);
                    contentStream.showText(course.getCourseCode());
                    contentStream.endText();

                    contentStream.beginText();
                    contentStream.newLineAtOffset(404, posY);
                    contentStream.showText(course.getLecturer());
                    contentStream.endText();
                }

                posY -= 22;
                count = count+1;
            }

            contentStream.close();

            document.save("data/request-pdf/" + newRequestUuid.toString() + ".pdf");
            document.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
