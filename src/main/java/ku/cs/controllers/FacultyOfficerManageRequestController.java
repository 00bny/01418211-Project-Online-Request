package ku.cs.controllers;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ChoiceBox;

import java.net.URL;
import java.util.ResourceBundle;

public class FacultyOfficerManageRequestController implements Initializable {
    @FXML
    private ChoiceBox<String> operationChoiceBox;

    private String[] operation = {"อนุมัติโดยคณบดี", "คำร้องถูกปฏิเสธ"};

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        operationChoiceBox.getItems().addAll(operation);
    }
}
