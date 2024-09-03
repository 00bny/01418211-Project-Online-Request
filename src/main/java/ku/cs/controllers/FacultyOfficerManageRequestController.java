package ku.cs.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;
import ku.cs.models.Request;
import ku.cs.models.RequestList;
import ku.cs.services.Datasource;
import ku.cs.services.FXRouter;
import ku.cs.services.RequestListFileDatasource;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class FacultyOfficerManageRequestController implements Initializable {
    @FXML
    private ImageView KULogoView;
    @FXML
    private Circle circle;

    @FXML private Label requestIdLabel;
    @FXML private Label requestTypeLabel;
    @FXML private Label senderNameLabel;
    @FXML private Label senderFacultyLabel;
    @FXML private Label senderDepartmentLabel;

    private Datasource<RequestList> datasource;
    private RequestList requestList;
    private Request request;

    @FXML
    private ChoiceBox<String> operationChoiceBox;

    private String[] operation = {"อนุมัติโดยคณบดี", "คำร้องถูกปฏิเสธ"};

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        Image image = new Image(getClass().getResource("/images/ku-white-logo.png").toString());
        KULogoView.setImage(image);

        Image profile = new Image(getClass().getResource("/images/profile.png").toString());
        circle.setFill(new ImagePattern(profile));

        operationChoiceBox.getItems().addAll(operation);
        operationChoiceBox.setOnAction(this::onOperationChoice);

        datasource = new RequestListFileDatasource("data", "request-list.csv");
        requestList = datasource.readData();
        String id = (String) FXRouter.getData();
        request = requestList.findRequestById(id);
        showRequest(request);
    }

    private void showRequest(Request request) {
        requestIdLabel.setText(request.getId());
        requestTypeLabel.setText(request.getType());
        senderNameLabel.setText(request.getSenderName());
        senderFacultyLabel.setText(request.getSenderFaculty());
        senderDepartmentLabel.setText(request.getSenderDepartment());
    }


    public void onOperationChoice(ActionEvent actionEvent) {
        String operation = operationChoiceBox.getValue();
        if (operation.equals("อนุมัติโดยคณบดี")) {
            try {
                Request request = new Request(
                        requestIdLabel.getText(),
                        requestTypeLabel.getText(),
                        senderNameLabel.getText(),
                        senderFacultyLabel.getText(),
                        senderDepartmentLabel.getText()
                );
                FXRouter.goTo("faculty-officer-manage-request-send-to-dean-page", request);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        } else if (operation.equals("คำร้องถูกปฏิเสธ")) {
            try {
                Request request = new Request(
                        requestIdLabel.getText(),
                        requestTypeLabel.getText(),
                        senderNameLabel.getText(),
                        senderFacultyLabel.getText(),
                        senderDepartmentLabel.getText()
                );
                FXRouter.goTo("faculty-officer-manage-request-reject-page", request);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

    @FXML
    public void onRequestListMenuButtonClick() {
        try {
            FXRouter.goTo("faculty-officer-request-list-page");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void onApproverMenuButtonClick() {
        try {
            FXRouter.goTo("faculty-officer-manage-approver-page");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void onBackButtonClick() {
        try {
            FXRouter.goTo("faculty-officer-request-list-page");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
