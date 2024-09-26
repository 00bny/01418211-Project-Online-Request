package ku.cs.controllers;

import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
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

//        datasource = new RequestListFileDatasource("data", "request-list.csv");
//        requestList = datasource.readData();
//
//        //requestList.printRequests();
        showTable(requestList);

        requestTableView.getSelectionModel().selectedItemProperty().addListener(new ChangeListener<Request>() {
            @Override
            public void changed(ObservableValue<? extends Request> observable, Request oldValue, Request newValue) {
                if (newValue != null) {
                    try {
                        // ส่งข้อมูล Student และ Request ไปยังหน้า ProtestResign
                        Map<String, Object> data = new HashMap<>();
                        data.put("request", newValue);

                        FXRouter.goTo("protest-resign-page", data);
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        });

        requestTableView.getSelectionModel().selectedItemProperty().addListener(new ChangeListener<Request>() {
            @Override
            public void changed(ObservableValue observable, Request oldValue, Request newValue) {
                if (newValue != null) {
                    try {
                        String type = newValue.getType();
                        String destination;

                        if (type.equals("คำร้องขอลาออก")) {
                            destination = "protest-resign-page";
                        } else if (type.equals("คำร้องขอลาพักการศึกษา")) {
                            destination = "protest-study-leave-page";
                        } else if (type.contains("คำร้องทั่วไป")) {
                            if (type.contains("ใบแทนปริญญาบัตร")) {
                                if (type.contains("สูญหาย")) {
                                    destination = "protest-general-lost-page";
                                } else if (type.contains("ชำรุด")) {
                                    destination = "protest-general-damage-page";
                                } else {
                                    destination = "protest-general-others-page";
                                }
                            } else if (type.contains("เปลี่ยนชื่อ")) {
                                destination = "protest-general-change-name-page";
                            } else if (type.contains("เปลี่ยนสกุล")) {
                                destination = "protest-general-change-surname-page";
                            } else {
                                destination = "protest-general-others-page";
                            }
                        } else {
                            // กรณีที่ไม่ตรงกับประเภทใดเลย
                            System.out.println("ไม่พบหน้าที่เหมาะสมสำหรับประเภทคำร้องนี้: " + type);
                            return; // ออกจากเมธอดโดยไม่นำทางไปที่ใด
                        }
                        // นำทางไปยังหน้าที่เหมาะสม
                        FXRouter.goTo(destination, newValue.getId());
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        });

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
        // เตรียมข้อมูลที่จะส่งไปยัง ProtestResignController
        Map<String, Object> data = new HashMap<>();
        data.put("student", student);  // ส่งข้อมูล Student
    }

    private String getCsvFileNameForStudent(String studentId) {
        // สร้าง map ของ ID นักเรียนกับชื่อไฟล์ CSV
        Map<String, String> studentCsvMap = new HashMap<>();
        studentCsvMap.put("6610412345", "request-list.csv");
        studentCsvMap.put("6610412346", "request-list1.csv");
        studentCsvMap.put("6610412347", "request-list2.csv");

        // ถ้าไม่พบ ID ในแผนที่ ให้ใช้ไฟล์เริ่มต้น
        return studentCsvMap.getOrDefault(studentId, "request-list.csv");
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
