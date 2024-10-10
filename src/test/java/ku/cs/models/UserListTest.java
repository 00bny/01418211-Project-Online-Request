//package ku.cs.models;
//
//import ku.cs.services.Datasource;
//import ku.cs.services.UserListFileDatasource;
//import org.junit.jupiter.api.DisplayName;
//import org.junit.jupiter.api.Test;
//
//import static org.junit.jupiter.api.Assertions.*;
//
//class UserListTest {
//
////    @Test
////    @DisplayName("User with correct password can login")
////    public void testUserListShouldReturnObjectIfUsernameAndPasswordIsCorrect() {
////        // TODO: add 3 users to UserList
////
////        UserList userList;
////        Datasource<UserList> datasource;
////        datasource = new UserListFileDatasource("data", "user.csv");
////        userList = datasource.readData();
////
////        // TODO: call login() with correct username and password
////        User actual = userList.login("far555na", "ku1234");
////
////        // TODO: assert that User object is found
////        assertNotNull(actual);
////    }
////
////    @Test
////    public void testFindUserByUsername() {
////        UserList userList;
////        Datasource<UserList> datasource;
////        datasource = new UserListFileDatasource("data", "user.csv");
////        userList = datasource.readData();
////
////        User actual = userList.findUserByUsername("far555na");
////        assertNotNull(actual);
////    }
//
//}