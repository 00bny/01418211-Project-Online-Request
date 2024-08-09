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
        FXRouter.when("dashboard", viewPath + "dashboard.fxml");
    }

    public static void main(String[] args) {
        launch();
    }
}