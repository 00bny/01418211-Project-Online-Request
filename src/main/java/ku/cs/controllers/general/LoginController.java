package ku.cs.controllers.general;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import ku.cs.models.*;
import ku.cs.services.*;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Optional;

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
        File profilePictureFile = new File("data/image/ku-logo-full.png");
        Image logo = new Image(profilePictureFile.toURI().toString());
        kuLogoView.setImage(logo);

        userList = new UserList();
        userList.readUser();

        errorUsernameLabel.setText("");
        errorPasswordLabel.setText("");

        usernameTextField.setOnKeyPressed(event -> {
            if (event.getCode() == KeyCode.ENTER) {
                onLoginButtonClick();
            }
        });

        passwordTextField.setOnKeyPressed(event -> {
            if (event.getCode() == KeyCode.ENTER) {
                onLoginButtonClick();
            }
        });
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
    public void onLoginButtonClick() {
        errorUsernameLabel.setText("");
        errorPasswordLabel.setText("");

        String username = usernameTextField.getText().trim();
        String password = passwordTextField.getText().trim();

        User user = userList.login(username, password);
        LocalDateTime currentDateTime = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy'T'HH:mm:ss");
        String formattedDateTime = currentDateTime.format(formatter);

        if(username.isEmpty() || password.isEmpty()) {
            errorUsernameLabel.setText("กรุณากรอกข้อมูลให้ครบทุกช่อง");
            return;
        }

        if (user != null) {
            if(user.getStatus().equals("ถูกระงับ")){
                CustomAlert errorAlert = new CustomAlert(Alert.AlertType.ERROR);
                errorAlert.showAlert("Error","บัญชีผู้ใช้ถูกระงับ");
                return;
            }

            if(user.getRole().equals("นักศึกษา")) {
                try {
                    user.setDate(formattedDateTime);
                    userList.writeUser(userList);
                    FXRouter.goTo("track-request", new PassData(user.getUuid()));
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
            else if(user.getRole().equals("อาจารย์ที่ปรึกษา") && user.getDate().equals("null")) {
                changePasswordForFirstLogin(user);
            }
            else if(user.getRole().equals("อาจารย์ที่ปรึกษา")) {
                try {
                    user.setDate(formattedDateTime);
                    userList.writeUser(userList);
                    FXRouter.goTo("advisor-page", new PassData(user.getUuid()));
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
            else if(user.getRole().equals("เจ้าหน้าที่คณะ") && user.getDate().equals("null")) {
                changePasswordForFirstLogin(user);
            }
            else if(user.getRole().equals("เจ้าหน้าที่คณะ")) {
                try {
                    user.setDate(formattedDateTime);
                    userList.writeUser(userList);
                    FXRouter.goTo("faculty-officer-request-list-page", new PassData(user.getUuid()));
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
            else if(user.getRole().equals("เจ้าหน้าที่ภาควิชา") && user.getDate().equals("null")) {
                changePasswordForFirstLogin(user);
            }
            else if(user.getRole().equals("เจ้าหน้าที่ภาควิชา")) {
                try {
                    user.setDate(formattedDateTime);
                    userList.writeUser(userList);
                    FXRouter.goTo("department-officer-request-list-page", new PassData(user.getUuid()));
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
            else if(user.getRole().equals("ผู้ดูแลระบบ")) {
                try {
                    user.setDate(formattedDateTime);
                    userList.writeUser(userList);
                    FXRouter.goTo("dashboard", new PassData(user.getUuid()));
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

    private void changePasswordForFirstLogin(User user) {
        LocalDateTime currentDateTime = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy'T'HH:mm:ss");
        String formattedDateTime = currentDateTime.format(formatter);

        CustomDialog changePassword = new CustomDialog("เปลี่ยนรหัสผ่าน", "รหัสผ่านใหม่", "ยืนยันรหัสผ่าน", null, null);
        CustomAlert errorAlert = new CustomAlert(Alert.AlertType.ERROR);
        boolean passwordsMatch = false;

        while (!passwordsMatch) {
            Optional<DialogResult> result = changePassword.showDialog(false, false, null);

            if (result.isPresent()) {
                DialogResult c = result.get();
                String newPassword = c.getFirstText();
                String confirmPassword = c.getSecondText();

                if (!newPassword.equals(confirmPassword)) {
                    errorAlert.showAlert("Error", "ยืนยันรหัสผ่านไม่ถูกต้อง กรุณาตรวจสอบอีกครั้ง");
                } else if (user.validatePassword(newPassword)) {
                    errorAlert.showAlert("Error", "กรุณากำหนดรหัสผ่านใหม่ที่แตกต่างจากรหัสผ่านเริ่มต้น");
                } else {
                    user.setPassword(newPassword);
                    user.setDate(formattedDateTime);
                    userList.writeUser(userList);

                    passwordsMatch = true;
                    usernameTextField.clear();
                    passwordTextField.clear();
                }
            } else {
                break;
            }
        }
    }



}
