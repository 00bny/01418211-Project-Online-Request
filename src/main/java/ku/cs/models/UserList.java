package ku.cs.models;

import java.util.ArrayList;

public class UserList {
    private ArrayList<User> users;

    public UserList() { users = new ArrayList<>(); }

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

    public void addUser (String name, String username, String password, String role) {
        User exist = findUserByUsername(username);
        if (exist == null) {
            users.add(new User(name, username, password, role));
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
