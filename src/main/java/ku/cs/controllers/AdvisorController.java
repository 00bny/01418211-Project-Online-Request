package ku.cs.controllers;

import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.event.ActionEvent;
import ku.cs.models.Student;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;

import java.io.*;
import java.net.URISyntaxException;

public class AdvisorController {
    @FXML
    private Circle circle;

    @FXML
    private ImageView KULogoView;

    @FXML
    private TableView<Student> tableView;

    @FXML
    private TableColumn<Student, String> nameColumn;

    @FXML
    private TableColumn<Student, String> studentIdColumn;

    @FXML
    private TableColumn<Student, String> facultyColumn;

    @FXML
    private TableColumn<Student, String> departmentColumn;

    @FXML
    private TableColumn<Student, String> emailColumn;

    @FXML
    private TableColumn<Student, String> advisorColumn;

    @FXML
    private void initialize() {
        Image user = new Image(getClass().getResource("/images/user.png").toString());
        Image logo = new Image(getClass().getResource("/images/ku-white-logo.png").toString());
        circle.setFill(new ImagePattern(user));
        KULogoView.setImage(logo);

        nameColumn.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getName()));
        studentIdColumn.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getStudentId()));
        facultyColumn.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getFaculty()));
        departmentColumn.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getDepartment()));
        emailColumn.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getEmail()));
        advisorColumn.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getAdvisor()));
    }

    @FXML
    private void handleLoadStudentsButton() {
        try {
            loadStudentsFromCSV();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private ObservableList<Student> loadStudentsFromCSV() throws IOException{
        if (tableView == null) {
            throw new IllegalStateException("TableView is not initialized");
        }

        File file = null;
        try {
            file = new File(getClass().getResource("/student-list.csv").toURI());
        } catch (URISyntaxException e) {
            throw new RuntimeException(e);
        }
        BufferedReader reader = new BufferedReader(new FileReader(file));
        ObservableList<Student> students = FXCollections.observableArrayList();
        String line;

        while ((line = reader.readLine()) != null) {
            String[] data = line.split(",");
            Student student = new Student(data[0], data[1], data[2], data[3], data[4], data[5]);
            students.add(student);
        }

        reader.close();
        tableView.setItems(students);
        return students;
    }


    @FXML
    private void handleGoToAdvisorPageButton() throws IOException {
        ObservableList<Student> students = tableView.getItems();
        goToAdvisorPage(students);
    }

    private void goToAdvisorPage(ObservableList<Student> studentList) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/Advisor.fxml"));
        Parent root = loader.load();

        AdvisorController advisorController = loader.getController();
        advisorController.setStudentData(studentList);

        Stage stage = new Stage();
        stage.setScene(new Scene(root));
        stage.show();
    }

    public void setStudentData(ObservableList<Student> studentList) {
        tableView.setItems(studentList);
    }
}
