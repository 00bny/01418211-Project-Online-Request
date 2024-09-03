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
        FXRouter.goTo("protest-reject-page");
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
        FXRouter.when("advisor-page", viewPath + "advisor-page.fxml");
        FXRouter.when("student-personal", viewPath + "student-personal.fxml");
        FXRouter.when("protest-study-leave-page", viewPath + "protest-study-leave-page.fxml");
        FXRouter.when("protest-general-lost-page", viewPath + "protest-general-lost-page.fxml");
        FXRouter.when("protest-general-damage-page", viewPath + "protest-general-damage-page.fxml");
        FXRouter.when("protest-general-change-name-page", viewPath + "protest-general-change-name-page.fxml");
        FXRouter.when("protest-general-change-surname-page", viewPath + "protest-general-change-surname-page.fxml");
        FXRouter.when("protest-general-others-page", viewPath + "protest-general-others-page.fxml");
        FXRouter.when("protest-approve-page", viewPath + "protest-approve-page.fxml");
        FXRouter.when("protest-reject-page", viewPath + "protest-reject-page.fxml");
    }

    public static void main(String[] args) {
        launch();
    }
}