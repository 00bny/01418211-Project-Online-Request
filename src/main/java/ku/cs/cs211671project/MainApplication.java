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
        FXRouter.goTo("login");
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
        FXRouter.when("resign-request-detail", viewPath + "resign-request-detail-page.fxml");
        FXRouter.when("other-request-detail", viewPath + "other-request-detail-page.fxml");
        FXRouter.when("replace-certificate-request-detail",viewPath + "replace-certificate-request-detail-page.fxml");
        FXRouter.when("change-name-request-detail",viewPath + "change-name-request-detail-page.fxml");
        FXRouter.when("change-surname-request-detail",viewPath + "change-surname-request-detail-page.fxml");
        FXRouter.when("leave-of-absence-request-detail",viewPath + "leave-of-absence-request-detail-page.fxml");

//      ADMIN
        FXRouter.when("dashboard", viewPath + "dashboard.fxml");
        FXRouter.when("admin-manage-user", viewPath + "admin-manage-user.fxml");
        FXRouter.when("admin-add-faculty", viewPath + "admin-add-faculty.fxml");
        FXRouter.when("admin-add-department", viewPath + "admin-add-department.fxml");
        FXRouter.when("admin-manage-officer-teacher", viewPath + "admin-manage-officer-teacher.fxml");
        FXRouter.when("admin-add-teacher", viewPath + "admin-add-teacher.fxml");
        FXRouter.when("admin-add-faculty-officer", viewPath + "admin-add-faculty-officer.fxml");
        FXRouter.when("admin-add-officer-teacher", viewPath + "admin-add-officer-teacher.fxml");
        FXRouter.when("admin-edit-officer-teacher", viewPath + "admin-edit-officer-teacher.fxml");

//      FACULTY OFFICER
        FXRouter.when("faculty-officer-request-list-page", viewPath + "faculty-officer-request-list-page.fxml");
        FXRouter.when("faculty-officer-manage-approver-page", viewPath + "faculty-officer-manage-approver-page.fxml");

        FXRouter.when("faculty-officer-replace-certificate-request-page", viewPath + "faculty-officer-replace-certificate-request-page.fxml");
        FXRouter.when("faculty-officer-change-name-request-page", viewPath + "faculty-officer-change-name-request-page.fxml");
        FXRouter.when("faculty-officer-change-surname-request-page", viewPath + "faculty-officer-change-surname-request-page.fxml");
        FXRouter.when("faculty-officer-other-request-page", viewPath + "faculty-officer-other-request-page.fxml");
        FXRouter.when("faculty-officer-absence-request-page", viewPath + "faculty-officer-absence-request-page.fxml");
        FXRouter.when("faculty-officer-resign-request-page", viewPath + "faculty-officer-resign-request-page.fxml");

//      DEPARTMENT OFFICER
        FXRouter.when("department-officer-request-list-page", viewPath + "department-officer-request-list-page.fxml");
        FXRouter.when("department-officer-manage-approver-page", viewPath + "department-officer-manage-approver-page.fxml");

        FXRouter.when("department-officer-manage-student-page", viewPath + "department-officer-manage-student-page.fxml");
        FXRouter.when("department-officer-edit-student-page", viewPath + "department-officer-edit-student-page.fxml");
        FXRouter.when("department-officer-add-student-page", viewPath + "department-officer-add-student-page.fxml");

        FXRouter.when("department-officer-replace-certificate-request-page", viewPath + "department-officer-replace-certificate-request-page.fxml");
        FXRouter.when("department-officer-change-name-request-page", viewPath + "department-officer-change-name-request-page.fxml");
        FXRouter.when("department-officer-change-surname-request-page", viewPath + "department-officer-change-surname-request-page.fxml");
        FXRouter.when("department-officer-other-request-page", viewPath + "department-officer-other-request-page.fxml");
        FXRouter.when("department-officer-absence-request-page", viewPath + "department-officer-absence-request-page.fxml");
        FXRouter.when("department-officer-resign-request-page", viewPath + "department-officer-resign-request-page.fxml");

//      ADVISOR
        FXRouter.when("advisor-page", viewPath + "advisor-page.fxml");
        FXRouter.when("student-personal", viewPath + "student-personal.fxml");
        FXRouter.when("protest-resign-page", viewPath + "protest-resign-page.fxml");
        FXRouter.when("protest-study-leave-page", viewPath + "protest-study-leave-page.fxml");
        FXRouter.when("protest-general-lost-page", viewPath + "protest-general-lost-page.fxml");
        FXRouter.when("protest-general-damage-page", viewPath + "protest-general-damage-page.fxml");
        FXRouter.when("protest-general-change-name-page", viewPath + "protest-general-change-name-page.fxml");
        FXRouter.when("protest-general-change-surname-page", viewPath + "protest-general-change-surname-page.fxml");
        FXRouter.when("protest-general-others-page", viewPath + "protest-general-others-page.fxml");
        FXRouter.when("protest-approve-page", viewPath + "protest-approve-page.fxml");
        FXRouter.when("protest-reject-page", viewPath + "protest-reject-page.fxml");
        FXRouter.when("advisor-request-list", viewPath + "advisor-request-list.fxml");
        FXRouter.when("protest-resign-page-detail", viewPath + "protest-resign-page-detail.fxml");
        FXRouter.when("protest-replace-certificate-detail", viewPath + "protest-replace-certificate-detail.fxml");
        FXRouter.when("protest-other-detail", viewPath + "protest-other-detail.fxml");
        FXRouter.when("protest-leave-of-absence-detail", viewPath + "protest-leave-of-absence-detail.fxml");
        FXRouter.when("protest-change-name-detail", viewPath + "protest-change-name-detail.fxml");
        FXRouter.when("protest-change-surname-detail", viewPath + "protest-change-surname-detail.fxml");
    }

    public static void main(String[] args) {
        launch();
    }
}
