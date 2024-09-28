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
import ku.cs.services.UserListFileDatasource;

import java.io.IOException;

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

    private Datasource<UserList> datasource;


    @FXML
    public void initialize() {
        Image image = new Image(getClass().getResource("/images/ku-logo-full.png").toString());
        kuLogoView.setImage(image);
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

        datasource = new UserListFileDatasource("data", "role");
        userList = datasource.readData();

        User user = userList.login(username, password);

        if (user != null) {
            if (FXRouter.getCurrentUserUuid() != null) {
                FXRouter.clearCurrentUserUuid();
            }

            if(user.getRole().equals("นักศึกษา")) {
                try {
                    FXRouter.setCurrentUserUuid(user.getUuid());
                    FXRouter.goTo("track-request");
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
            else if(user.getRole().equals("อาจารย์ที่ปรึกษา")) {
                try {
                    FXRouter.setCurrentUserUuid(user.getUuid());
                    FXRouter.goTo("advisor-page");
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
            else if(user.getRole().equals("เจ้าหน้าที่คณะ")) {
                try {
                    FXRouter.setCurrentUserUuid(user.getUuid());
                    FXRouter.goTo("faculty-officer-request-list-page");
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
            else if(user.getRole().equals("เจ้าหน้าที่ภาควิชา")) {
                try {
                    FXRouter.setCurrentUserUuid(user.getUuid());
                    FXRouter.goTo("department-officer-request-list-page");
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
            else if(user.getRole().equals("แอดมิน")) {
                try {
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
