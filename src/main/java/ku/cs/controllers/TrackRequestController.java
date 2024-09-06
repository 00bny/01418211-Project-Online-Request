package ku.cs.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableView;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;
import ku.cs.models.Student;
import ku.cs.models.StudentList;
import ku.cs.models.User;
import ku.cs.services.FXRouter;

import java.io.IOException;

public class TrackRequestController {
    @FXML
    private Circle circle;

    @FXML
    private ImageView KULogoView;

    private Student student;
    private StudentList studentList;

    @FXML
    private Label nameLabel;

    @FXML
    public void initialize() {
        Image userPicture = new Image(getClass().getResource("/images/user.png").toString());
        Image logoPicture = new Image(getClass().getResource("/images/ku-white-logo.png").toString());
        circle.setFill(new ImagePattern(userPicture));
        KULogoView.setImage(logoPicture);


//        String username = (String) FXRouter.getData();
//        student = studentList.findStudentByUsername(username);

        //nameLabel.setText(student.getName());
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
    public void onCreateRequestButtonClick() {
        try {
            FXRouter.goTo("create-request");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
