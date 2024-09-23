//package ku.cs.controllers.facultyOfficer;
//
//import javafx.beans.property.SimpleStringProperty;
//import javafx.fxml.FXML;
//import javafx.scene.control.TableColumn;
//import javafx.scene.control.TableView;
//import javafx.scene.control.cell.PropertyValueFactory;
//import javafx.scene.image.Image;
//import javafx.scene.image.ImageView;
//import javafx.scene.paint.ImagePattern;
//import javafx.scene.shape.Circle;
//import ku.cs.models.*;
//import ku.cs.services.*;
//
//import java.io.IOException;
//import java.util.ArrayList;
//import java.util.UUID;
//
//public class FacultyOfficerManageApproverController {
//    @FXML
//    private ImageView KULogoView;
//    @FXML
//    private Circle circle;
//
//    private ApproverList approverListContainer;
//    private ArrayList<Approver> approverList;
//
//    FacultyList facultyList = new FacultyList();
//
//    private ApproverListFileDatasource approverDatasource;
//    private FacultyListFileDatasource facultyDatasource;
//    private DepartmentListFileDatasource departmentDatasource;
//
//
//    @FXML private TableView<Approver> approverTableView;
//    @FXML TableColumn<Approver, String> nameColumn;
//    @FXML TableColumn<Approver, String> positionColumn;
//    @FXML TableColumn<Approver, String> facultyColumn;
//
//    @FXML
//    public void initialize() {
//        Image image = new Image(getClass().getResource("/images/ku-white-logo.png").toString());
//        KULogoView.setImage(image);
//
//        Image profile = new Image(getClass().getResource("/images/profile.png").toString());
//        circle.setFill(new ImagePattern(profile));
//
//        approverDatasource = new ApproverListFileDatasource("data", "approver-list.csv");
//        approverListContainer = approverDatasource.readData();
//
//        facultyDatasource = new FacultyListFileDatasource("data", "faculty-list.csv");
//        facultyList = facultyDatasource.readData();
//
//        approverList = approverListContainer.getApprovers();
//        showTable(approverList);
//    }
//
//    private void showTable(ArrayList<Approver> approverList) {
//        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
//        positionColumn.setCellValueFactory(new PropertyValueFactory<>("position"));
//        facultyColumn.setCellValueFactory(cellData -> {
//            UUID facultyUuid = cellData.getValue().getFacultyUuid();
//            Faculty faculty = facultyList.findFacultyByUuid(facultyUuid);
//            if (faculty != null) {
//                String facultyName = faculty.getFacultyName();
//                return new SimpleStringProperty(facultyName);
//            }
//            return new SimpleStringProperty("");
//        });
//
//        approverTableView.getItems().clear();
//        approverTableView.getItems().addAll(approverList);
//    }
//
//    @FXML
//    public void onRequestListMenuButtonClick() {
//        try {
//            FXRouter.goTo("faculty-officer-request-list-page");
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        }
//    }
//
//    @FXML
//    public void onApproverMenuButtonClick() {
//        try {
//            FXRouter.goTo("faculty-officer-manage-approver-page");
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        }
//    }
//
//}
