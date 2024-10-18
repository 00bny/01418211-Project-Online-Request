package ku.cs.services;

import ku.cs.models.Request;
import ku.cs.models.User;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Comparator;

public class UserDateComparator implements Comparator<User> {
    @Override
    public int compare(User o1, User o2) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy'T'HH:mm:ss");
        LocalDateTime date1 = LocalDateTime.parse(o1.getDate(), formatter);
        LocalDateTime date2 = LocalDateTime.parse(o2.getDate(), formatter);
        return date2.compareTo(date1);
    }
}
