package ku.cs.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;
import ku.cs.models.Request;
import ku.cs.models.RequestList;
import ku.cs.models.Student;
import ku.cs.services.Datasource;
import ku.cs.services.FXRouter;
import ku.cs.services.RequestListFileDatasource;

import java.io.IOException;

public class StudentPersonalController {
    @FXML
    private Circle circle;

    @FXML
    private ImageView KULogoView;

    @FXML private TableView<Request> requestTableView;

    private RequestList requestList;

    private Datasource<RequestList> datasource;

    @FXML
    private TableColumn<Request, String> dateColumn;

    @FXML
    private TableColumn<Request, String> timeColumn;

    @FXML
    private TableColumn<Request, String>  idColumn;

    @FXML
    private TableColumn<Request, String>  statusColumn;

    @FXML
    private TableColumn<Request, String>  typeColumn;

    @FXML
    private void initialize() {
        Image user = new Image(getClass().getResource("/images/user.png").toString());
        Image logo = new Image(getClass().getResource("/images/ku-white-logo.png").toString());
        circle.setFill(new ImagePattern(user));
        KULogoView.setImage(logo);

        datasource = new RequestListFileDatasource("data", "request-list.csv");
        requestList = datasource.readData();

        //requestList.printRequests();
        showTable(requestList);
    }

    private void showTable(RequestList requestList) {
        dateColumn.setCellValueFactory(new PropertyValueFactory<>("date"));
        timeColumn.setCellValueFactory(new PropertyValueFactory<>("time"));
        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        statusColumn.setCellValueFactory(new PropertyValueFactory<>("status"));
        typeColumn.setCellValueFactory(new PropertyValueFactory<>("type"));

        // Clear columns before adding them
        requestTableView.getColumns().clear();

        // Add columns to the table
        requestTableView.getColumns().add(dateColumn);
        requestTableView.getColumns().add(timeColumn);
        requestTableView.getColumns().add(idColumn);
        requestTableView.getColumns().add(statusColumn);
        requestTableView.getColumns().add(typeColumn);

        // Clear the items in the table first
        requestTableView.getItems().clear();

        // Add the request data to the table
        for (Request request: requestList.getRequests()) {
            requestTableView.getItems().add(request);
        }
    }


    @FXML
    public void onBackToAdviserPageButtonClick() {
        try {
            FXRouter.goTo("advisor-page");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
