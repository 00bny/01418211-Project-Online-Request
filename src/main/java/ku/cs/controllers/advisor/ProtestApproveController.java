package ku.cs.controllers.advisor;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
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
import ku.cs.models.StudentList;
import ku.cs.services.Datasource;
import ku.cs.services.FXRouter;
import ku.cs.services.RequestListFileDatasource;
import ku.cs.services.StudentListFileDatasource;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class ProtestApproveController {

    @FXML
    private Circle circle;

    @FXML
    private ImageView KULogoView;

    @FXML
    private TableView<Request> requestTableView;

    @FXML
    private TableColumn<Request, String> dateColumn;

    @FXML
    private TableColumn<Request, String> timeColumn;

    @FXML
    private TableColumn<Request, String> idColumn;

    @FXML
    private TableColumn<Request, String> statusColumn;

    @FXML
    private TableColumn<Request, String> typeColumn;

    private RequestList requestList;
    private Datasource<RequestList> datasource;

    private String studentId;

    @FXML
    private Label studentnameLabel;

    @FXML
    private Label studentidLabel;

    @FXML
    private Label studentfacultyLabel;

    @FXML
    private Label studentdepartmentLabel;

    @FXML
    private Label studentemailLabel;

    @FXML
    private void initialize() {
        Image user = new Image(getClass().getResource("/images/user.png").toString());
        Image logo = new Image(getClass().getResource("/images/ku-white-logo.png").toString());
        circle.setFill(new ImagePattern(user));
        KULogoView.setImage(logo);

        this.studentId = (String) FXRouter.getData();

        String csvFileName = getCsvFileNameForStudent(studentId);
        datasource = new RequestListFileDatasource("data", csvFileName);
        requestList = datasource.readData();

        showTable(requestList);

        Datasource<StudentList> studentDatasource = new StudentListFileDatasource("data", "student-list.csv");
        StudentList studentList = studentDatasource.readData();

        Student student = studentList.findStudentById(studentId);
        if (student != null) {
            studentnameLabel.setText(student.getName());
            studentidLabel.setText(student.getId());
            studentfacultyLabel.setText(student.getFaculty());
            studentdepartmentLabel.setText(student.getDepartment());
            studentemailLabel.setText(student.getEmail());
        } else {
            studentnameLabel.setText("Student not found");
            studentidLabel.setText("");
            studentfacultyLabel.setText("");
            studentdepartmentLabel.setText("");
            studentemailLabel.setText("");
        }
    }

    private String getCsvFileNameForStudent(String studentId) {
        Map<String, String> studentCsvMap = new HashMap<>();
        studentCsvMap.put("6610412345", "request-list.csv");
        studentCsvMap.put("6610412346", "request-list1.csv");
        studentCsvMap.put("6610412347", "request-list2.csv");

        return studentCsvMap.getOrDefault(studentId, "request-list.csv");
    }

    private void showTable(RequestList requestList) {
        dateColumn.setCellValueFactory(new PropertyValueFactory<>("date"));
        timeColumn.setCellValueFactory(new PropertyValueFactory<>("time"));
        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        statusColumn.setCellValueFactory(new PropertyValueFactory<>("status"));
        typeColumn.setCellValueFactory(new PropertyValueFactory<>("type"));

        requestTableView.getColumns().clear();
        requestTableView.getColumns().addAll(dateColumn, timeColumn, idColumn, statusColumn, typeColumn);

        requestTableView.getItems().clear();
        requestTableView.getItems().addAll(requestList.getRequests());
    }

    @FXML
    public void onBackToAdvisorPageButtonClick() {
        try {
            FXRouter.goTo("advisor-page");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
