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
        FXRouter.goTo("faculty-officer-manage-request-page");
    }

    private void configRoutes() {
        String viewPath = "ku/cs/views/";
        FXRouter.when("hello", viewPath + "hello-view.fxml");
        FXRouter.when("login", viewPath + "login-page.fxml");
        FXRouter.when("register", viewPath + "register-page.fxml");
        FXRouter.when("faculty-officer-request-list-page", viewPath + "faculty-officer-request-list-page.fxml");
        FXRouter.when("faculty-officer-manage-approver-page", viewPath + "faculty-officer-manage-approver-page.fxml");
        FXRouter.when("faculty-officer-manage-request-page", viewPath + "faculty-officer-manage-request-page.fxml");
        FXRouter.when("faculty-officer-manage-request-send-to-dean-page", viewPath + "faculty-officer-manage-request-send-to-dean-page.fxml");
        FXRouter.when("faculty-officer-manage-request-reject-page", viewPath + "faculty-officer-manage-request-reject-page.fxml");
    }

    public static void main(String[] args) {
        launch();
    }
}