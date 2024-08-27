package ku.cs.cs211671project;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import ku.cs.services.FXRouter;

import java.io.IOException;

public class MainApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXRouter.bind(this, stage, "CS211 Project", 1024, 768);
        configRoutes();
        FXRouter.goTo("track-request");

    }

    private void configRoutes() {
        String viewPath = "ku/cs/views/";

        FXRouter.when("dashboard", viewPath + "dashboard.fxml");

        FXRouter.when("hello", viewPath + "hello-view.fxml");
        FXRouter.when("login", viewPath + "login-page.fxml");
        FXRouter.when("register", viewPath + "register-page.fxml");
        FXRouter.when("setting", viewPath + "setting-page.fxml");
        FXRouter.when("aboutus", viewPath + "about-us-page.fxml");
        FXRouter.when("track-request", viewPath + "track-request-page.fxml");
        FXRouter.when("create-request", viewPath + "create-request-page.fxml");
        FXRouter.when("faculty-officer-first-page", viewPath + "faculty-officer-first-page-view.fxml");
    }

    public static void main(String[] args) {
        launch();
    }
}