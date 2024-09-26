//package ku.cs.controllers;
//
//import javafx.event.ActionEvent;
//import javafx.event.EventHandler;
//import javafx.fxml.FXML;
//import javafx.scene.control.Label;
//import javafx.scene.control.MenuButton;
//import javafx.scene.control.MenuItem;
//import javafx.scene.image.Image;
//import javafx.scene.image.ImageView;
//import javafx.scene.paint.ImagePattern;
//import javafx.scene.shape.Circle;
//import ku.cs.models.Request;
//import ku.cs.models.RequestList;
//import ku.cs.services.Datasource;
//import ku.cs.services.FXRouter;
//import ku.cs.services.RequestListFileDatasource;
//
//import java.io.IOException;
//
//public class DepartmentOfficerManageRequestController {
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
//    private Datasource<RequestList> datasource;
//    private RequestList requestList;
//    private Request request;
//
//    @FXML
//    private MenuItem sendToHeadMenuItem;
//    @FXML
//    private MenuItem sendToDeanMenuItem;
//    @FXML
//    private MenuItem rejectMenuItem;
//
//    @FXML
//    public void initialize() {
//        Image image = new Image(getClass().getResource("/images/ku-white-logo.png").toString());
//        KULogoView.setImage(image);
//
//        Image profile = new Image(getClass().getResource("/images/profile.png").toString());
//        circle.setFill(new ImagePattern(profile));
//
//        datasource = new RequestListFileDatasource("data", "request-list.csv");
//        requestList = datasource.readData();
//        String id = (String) FXRouter.getData();
//        request = requestList.findRequestById(id);
//        showRequest(request);
//
//        sendToHeadMenuItem.setOnAction(this::onSendToHeadMenuItemClick);
//        sendToDeanMenuItem.setOnAction(this::onSendToDeanMenuItemClick);
//        rejectMenuItem.setOnAction(this::onRejectMenuItemClick);
//    }
//
//    public void onSendToHeadMenuItemClick(ActionEvent actionEvent) {
//        try {
//            Request request = new Request(
//                    requestIdLabel.getText(),
//                    requestTypeLabel.getText(),
//                    senderNameLabel.getText(),
//                    senderFacultyLabel.getText(),
//                    senderDepartmentLabel.getText()
//            );
//            FXRouter.goTo("department-officer-manage-request-send-to-head-page", request);
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        }
//    }
//
//    public void onSendToDeanMenuItemClick(ActionEvent actionEvent) {
//    }
//
//    public void onRejectMenuItemClick(ActionEvent actionEvent) {
//        try {
//            Request request = new Request(
//                    requestIdLabel.getText(),
//                    requestTypeLabel.getText(),
//                    senderNameLabel.getText(),
//                    senderFacultyLabel.getText(),
//                    senderDepartmentLabel.getText()
//            );
//            FXRouter.goTo("department-officer-manage-request-reject-page", request);
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        }
//    }
//
//    private void showRequest(Request request) {
//        requestIdLabel.setText(request.getId());
//        requestTypeLabel.setText(request.getType());
//        senderNameLabel.setText(request.getSenderName());
//        senderFacultyLabel.setText(request.getSenderFaculty());
//        senderDepartmentLabel.setText(request.getSenderDepartment());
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
//}
