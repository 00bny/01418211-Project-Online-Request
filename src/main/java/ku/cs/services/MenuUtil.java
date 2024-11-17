package ku.cs.services;

import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;
import ku.cs.models.PassData;
import ku.cs.models.User;

import java.io.File;
import java.io.IOException;
import java.util.UUID;

public class MenuUtil {
    UUID userUuid;
    Object data;
    Object secondData;

    public MenuUtil(UUID userUuid) {
        this.userUuid = userUuid;
        this.data = null;
        this.secondData = null;
    }

    public MenuUtil(UUID userUuid,Object data) {
        this.userUuid = userUuid;
        this.data = data;
        this.secondData = null;
    }

    public MenuUtil(UUID userUuid,Object data,Object secondData) {
        this.userUuid = userUuid;
        this.data = data;
        this.secondData = secondData;
    }

    // Method to set KU logo in ImageView
    public void setKULogo(ImageView imageView) {
        File profilePictureFile = new File("data/image/ku-white-logo.png");
        Image logo = new Image(profilePictureFile.toURI().toString());
        imageView.setImage(logo);
    }

    // Method to set profile image, name, and role for the user
    public void setUserInfo(Circle circle, Label nameLabel, Label roleLabel, User user) {
        setUserPicture(circle, user);
        // Set name and role labels
        nameLabel.setText(user.getName());
        roleLabel.setText(user.getRole());
    }

    public void setUserPicture(Circle circle, User user) {
        String profilePicturePath = user.getProfile();
        if (profilePicturePath != null && !profilePicturePath.isEmpty()) {
            try {
                // Load the image and set it as the fill of the Circle
                File profilePictureFile = new File(profilePicturePath);
                Image userPicture = new Image(profilePictureFile.toURI().toString());
                circle.setFill(new ImagePattern(userPicture));
            } catch (NullPointerException e) {
                // Optionally, set a default image if the path is invalid or image loading fails
                File profilePictureFile = new File("data/image/profile.png");
                Image userPicture = new Image(profilePictureFile.toURI().toString());
                circle.setFill(new ImagePattern(userPicture));
            }
        } else {
            // Set a default image if no profile picture is found
            File profilePictureFile = new File("data/image/profile.png");
            Image userPicture = new Image(profilePictureFile.toURI().toString());
            circle.setFill(new ImagePattern(userPicture));
        }
    }

    // Method to create, style, and attach the ContextMenu to a Circle
    public void createContextMenu(Circle circle) {
        ContextMenu contextMenu = new ContextMenu();

        contextMenu.setStyle(
                "-fx-background-color: #f0f0f0; " +
                        "-fx-border-color: #ccc; " +
                        "-fx-border-radius: 15px; " +
                        "-fx-background-radius: 15px; " +
                        "-fx-padding: 10px; " +
                        "-fx-effect: dropshadow(gaussian, rgba(0, 0, 0, 0.25), 10, 0, 0, 0);" +
                        "-fx-font-family: Sarabun;"+
                        "-fx-font-size: 14px;"
        );

        // Add menu items
        MenuItem setting = new MenuItem("การตั้งค่า");
        MenuItem signOut = new MenuItem("ออกจากระบบ");
        MenuItem about = new MenuItem("เกี่ยวกับเรา");
        MenuItem manual = new MenuItem("คู่มือการใช้งาน");

        contextMenu.getItems().addAll(setting, about, manual, signOut);

        // Define actions for each menu item
        setting.setOnAction(event -> {
            try {
                if (data != null && secondData != null) {
                    FXRouter.goTo("setting", new PassData(userUuid, data, secondData));
                } else if (data != null) {
                    FXRouter.goTo("setting", new PassData(userUuid, data));
                } else {
                    FXRouter.goTo("setting", new PassData(userUuid));
                }
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        });


        signOut.setOnAction(event -> {
            try {
                FXRouter.goTo("login");
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        });

        about.setOnAction(event -> {
            try {
                if (data != null && secondData != null) {
                    FXRouter.goTo("aboutus", new PassData(userUuid, data, secondData));
                } else if (data != null) {
                    FXRouter.goTo("aboutus", new PassData(userUuid, data));
                } else {
                    FXRouter.goTo("aboutus", new PassData(userUuid));
                }
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        });

        manual.setOnAction(event -> {
            try {
                if (data != null && secondData != null) {
                    FXRouter.goTo("user-manual", new PassData(userUuid, data, secondData));
                } else if (data != null) {
                    FXRouter.goTo("user-manual", new PassData(userUuid, data));
                } else {
                    FXRouter.goTo("user-manual", new PassData(userUuid));
                }
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        });

        // Attach context menu to the Circle
        circle.setOnMouseEntered(event -> {
            circle.setStyle("-fx-stroke: white; -fx-stroke-width: 2;");
        });

        circle.setOnMouseClicked(event -> {
            // Show the context menu on single click
            contextMenu.show(circle, event.getScreenX(), event.getScreenY());
            event.consume(); // Prevent further processing of the event
        });

        circle.setOnMouseExited(event -> {
            circle.setStyle("");
        });

        contextMenu.setOnHidden(event -> {
            circle.setStyle("");
        });
    }
}
