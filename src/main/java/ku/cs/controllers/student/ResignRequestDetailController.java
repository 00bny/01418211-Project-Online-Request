package ku.cs.controllers.student;

import javafx.fxml.FXML;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;
import javafx.stage.Modality;
import javafx.stage.Stage;
import ku.cs.models.*;
import ku.cs.services.*;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.rendering.ImageType;
import org.apache.pdfbox.rendering.PDFRenderer;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.UUID;

public class ResignRequestDetailController {

    @FXML
    private Circle circle;

    @FXML
    private ImageView KULogoView;

    @FXML
    private Label nameLabel;

    @FXML
    private Label roleLabel;

    @FXML
    private Label dateLabel;

    @FXML
    private Label timeLabel;

    @FXML
    private Label statusLabel;

    @FXML
    private Label reasonLabel;

    @FXML
    private Label rejectionReasonLabel;

    @FXML
    private Label rejectionLabel;

    @FXML
    private Label secondStatusLabel;

    @FXML
    private Button pdfButton;

    private UUID userUuid;

    private Student student;
    private Request request;
    private ResignRequest resignRequest;

    private StudentList studentList;
    private RequestList requestList;
    private ResignRequestList resignRequestList;

    private StudentListFileDatasource studentListDatasource;
    private ResignRequestListDatasource resignRequestListDatasource;

    @FXML
    public void initialize() {
        studentListDatasource = new StudentListFileDatasource("data","role","student.csv");
        studentList = studentListDatasource.readData();

        PassData passData = (PassData) FXRouter.getData();
        userUuid = passData.getUserUuid();
        UUID requestUuid;
        if(passData.getData() instanceof UUID){
            requestUuid = (UUID)passData.getData();
        }else{
            requestUuid = new UUID(0L, 0L);;
        }
        student = studentList.findStudentByUuid(userUuid);

        MenuUtil menuUtil = new MenuUtil(userUuid,requestUuid);
        menuUtil.setKULogo(KULogoView);
        menuUtil.setUserInfo(circle, nameLabel, roleLabel, student);
        menuUtil.createContextMenu(circle);

        nameLabel.setText(student.getName());
        roleLabel.setText(student.getRole());

        requestList = new RequestList();
        requestList.readRequest();

        request = requestList.findLatestRequestByUuid(requestUuid);
        resignRequest = (ResignRequest) request;

        resignRequestListDatasource = new ResignRequestListDatasource("data","request","resignation-request.csv");
        resignRequestList = resignRequestListDatasource.readData();

        String[] parts = resignRequest.getDate().split("T");
        dateLabel.setText(parts[0]);
        timeLabel.setText(parts[1]);
        statusLabel.setText(resignRequest.getStatus());
        reasonLabel.setText(resignRequest.getReason());
        secondStatusLabel.setText(resignRequest.getSecondStatus());

        pdfButton.setVisible(false);
        rejectionReasonLabel.setVisible(false);
        rejectionLabel.setVisible(false);
        if(!resignRequest.getStatus().equals("ใบคำร้องใหม่") && !resignRequest.getSecondStatus().equals("คำร้องถูกปฏิเสธ")){
            pdfButton.setVisible(true);
        }

        if(resignRequest.getSecondStatus().equals("คำร้องถูกปฏิเสธ")){
            rejectionLabel.setVisible(true);
            rejectionReasonLabel.setVisible(true);
            rejectionReasonLabel.setText(resignRequest.getRejectionReason());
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
    public void onCreateRequestButtonClick() {
        try {
            FXRouter.goTo("create-request",new PassData(userUuid));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void onBackButtonClick() {
        try {
            FXRouter.goTo("track-request",new PassData(userUuid));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void onPdfButtonClick() {
        String pdfFilePath = "data/request-pdf/" + resignRequest.getUuid().toString() + ".pdf";
        try {
            PdfReader pdfReader = new PdfReader();
            pdfReader.showPdf(pdfFilePath, 600, 800);
        }catch(IOException e) {
            throw new RuntimeException(e);
        }

    }


}
