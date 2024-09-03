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
        FXRouter.goTo("department-officer-request-list-page");
    }

    private void configRoutes() {
        String viewPath = "ku/cs/views/";

        FXRouter.when("hello", viewPath + "hello-view.fxml");
        FXRouter.when("login", viewPath + "login-page.fxml");
        FXRouter.when("register", viewPath + "register-page.fxml");
        FXRouter.when("setting", viewPath + "setting-page.fxml");
        FXRouter.when("aboutus", viewPath + "about-us-page.fxml");
        FXRouter.when("track-request", viewPath + "track-request-page.fxml");
        FXRouter.when("create-request", viewPath + "create-request-page.fxml");
        FXRouter.when("replace-certificate-request", viewPath + "replace-certificate-request-page.fxml");
        FXRouter.when("change-name-request", viewPath + "change-name-request-page.fxml");
        FXRouter.when("change-surname-request", viewPath + "change-surname-request-page.fxml");
        FXRouter.when("other-request", viewPath + "other-request-page.fxml");
        FXRouter.when("leave-of-absence-request", viewPath + "leave-of-absence-request-page.fxml");
        FXRouter.when("resign-request", viewPath + "resign-request-page.fxml");
        FXRouter.when("dashboard", viewPath + "dashboard.fxml");

        FXRouter.when("faculty-officer-request-list-page", viewPath + "faculty-officer-request-list-page.fxml");
        FXRouter.when("faculty-officer-manage-approver-page", viewPath + "faculty-officer-manage-approver-page.fxml");
        FXRouter.when("faculty-officer-manage-request-page", viewPath + "faculty-officer-manage-request-page.fxml");
        FXRouter.when("faculty-officer-manage-request-send-to-dean-page", viewPath + "faculty-officer-manage-request-send-to-dean-page.fxml");
        FXRouter.when("faculty-officer-manage-request-reject-page", viewPath + "faculty-officer-manage-request-reject-page.fxml");

        FXRouter.when("department-officer-request-list-page", viewPath + "department-officer-request-list-page.fxml");
        FXRouter.when("department-officer-manage-request-page", viewPath + "department-officer-manage-request-page.fxml");
        FXRouter.when("department-officer-manage-request-send-to-head-page", viewPath + "department-officer-manage-request-send-to-head-page.fxml");
        FXRouter.when("department-officer-manage-request-reject-page", viewPath + "department-officer-manage-request-reject-page.fxml");
        FXRouter.when("department-officer-manage-approver-page", viewPath + "department-officer-manage-approver-page.fxml");
        FXRouter.when("department-officer-manage-student-page", viewPath + "department-officer-manage-student-page.fxml");
        FXRouter.when("department-officer-edit-student-page", viewPath + "department-officer-edit-student-page.fxml");
        FXRouter.when("department-officer-add-student-page", viewPath + "department-officer-add-student-page.fxml");
    }

    public static void main(String[] args) {
        launch();
    }
}