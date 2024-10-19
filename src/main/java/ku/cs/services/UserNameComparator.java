package ku.cs.services;

import ku.cs.models.User;

import java.util.Comparator;

public class UserNameComparator implements Comparator<User> {
    @Override
    public int compare(User o1, User o2) {
        return o1.getUsername().toLowerCase().compareTo(o2.getUsername().toLowerCase());
    }
}