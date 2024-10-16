package ku.cs.services;

import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;
import ku.cs.models.User;

import java.io.File;
import java.io.IOException;

public class MenuUtil {
    // Utility class for all user to set KU logo, set user information, and create ContextMenu

    // Method to set KU logo in ImageView
    public static void setKULogo(ImageView imageView) {
        File profilePictureFile = new File("data/image/ku-white-logo.png");
        Image logo = new Image(profilePictureFile.toURI().toString());
        imageView.setImage(logo);
    }

    // Method to set profile image, name, and role for the user
    public static void setUserInfo(Circle circle, Label nameLabel, Label roleLabel, User user) {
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

        // Set name and role labels
        nameLabel.setText(user.getName());
        roleLabel.setText(user.getRole());
    }

    // Method to create, style, and attach the ContextMenu to a Circle
    public static void createContextMenu(Circle circle) {
        ContextMenu contextMenu = new ContextMenu();

        contextMenu.setStyle(
                "-fx-background-color: #f0f0f0; " +
                        "-fx-border-color: #ccc; " +
                        "-fx-border-radius: 15px; " +
                        "-fx-background-radius: 15px; " +
                        "-fx-padding: 10px; " +
                        "-fx-effect: dropshadow(gaussian, rgba(0, 0, 0, 0.25), 10, 0, 0, 0);"
        );

        // Add menu items
        MenuItem setting = new MenuItem("การตั้งค่า");
        MenuItem signOut = new MenuItem("ออกจากระบบ");
        MenuItem about = new MenuItem("เกี่ยวกับเรา");

        contextMenu.getItems().addAll(setting, signOut, about);

        // Define actions for each menu item
        setting.setOnAction(event -> {
            try {
                FXRouter.goTo("setting");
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
                FXRouter.goTo("aboutus");
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        });

        // Attach context menu to the Circle
        circle.setOnMouseEntered(event -> {
            circle.setStyle("-fx-stroke: white; -fx-stroke-width: 2;");
        });

        circle.setOnMousePressed(event -> {
            System.out.println("Mouse is pressing the circle!");
            circle.setStyle("-fx-stroke: white; -fx-stroke-width: 2;");
            contextMenu.show(circle, event.getScreenX(), event.getScreenY());
        });

        circle.setOnMouseExited(event -> {
            System.out.println("Mouse left the circle!");
            circle.setStyle("");
            contextMenu.hide();
        });
    }
}
