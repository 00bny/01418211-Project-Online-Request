package ku.cs.controllers.general;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import ku.cs.models.User;
import ku.cs.models.UserList;
import ku.cs.services.Datasource;
import ku.cs.services.FXRouter;

import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class LoginController {
    @FXML
    private ImageView kuLogoView;

    @FXML
    private TextField usernameTextField;

    @FXML
    private TextField passwordTextField;

    @FXML
    private Label errorUsernameLabel;

    @FXML
    private Label errorPasswordLabel;

    private UserList userList;

    @FXML
    public void initialize() {
        Image image = new Image(getClass().getResource("/images/ku-logo-full.png").toString());
        kuLogoView.setImage(image);

        userList = new UserList();
        userList.readUser();

        errorUsernameLabel.setText("");
        errorPasswordLabel.setText("");
    }

    @FXML
    public void onRegisterButtonClick() {
        try {
            FXRouter.goTo("register");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void loginButton() {
        errorUsernameLabel.setText("");
        errorPasswordLabel.setText("");

        String username = usernameTextField.getText().trim();
        String password = passwordTextField.getText().trim();

        User user = userList.login(username, password);
        LocalDateTime currentDateTime = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy'T'HH:mm:ss");
        String formattedDateTime = currentDateTime.format(formatter);

        if (user != null) {
            if (FXRouter.getCurrentUserUuid() != null) {
                FXRouter.clearCurrentUserUuid();
            }

            if(user.getRole().equals("นักศึกษา")) {
                try {
                    user.setDate(formattedDateTime);
                    userList.writeUser(userList);
                    FXRouter.setCurrentUserUuid(user.getUuid());
                    FXRouter.goTo("track-request");
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
            else if(user.getRole().equals("อาจารย์ที่ปรึกษา")) {
                try {
                    user.setDate(formattedDateTime);
                    userList.writeUser(userList);
                    FXRouter.setCurrentUserUuid(user.getUuid());
                    FXRouter.goTo("advisor-page");
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
            else if(user.getRole().equals("เจ้าหน้าที่คณะ")) {
                try {
                    user.setDate(formattedDateTime);
                    userList.writeUser(userList);
                    FXRouter.setCurrentUserUuid(user.getUuid());
                    FXRouter.goTo("faculty-officer-request-list-page");
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
            else if(user.getRole().equals("เจ้าหน้าที่ภาควิชา")) {
                try {
                    user.setDate(formattedDateTime);
                    userList.writeUser(userList);
                    FXRouter.setCurrentUserUuid(user.getUuid());
                    FXRouter.goTo("department-officer-request-list-page");
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
            else if(user.getRole().equals("ผู้ดูแลระบบ")) {
                try {
                    user.setDate(formattedDateTime);
                    userList.writeUser(userList);
                    FXRouter.setCurrentUserUuid(user.getUuid());
                    FXRouter.goTo("dashboard");
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        } else {
            User checkUsername = userList.findUserByUsername(username);
            if (checkUsername == null) {
                errorUsernameLabel.setText("ไม่พบชื่อผู้ใช้");
            }
            else{
                errorPasswordLabel.setText("รหัสผ่านไม่ถูกต้อง");
            }
        }
    }


}
