package ku.cs.models;

import ku.cs.services.OtherRequestListFileDatasource;
import ku.cs.services.ResignRequestListDatasource;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.UUID;

public class UserList {
    private ArrayList<User> users;

    private StudentList studentList;
    private AdvisorList advisorList;
    private DepartmentList departmentList;
    private FacultyList facultyList;

    public UserList() { users = new ArrayList<>(); }

    public ArrayList<User> readUser() {


        return requests;
    }

    public User findUserByUsername(String username) {
        for (User user : users) {
            if (user.isUsername(username)) {
                return user;
            }
        }
        return null;
    }

    public boolean isPasswordCorrect(User user, String password) {
        return user.getPassword().equals(password);
    }

    public void addUser (String username, String password, String name, LocalDateTime date, String status, String profile, String role, UUID uuid) {
        User exist = findUserByUsername(username);
        if (exist == null) {
            users.add(new User(username, password, name, date, status, profile, role, uuid));
        }
    }

    public boolean changePassword(String username, String oldPassword, String newPassword) {
        User exist = findUserByUsername(username);
        if (exist != null && exist.validatePassword(oldPassword)) {
            exist.setPassword(newPassword);
            return true;
        }
        return false;
    }

    public User login(String username, String password) {
        User exist = findUserByUsername(username);
        if(exist != null && exist.validatePassword(password)) {
            return exist;
        }
        return null;
    }



    public ArrayList<User> getUsers() {
        return users;
    }

}
