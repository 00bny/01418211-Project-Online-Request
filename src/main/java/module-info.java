module ku.cs {
    requires javafx.controls;
    requires javafx.fxml;
    requires bcrypt;
    requires java.desktop;
    requires jdk.httpserver;
    requires com.dustinredmond.fxalert;
    requires org.apache.pdfbox;

    opens ku.cs.cs211671project to javafx.fxml;
    exports ku.cs.cs211671project;
    exports ku.cs.controllers;
    opens ku.cs.controllers to javafx.fxml;

    exports ku.cs.models;
    opens ku.cs.models to javafx.base;

    exports ku.cs.controllers.student;
    opens ku.cs.controllers.student to javafx.fxml;
    exports ku.cs.controllers.facultyOfficer;
    opens ku.cs.controllers.facultyOfficer to javafx.fxml;
    exports ku.cs.controllers.departmentOfficer;
    opens ku.cs.controllers.departmentOfficer to javafx.fxml;
    exports ku.cs.controllers.general;
    opens ku.cs.controllers.general to javafx.fxml;
    exports ku.cs.controllers.admin;
    opens ku.cs.controllers.admin to javafx.fxml;
    exports ku.cs.controllers.advisor;
    opens ku.cs.controllers.advisor to javafx.fxml;
    exports ku.cs.controllers.departmentOfficer.requestDetail;
    opens ku.cs.controllers.departmentOfficer.requestDetail to javafx.fxml;
    exports ku.cs.controllers.facultyOfficer.requestDetail;
    opens ku.cs.controllers.facultyOfficer.requestDetail to javafx.fxml;
    exports ku.cs.controllers.departmentOfficer.manageStudent;
    opens ku.cs.controllers.departmentOfficer.manageStudent to javafx.fxml;
    exports ku.cs.controllers.admin.department;
    opens ku.cs.controllers.admin.department to javafx.fxml;
    exports ku.cs.controllers.admin.faculty;
    opens ku.cs.controllers.admin.faculty to javafx.fxml;
    exports ku.cs.controllers.admin.officerTeacher;
    opens ku.cs.controllers.admin.officerTeacher to javafx.fxml;

}