package ku.cs.controllers.student;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;
import ku.cs.models.Request;
import ku.cs.models.RequestList;
import ku.cs.models.Student;
import ku.cs.models.StudentList;
import ku.cs.services.*;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.UUID;

public class TrackRequestController {
    @FXML
    private Circle circle;

    @FXML
    private ImageView KULogoView;

    @FXML
    private Label nameLabel;

    @FXML
    private Label roleLabel;

    private Student student;
    private Request request;

    private StudentList studentList;
    private RequestList requestList;

    private Datasource<StudentList> studentListDatasource;
    private Datasource<RequestList> requestListDatasource;

    @FXML TableColumn<Request, String> dateColumn;
    @FXML TableColumn<Request, String> timeColumn;
    @FXML TableColumn<Request, String> statusColumn;
    @FXML TableColumn<Request, String> secondStatusColumn;
    @FXML TableColumn<Request, String> typeColumn;

    @FXML private TableView<Request> requestsTableView;

    @FXML private TextField searchTextField;

    @FXML
    public void initialize() {
        Image logoPicture = new Image(getClass().getResource("/images/ku-white-logo.png").toString());
        KULogoView.setImage(logoPicture);

        studentListDatasource = new StudentListFileDatasource("data","role","student.csv");
        studentList = studentListDatasource.readData();

        UUID uuid = FXRouter.getCurrentUserUuid();
        student = studentList.findStudentByUuid(uuid);

        nameLabel.setText(student.getName());
        roleLabel.setText(student.getRole());

        String profilePicturePath = student.getProfile();
        File profilePictureFile = new File(profilePicturePath);
        Image userPicture = new Image(profilePictureFile.toURI().toString());
        circle.setFill(new ImagePattern(userPicture));

        requestList = new RequestList();
        requestList.readRequest();

        requestList.sort(new RequestDateComparator());

        showTable(requestList);

        requestsTableView.getSelectionModel().selectedItemProperty().addListener(new ChangeListener<Request>() {
            @Override
            public void changed(ObservableValue observable, Request oldValue, Request selectedRequest) {
                if (selectedRequest != null) {
                    try {
                        String requestType = selectedRequest.getType();
                        if (requestType.equals("คำร้องทั่วไปTใบแทนปริญญาบัตร"))
                            FXRouter.goTo("replace-certificate-request-detail", selectedRequest.getUuid());
                        else if (requestType.equals("คำร้องทั่วไปTเปลี่ยนชื่อตัว"))
                            FXRouter.goTo("change-name-request-detail", selectedRequest.getUuid());
                        else if (requestType.equals("คำร้องทั่วไปTเปลี่ยนชื่อสกุล"))
                            FXRouter.goTo("change-surname-request-detail", selectedRequest.getUuid());
                        else if (requestType.equals("คำร้องทั่วไปTอื่นๆ"))
                            FXRouter.goTo("other-request-detail", selectedRequest.getUuid());
//                        else if (requestType.equals("คำร้องขอลาพักการศึกษา"))
//                            FXRouter.goTo("faculty-officer-absence-request-page", selectedRequest.getUuid());
                        else if (requestType.equals("คำร้องขอลาออก"))
                            FXRouter.goTo("resign-request-detail", selectedRequest.getUuid());
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        });
    }


    private void showTable(RequestList requestList) {
        dateColumn.setCellValueFactory(cellData -> {
            String dateTime = cellData.getValue().getDate();
            String[] parts = dateTime.split("T");
            return new SimpleStringProperty(parts[0]);
        });

        timeColumn.setCellValueFactory(cellData -> {
            String dateTime = cellData.getValue().getDate();
            String[] parts = dateTime.split("T");
            return new SimpleStringProperty(parts[1]);
        });

        typeColumn.setCellValueFactory(cellData -> {
            String type = cellData.getValue().getType();
            String[] parts = type.split("T");
            return new SimpleStringProperty(parts[0]);
        });

        statusColumn.setCellValueFactory(new PropertyValueFactory<>("status"));
        secondStatusColumn.setCellValueFactory(new PropertyValueFactory<>("secondStatus"));

        ObservableList<Request> observableRequests = FXCollections.observableArrayList();
        for (Request req : requestList.getRequests()) {
            if (req.getStudentUuid().equals(student.getUuid()) &&
                    req.getDate().equals(requestList.getRequestLatestDate(req.getUuid()).getDate())) {
                observableRequests.add(req);
            }
        }

        FilteredList<Request> filteredRequests = new FilteredList<>(observableRequests, p -> true);

        searchTextField.textProperty().addListener((observable, oldValue, newValue) -> {
            filteredRequests.setPredicate(request -> {

                if (newValue == null || newValue.isEmpty()) {
                    return true;
                }

                String[] dateTime = request.getDate().toString().split("T");
                String[] type = request.getType().toString().split("T");

                if(dateTime[0].contains(newValue)){
                    return true;
                }else if(dateTime[1].contains(newValue)){
                    return true;
                }else if(type[0].contains(newValue)){
                    return true;
                }else if(request.getSecondStatus().contains(newValue)){
                    return true;
                }else if(request.getStatus().contains(newValue)){
                    return true;
                }
                return false;
            });
        });

        requestsTableView.setItems(filteredRequests);

    }


    @FXML
    public void onSettingButtonClick() {
        try {
            FXRouter.goTo("setting");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void onCreateRequestButtonClick() {
        try {
            FXRouter.goTo("create-request");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
