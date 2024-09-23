//package ku.cs.controllers.departmentOfficer;
//
//import javafx.fxml.FXML;
//import javafx.scene.control.Label;
//import javafx.scene.image.Image;
//import javafx.scene.image.ImageView;
//import javafx.scene.paint.ImagePattern;
//import javafx.scene.shape.Circle;
//import ku.cs.models.Request;
//import ku.cs.services.FXRouter;
//
//import java.io.IOException;
//
//public class DepartmentOfficerManageRequestSendToHeadController {
//    @FXML
//    private ImageView KULogoView;
//    @FXML
//    private Circle circle;
//
//    @FXML private Label requestIdLabel;
//    @FXML private Label requestTypeLabel;
//    @FXML private Label senderNameLabel;
//    @FXML private Label senderFacultyLabel;
//    @FXML private Label senderDepartmentLabel;
//
//    @FXML
//    public void initialize() {
//        Image image = new Image(getClass().getResource("/images/ku-white-logo.png").toString());
//        KULogoView.setImage(image);
//
//        Image profile = new Image(getClass().getResource("/images/profile.png").toString());
//        circle.setFill(new ImagePattern(profile));
//
//        try {
//            Request request = (Request) FXRouter.getData();
//
//            requestIdLabel.setText(request.getId());
//            requestTypeLabel.setText(request.getType());
//            senderNameLabel.setText(request.getSenderName());
//            senderFacultyLabel.setText(request.getSenderFaculty());
//            senderDepartmentLabel.setText(request.getSenderDepartment());
//
//        } catch (Exception e) {
//            e.printStackTrace();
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
//            FXRouter.goTo("department-officer-manage-request-page");
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        }
//    }
//}
