package ku.cs.controllers.student;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;
import ku.cs.models.*;
import ku.cs.services.*;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.font.PDType0Font;
import org.apache.pdfbox.pdmodel.graphics.image.PDImageXObject;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Optional;
import java.util.UUID;

public class ReplaceCertificateRequestController {

    @FXML
    private Circle circle;

    @FXML
    private ImageView KULogoView;

    @FXML
    private Label nameLabel;

    @FXML
    private Label roleLabel;

    @FXML
    private RadioButton lostButton;

    @FXML
    private RadioButton damageButton;

    private ToggleGroup group = new ToggleGroup();

    private UUID userUuid;

    private Student student;
    private Faculty faculty;
    private Department department;

    private StudentList studentList;
    private AdvisorList advisorList;
    private ReplaceCertificateRequestList replaceCertificateRequestList;
    private FacultyList facultyList;
    private DepartmentList departmentList;

    private Datasource<StudentList> studentListDatasource;
    private Datasource<AdvisorList> advisorListDatasource;
    private Datasource<ReplaceCertificateRequestList> replaceCertificateRequestListDatasource;
    private Datasource<FacultyList> facultyDatasource;
    private Datasource<DepartmentList> departmentDatasource;


    private CustomAlert errorAlert;
    private CustomAlert confirmAlert;

    @FXML
    public void initialize() {
        Image logoPicture = new Image(getClass().getResource("/images/ku-white-logo.png").toString());
        KULogoView.setImage(logoPicture);

        studentListDatasource = new StudentListFileDatasource("data", "role", "student.csv");
        studentList = studentListDatasource.readData();
        facultyDatasource = new FacultyListFileDatasource("data", "faculty-and-department", "faculty.csv");
        facultyList = facultyDatasource.readData();
        departmentDatasource = new DepartmentListFileDatasource("data", "faculty-and-department", "department.csv");
        departmentList = departmentDatasource.readData();
        advisorListDatasource = new AdvisorListFileDatasource("data", "role", "advisor.csv");
        advisorList = advisorListDatasource.readData();

        PassData passData = (PassData) FXRouter.getData();
        userUuid = passData.getUserUuid();
        student = studentList.findStudentByUuid(userUuid);
        student = studentList.findStudentByUuid(userUuid);

        faculty = facultyList.findFacultyByUuid(student.getFacultyUuid());
        department = departmentList.findDepartmentByUuid(student.getDepartmentUuid());

        nameLabel.setText(student.getName());
        roleLabel.setText(student.getRole());

        String profilePicturePath = student.getProfile();
        CroppedImage croppedImageService = new CroppedImage();
        circle.setFill(croppedImageService.showImage(profilePicturePath));

        replaceCertificateRequestListDatasource = new ReplaceCertificateRequestListFileDatasource("data","request","replace-certificate-request.csv");
        replaceCertificateRequestList = replaceCertificateRequestListDatasource.readData();

        lostButton.setToggleGroup(group);
        damageButton.setToggleGroup(group);

        errorAlert = new CustomAlert(Alert.AlertType.ERROR);
        confirmAlert = new CustomAlert(Alert.AlertType.CONFIRMATION);
    }


    @FXML
    public void onSettingButtonClick() {
        try {
            FXRouter.goTo("setting", new PassData(userUuid));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void onTrackRequestButtonClick() {
        try {
            FXRouter.goTo("track-request", new PassData(userUuid));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void onBackButtonClick() {
        Optional<ButtonType> result = confirmAlert.confirmAlert("Warning", "โปรดยืนยันว่าท่านต้องการออกจากระบบ หากท่านออกจากระบบ ใบคำร้องนี้จะไม่ถูกบันทึก");
        if (result.get() == ButtonType.OK){
            try {
                FXRouter.goTo("create-request", new PassData(userUuid));
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

    @FXML
    public void onSubmitButtonClick() {
        RadioButton selectedRadioButton = (RadioButton) group.getSelectedToggle();

        if (selectedRadioButton != null) {
            String selectedText = selectedRadioButton.getText();

            LocalDateTime currentDateTime = LocalDateTime.now();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy'T'HH:mm:ss");
            String formattedDateTime = currentDateTime.format(formatter);

            UUID newRequestUuid = UUID.randomUUID();
            UUID defaultUuid = new UUID(0L, 0L);

            generatedPdf(newRequestUuid, currentDateTime, selectedText);

            replaceCertificateRequestList.addNewReplaceCertificateRequest(formattedDateTime,"ใบคำร้องใหม่","คำร้องส่งต่อให้อาจารย์ที่ปรึกษา", "คำร้องทั่วไปTใบแทนปริญญาบัตร", newRequestUuid, student.getUuid(), defaultUuid,null, selectedText);
            replaceCertificateRequestListDatasource.writeData(replaceCertificateRequestList);

            try {
                FXRouter.goTo("track-request", new PassData(userUuid));
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        } else {
            errorAlert.showAlert("Error","กรุณากรอกข้อมูลให้ครบทุกช่อง");
        }
    }

    public void generatedPdf(UUID newRequestUuid, LocalDateTime currentDateTime, String reason) {
        try {
            File file = new File("data/request-pdf/General-Request.pdf");
            PDDocument document = PDDocument.load(file);

            // Get the page you want to modify (0-based index)
            PDPage page = document.getPage(0);

            File fontFile = new File("data/font/Sarabun-Regular.ttf");
            PDType0Font thaiFont = PDType0Font.load(document, fontFile);

            PDPageContentStream contentStream = new PDPageContentStream(document, page, PDPageContentStream.AppendMode.APPEND, true, true);

            contentStream.setFont(thaiFont, 12);

            // Selected
            File imageFile = new File("data/image/selected.png");
            PDImageXObject pdImage = PDImageXObject.createFromFile(imageFile.getAbsolutePath(), document);
            contentStream.drawImage(pdImage, 75, 506, 13, 13);

            // Day
            contentStream.beginText();
            contentStream.newLineAtOffset(444, 692);
            contentStream.showText(String.valueOf(currentDateTime.getDayOfMonth()));
            contentStream.endText();

            // Month
            contentStream.beginText();
            contentStream.newLineAtOffset(482, 692);
            contentStream.showText(String.valueOf(currentDateTime.getMonthValue()));
            contentStream.endText();

            // Year
            contentStream.beginText();
            contentStream.newLineAtOffset(539, 692);
            contentStream.showText(String.valueOf(currentDateTime.getYear()));
            contentStream.endText();

            // Name
            contentStream.beginText();
            contentStream.newLineAtOffset(196, 638);
            contentStream.showText(student.getName());
            contentStream.endText();

            // Id
            int posX = 135;
            for (char ch : student.getId().toCharArray()) {
                contentStream.beginText();
                contentStream.newLineAtOffset(posX, 601);
                contentStream.showText(String.valueOf(ch));
                contentStream.endText();
                posX += 17;
            }

            // Faculty
            contentStream.beginText();
            contentStream.newLineAtOffset(407, 606);
            contentStream.showText(faculty.getFacultyName());
            contentStream.endText();

            // Department
            contentStream.beginText();
            contentStream.newLineAtOffset(94, 571);
            contentStream.showText(department.getDepartmentName());
            contentStream.endText();

            // Email
            contentStream.beginText();
            contentStream.newLineAtOffset(452, 571);
            contentStream.showText(student.getEmail());
            contentStream.endText();

            // reason
            if(reason.equals("สูญหาย")) {
                contentStream.drawImage(pdImage, 112, 488, 13, 13);
            } else if(reason.equals("ชำรุด")){
                contentStream.drawImage(pdImage, 112, 452, 13, 13);

            }

            contentStream.close();

            document.save("data/request-pdf/" + newRequestUuid.toString() + ".pdf");
            document.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

//    public static void main(String[] args) {
//        try {
//            // Load the PDF
//            PDDocument document = PDDocument.load(new File("data/request-pdf/General-Request-label.pdf"));
//
//            // Specify the text you want to find
//            String searchText = "D";
//
//            // Create an instance of MyTextStripper with the text to find
//            MyTextStripper myStripper = new MyTextStripper(searchText);
//            myStripper.setSortByPosition(true);
//
//            // Extract text and search for the specific text
//            myStripper.getText(document);
//
//            // Close the document
//            document.close();
//        } catch (IOException e) {
//            e.printStackTrace();
//        }
//    }

}
