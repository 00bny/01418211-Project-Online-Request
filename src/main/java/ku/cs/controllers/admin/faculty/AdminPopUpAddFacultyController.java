package ku.cs.controllers.admin.faculty;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import ku.cs.services.FXRouter;

import java.io.IOException;

public class AdminPopUpAddFacultyController {

    @FXML
    public void onButtonBackClick() {
        try {
            FXRouter.goTo("admin-add-faculty");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

}
