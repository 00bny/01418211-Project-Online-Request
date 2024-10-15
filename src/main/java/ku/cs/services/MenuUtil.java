package ku.cs.services;

import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;
import ku.cs.models.User;

import java.io.IOException;

public class MenuUtil {
    // Utility class for all user to set KU logo, set ser information, and create ContextMenu

    // Method to set KU logo in ImageView
    public static void setKULogo(ImageView imageView) {
        Image logo = new Image(MenuUtil.class.getResource("/images/ku-white-logo.png").toString());
        imageView.setImage(logo);
    }

    // Method to set profile image, name, and role for the user
    public static void setUserInfo(Circle circle, Label nameLabel, Label roleLabel, User user) {
        String profilePicturePath = user.getProfile();
        if (profilePicturePath != null && !profilePicturePath.isEmpty()) {
            try {
                // Load the image and set it as the fill of the Circle
                Image profileImage = new Image(MenuUtil.class.getResource(profilePicturePath).toString());
                circle.setFill(new ImagePattern(profileImage));
            } catch (NullPointerException e) {
                // Optionally, set a default image if the path is invalid or image loading fails
                Image defaultProfileImage = new Image(MenuUtil.class.getResource("/images/default-profile.png").toString());
                circle.setFill(new ImagePattern(defaultProfileImage));
            }
        } else {
            // Set a default image if no profile picture is found
            Image defaultProfileImage = new Image(MenuUtil.class.getResource("/images/default-profile.png").toString());
            circle.setFill(new ImagePattern(defaultProfileImage));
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
        MenuItem setting = new MenuItem("Setting");
        MenuItem signOut = new MenuItem("Sign Out");
        MenuItem about = new MenuItem("About Us");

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
