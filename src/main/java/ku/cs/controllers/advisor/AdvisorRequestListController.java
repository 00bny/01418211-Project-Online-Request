package ku.cs.controllers.advisor;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.shape.Circle;
import ku.cs.models.*;
import ku.cs.services.*;

import java.io.IOException;
import java.util.UUID;

public class AdvisorRequestListController {
    @FXML
    private Circle circle;

    @FXML
    private ImageView KULogoView;

    @FXML
    private Label nameLabel;

    @FXML
    private Label roleLabel;

    private UUID userUuid;
    private Advisor advisor;

    private StudentList studentList;
    private RequestList requestList;
    private AdvisorList advisorList;

    private Datasource<StudentList> studentListDatasource;
    private Datasource<AdvisorList> advisorListDatasource;

    @FXML
    TableColumn<Request, String> dateColumn;
    @FXML TableColumn<Request, String> timeColumn;
    @FXML TableColumn<Request, String> statusColumn;
    @FXML TableColumn<Request, String> secondStatusColumn;
    @FXML TableColumn<Request, String> typeColumn;

    @FXML private TableView<Request> requestsTableView;

    @FXML private TextField searchTextField;

    @FXML private Button allButton;
    @FXML private Button approvedButton;
    @FXML private Button pendingButton;
    @FXML private Button rejectedButton;

    @FXML
    public void initialize() {
        Image image = new Image(getClass().getResource("/images/ku-white-logo.png").toString());
        KULogoView.setImage(image);

        advisorListDatasource = new AdvisorListFileDatasource("data","role","advisor.csv");
        advisorList = advisorListDatasource.readData();

        studentListDatasource = new StudentListFileDatasource("data","role","student.csv");
        studentList = studentListDatasource.readData();

        PassData passData = (PassData) FXRouter.getData();
        userUuid = passData.getUserUuid();

        advisor = advisorList.findAdvisorByUuid(userUuid);

        MenuUtil menuUtil = new MenuUtil(userUuid);
        menuUtil.setKULogo(KULogoView);
        menuUtil.setUserInfo(circle, nameLabel, roleLabel, advisor);
        menuUtil.createContextMenu(circle);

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
                            FXRouter.goTo("protest-general-lost-page", new PassData(userUuid,selectedRequest.getUuid()));
                        else if (requestType.equals("คำร้องทั่วไปTเปลี่ยนชื่อตัว"))
                            FXRouter.goTo("protest-general-change-name-page", new PassData(userUuid,selectedRequest.getUuid()));
                        else if (requestType.equals("คำร้องทั่วไปTเปลี่ยนชื่อสกุล"))
                            FXRouter.goTo("protest-general-change-surname-page", new PassData(userUuid,selectedRequest.getUuid()));
                        else if (requestType.equals("คำร้องทั่วไปTอื่นๆ"))
                            FXRouter.goTo("protest-general-others-page", new PassData(userUuid,selectedRequest.getUuid()));
                        else if (requestType.equals("คำร้องขอลาพักการศึกษา"))
                            FXRouter.goTo("protest-student-leave-page", new PassData(userUuid,selectedRequest.getUuid()));
                        else if (requestType.equals("คำร้องขอลาออก"))
                            FXRouter.goTo("protest-resign-page", new PassData(userUuid,selectedRequest.getUuid()));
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
        for(Student student : studentList.getStudents()) {
            if(student.getAdvisorUuid().equals(userUuid)) {
                for (Request req : requestList.getRequests()) {
                    if (req.getStudentUuid().equals(student.getUuid()) &&
                            req.getDate().equals(requestList.getRequestLatestDate(req.getUuid()).getDate())) {
                        System.out.println("------------");
                        observableRequests.add(req);
                    }
                }
            }
        }

        FilteredList<Request> filteredRequests = new FilteredList<>(observableRequests, p -> true);
        searchRequestWithNoFilter(filteredRequests);

        allButton.setOnAction(event -> {
            searchTextField.clear();
            filteredRequests.setPredicate(request -> true);
            searchRequestWithNoFilter(filteredRequests);
        });

        approvedButton.setOnAction(event -> {
            searchTextField.clear();
            filteredRequests.setPredicate(request -> request.getSecondStatus().equals("คำร้องดำเนินการครบถ้วน"));
            searchRequestAfterFilter(filteredRequests,"คำร้องดำเนินการครบถ้วน",null,false);
        });

        pendingButton.setOnAction(event -> {
            searchTextField.clear();
            filteredRequests.setPredicate(request -> !request.getSecondStatus().equals("คำร้องดำเนินการครบถ้วน") && !request.getSecondStatus().equals("คำร้องถูกปฏิเสธ"));
            searchRequestAfterFilter(filteredRequests,"คำร้องดำเนินการครบถ้วน","คำร้องถูกปฏิเสธ",true);
        });

        rejectedButton.setOnAction(event -> {
            searchTextField.clear();
            filteredRequests.setPredicate(request -> request.getSecondStatus().equals("คำร้องถูกปฏิเสธ"));
            searchRequestAfterFilter(filteredRequests,"คำร้องถูกปฏิเสธ",null,false);
        });

        requestsTableView.setItems(filteredRequests);
    }

    public void searchRequestWithNoFilter(FilteredList<Request> filteredRequests) {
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
    }

    public void searchRequestAfterFilter(FilteredList<Request> filteredRequests, String filterText, String secondFilterText, boolean except) {
        searchTextField.textProperty().addListener((observable, oldValue, newValue) -> {
            filteredRequests.setPredicate(request -> {
                boolean filter;
                if(!except) {
                    filter = request.getSecondStatus().equals(filterText) || request.getSecondStatus().equals(secondFilterText);
                }else{
                    filter = !request.getSecondStatus().equals(filterText) && !request.getSecondStatus().equals(secondFilterText);
                }

                if (newValue == null || newValue.isEmpty()) {
                    return filter;
                }

                String[] dateTime = request.getDate().toString().split("T");
                String[] type = request.getType().toString().split("T");

                boolean matchesSearch = dateTime[0].contains(newValue) ||
                        dateTime[1].contains(newValue) ||
                        type[0].contains(newValue) ||
                        request.getSecondStatus().contains(newValue) ||
                        request.getStatus().contains(newValue);

                return matchesSearch && filter;
            });
        });

    }

    @FXML
    public void onSettingButtonClick() {
        try {
            FXRouter.goTo("setting",new PassData(userUuid));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void onBackToAdviserPageButtonClick() {
        try {
            FXRouter.goTo("advisor-page",new PassData(userUuid));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void onRequestListButtonClick() {
        try {
            FXRouter.goTo("advisor-request-list", new PassData(userUuid));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
