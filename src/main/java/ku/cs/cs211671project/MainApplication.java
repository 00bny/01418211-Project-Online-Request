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
        FXRouter.goTo("dashboard");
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
        FXRouter.when("admin-manage-user", viewPath + "admin-manage-user.fxml");
        FXRouter.when("admin-add-faculty", viewPath + "admin-add-faculty.fxml");
        FXRouter.when("admin-add-department", viewPath + "admin-add-department.fxml");
        FXRouter.when("admin-manage-officer-teacher", viewPath + "admin-manage-officer-teacher.fxml");
        FXRouter.when("admin-add-officer-teacher", viewPath + "admin-add-officer-teacher.fxml");
        FXRouter.when("admin-edit-officer-teacher", viewPath + "admin-edit-officer-teacher.fxml");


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