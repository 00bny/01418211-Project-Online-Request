//package ku.cs.controllers.departmentOfficer;
//
//import javafx.beans.value.ChangeListener;
//import javafx.beans.value.ObservableValue;
//import javafx.fxml.FXML;
//import javafx.scene.control.TableColumn;
//import javafx.scene.control.TableView;
//import javafx.scene.control.cell.PropertyValueFactory;
//import javafx.scene.image.Image;
//import javafx.scene.image.ImageView;
//import javafx.scene.paint.ImagePattern;
//import javafx.scene.shape.Circle;
//import ku.cs.models.Request;
//import ku.cs.models.RequestList;
//import ku.cs.services.FXRouter;
//import ku.cs.services.RequestListFileDatasource;
//
//import java.io.IOException;
//import java.util.ArrayList;
//import java.util.stream.Collectors;
//
//public class DepartmentOfficerRequestListController {
//    @FXML
//    private ImageView KULogoView;
//    @FXML
//    private Circle circle;
//
//    private RequestListFileDatasource datasource;
//    private RequestList requestListContainer;
//    private ArrayList<Request> requestList;
//    private ArrayList<Request> filteredRequestList;
//
//    @FXML private TableView<Request> requestsTableView;
//
//    @FXML
//    TableColumn<Request, String> dateColumn;
//    @FXML TableColumn<Request, String> timeColumn;
//    @FXML TableColumn<Request, String> idColumn;
//    @FXML TableColumn<Request, String> senderNameColumn;
//    @FXML TableColumn<Request, String> senderFacultyColumn;
//    @FXML TableColumn<Request, String> senderDepartmentColumn;
//    @FXML TableColumn<Request, String> typeColumn;
//    @FXML TableColumn<Request, String> statusColumn;
//
//    @FXML
//    public void initialize() {
//        Image image = new Image(getClass().getResource("/images/ku-white-logo.png").toString());
//        KULogoView.setImage(image);
//
//        Image profile = new Image(getClass().getResource("/images/profile.png").toString());
//        circle.setFill(new ImagePattern(profile));
//
//        String userDepartment = "วิทยาการคอมพิวเตอร์";
//
//        datasource = new RequestListFileDatasource("data", "request-list.csv");
//        requestListContainer = datasource.readData();
//
//        requestList = requestListContainer.getRequests();
//
//        filteredRequestList = requestList.stream()
//                .filter(request -> userDepartment.equals(request.getSenderDepartment()))
//                .collect(Collectors.toCollection(ArrayList::new));
//
//        showTable(filteredRequestList);
//
//        requestsTableView.getSelectionModel().selectedItemProperty().addListener(new ChangeListener<Request>() {
//            @Override
//            public void changed(ObservableValue observable, Request oldValue, Request newValue) {
//                if (newValue != null) {
//                    try {
//                        FXRouter.goTo("department-officer-manage-request-page", newValue.getId());
//                    } catch (IOException e) {
//                        throw new RuntimeException(e);
//                    }
//                }
//            }
//        });
//    }
//
//    @FXML
//    public void onRequestListMenuButtonClick() {
//        try {
//            FXRouter.goTo("department-officer-request-list-page");
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        }
//    }
//
//    @FXML
//    public void onApproverMenuButtonClick() {
//        try {
//            FXRouter.goTo("department-officer-manage-approver-page");
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        }
//    }
//
//    @FXML
//    public void onManageStudentMenuButtonClick() {
//        try {
//            FXRouter.goTo("department-officer-manage-student-page");
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        }
//    }
//
//    private void showTable(ArrayList<Request> requestList) {
//        dateColumn.setCellValueFactory(new PropertyValueFactory<>("date"));
//        timeColumn.setCellValueFactory(new PropertyValueFactory<>("time"));
//        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
//        senderNameColumn.setCellValueFactory(new PropertyValueFactory<>("senderName"));
//        senderFacultyColumn.setCellValueFactory(new PropertyValueFactory<>("senderFaculty"));
//        senderDepartmentColumn.setCellValueFactory(new PropertyValueFactory<>("senderDepartment"));
//        typeColumn.setCellValueFactory(new PropertyValueFactory<>("type"));
//        statusColumn.setCellValueFactory(new PropertyValueFactory<>("status"));
//
//        requestsTableView.getItems().clear();
//        requestsTableView.getItems().addAll(requestList);
//    }
//
//}
