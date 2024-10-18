package ku.cs.controllers.advisor;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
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

public class ProtestChangeSurnameDetailController {
    @FXML
    private Circle circle;

    @FXML
    private ImageView KULogoView;

    @FXML
    private Label nameLabel;

    @FXML
    private Label roleLabel;

    @FXML
    private Label oldSurnameThaiTextField;

    @FXML
    private Label newSurnameThaiTextField;

    @FXML
    private Label oldSurnameEngTextField;

    @FXML
    private Label newSurnameEngTextField;

    private UUID userUuid;

    private Advisor advisor;
    private Student student;
    private Faculty faculty;
    private Department department;
    private ChangeSurnameRequest changeSurnameRequest;

    private StudentList studentList;
    private AdvisorList advisorList;
    private ChangeSurnameRequestList changeSurnameRequestList;
    private FacultyList facultyList;
    private DepartmentList departmentList;

    private Datasource<StudentList> studentListDatasource;
    private Datasource<AdvisorList> advisorListDatasource;
    private Datasource<ChangeSurnameRequestList> changeSurnameRequestListDatasource;
    private Datasource<FacultyList> facultyDatasource;
    private Datasource<DepartmentList> departmentDatasource;

    private CustomAlert errorAlert;
    private CustomAlert confirmAlert;

    @FXML
    public void initialize() {
        Image logoPicture = new Image(getClass().getResource("/images/ku-white-logo.png").toString());
        KULogoView.setImage(logoPicture);

        advisorListDatasource = new AdvisorListFileDatasource("data","role","advisor.csv");
        advisorList = advisorListDatasource.readData();
        facultyDatasource = new FacultyListFileDatasource("data", "faculty-and-department", "faculty.csv");
        facultyList = facultyDatasource.readData();
        departmentDatasource = new DepartmentListFileDatasource("data", "faculty-and-department", "department.csv");
        departmentList = departmentDatasource.readData();

        PassData passData = (PassData) FXRouter.getData();
        userUuid = passData.getUserUuid();
        advisor  = advisorList.findAdvisorByUuid(userUuid);

        faculty = facultyList.findFacultyByUuid(student.getFacultyUuid());
        department = departmentList.findDepartmentByUuid(student.getDepartmentUuid());

        nameLabel.setText(student.getName());
        roleLabel.setText(student.getRole());

        MenuUtil menuUtil = new MenuUtil(userUuid);
        menuUtil.setKULogo(KULogoView);
        menuUtil.setUserInfo(circle, nameLabel, roleLabel, advisor);
        menuUtil.createContextMenu(circle);

        changeSurnameRequestListDatasource = new ChangeSurnameRequestListFileDatasource("data","request","change-surname-request.csv");
        changeSurnameRequestList = changeSurnameRequestListDatasource.readData();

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
        String oldSurnameThai = oldSurnameThaiTextField.getText();
        String newSurnameThai = newSurnameThaiTextField.getText();
        String oldSurnameEng = oldSurnameEngTextField.getText();
        String newSurnameEng = newSurnameEngTextField.getText();

        if (oldSurnameThai.isEmpty() || newSurnameThai.isEmpty() || oldSurnameEng.isEmpty() || newSurnameEng.isEmpty()) {
            errorAlert.showAlert("Error","กรุณากรอกข้อมูลให้ครบทุกช่อง");
            return;
        }

        LocalDateTime currentDateTime = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy'T'HH:mm:ss");
        String formattedDateTime = currentDateTime.format(formatter);

        UUID newRequestUuid = UUID.randomUUID();
        UUID defaultUuid = new UUID(0L, 0L);

        generatedPdf(newRequestUuid, currentDateTime, oldSurnameThai, newSurnameThai, oldSurnameEng, newSurnameEng);

        changeSurnameRequestList.addNewChangeSurnameRequest(formattedDateTime, "ใบคำร้องใหม่","คำร้องส่งต่อให้อาจารย์ที่ปรึกษา", "คำร้องทั่วไปTเปลี่ยนชื่อสกุล", newRequestUuid, student.getUuid(), defaultUuid, null, oldSurnameThai, newSurnameThai, oldSurnameEng, newSurnameEng);
        changeSurnameRequestListDatasource.writeData(changeSurnameRequestList);
        try {
            FXRouter.goTo("track-request", new PassData(userUuid));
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

    @FXML
    public void onBackToAdviserPageButtonClick() {
        try {
            FXRouter.goTo("advisor-page", new PassData(userUuid));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void onSeeStudentPersonalButtonClick() {
        try {
            FXRouter.goTo("student-personal", new PassData(userUuid));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void onPdfButtonClick() {
        String pdfFilePath = "data/request-pdf/" + changeSurnameRequest.getUuid().toString() + ".pdf";
        try {
            PdfReader pdfReader = new PdfReader();
            pdfReader.showPdf(pdfFilePath, 600, 800);
        }catch(IOException e) {
            throw new RuntimeException(e);
        }

    }

    public void generatedPdf(UUID newRequestUuid, LocalDateTime currentDateTime, String oldSurnameThai, String newSurnameThai, String oldSurnameEng, String newSurnameEng) {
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
            contentStream.drawImage(pdImage, 75, 318, 13, 13);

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

            // oldSurnameThai
            contentStream.beginText();
            contentStream.newLineAtOffset(120, 291);
            contentStream.showText(oldSurnameThai);
            contentStream.endText();

            // newSurnameThai
            contentStream.beginText();
            contentStream.newLineAtOffset(315, 291);
            contentStream.showText(newSurnameThai);
            contentStream.endText();

            // oldSurnameEng
            contentStream.beginText();
            contentStream.newLineAtOffset(120, 267);
            contentStream.showText(oldSurnameEng);
            contentStream.endText();

            // newSurnameEng
            contentStream.beginText();
            contentStream.newLineAtOffset(315, 267);
            contentStream.showText(newSurnameEng);
            contentStream.endText();

            contentStream.close();

            document.save("data/request-pdf/" + newRequestUuid.toString() + ".pdf");
            document.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
