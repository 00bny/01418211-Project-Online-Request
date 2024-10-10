//package ku.cs.models;
//
//import ku.cs.services.Datasource;
//import ku.cs.services.UserListFileDatasource;
//import org.junit.jupiter.api.Test;
//
//import java.time.LocalDateTime;
//import java.util.UUID;
//
//import static org.junit.jupiter.api.Assertions.*;
//
//class StudentListTest {
//
//    @Test
//    public void testFindStudentByUuid() {
//        StudentList studentList = new StudentList();
//        studentList.addNewStudent("user1", "pass", "elina", LocalDateTime.parse("2019-03-27T10:15:30"), "active", "path", "student", UUID.fromString("d528f80b-906e-490f-9416-e600c9a73f38"), "6610401111", UUID.fromString("53defc30-ee3f-46b1-a9ca-6d12cdb188f0"), UUID.fromString("9f3913d6-c823-4177-afd8-5455372ab75e"), "elina@gmail.com", UUID.fromString("8cf314cc-e64c-44d9-9c23-a88f700337ba"));
//        Student actual = studentList.findStudentByUuid(UUID.fromString("d528f80b-906e-490f-9416-e600c9a73f38"));
//        assertNotNull(actual);
//
//
//    }
//
//}