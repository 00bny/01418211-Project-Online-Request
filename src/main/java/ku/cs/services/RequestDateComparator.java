package ku.cs.services;

import ku.cs.models.Request;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Comparator;

public class RequestDateComparator implements Comparator<Request> {
    @Override
    public int compare(Request o1, Request o2) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy'T'HH:mm:ss");
        LocalDateTime date1 = LocalDateTime.parse(o1.getDate(), formatter);
        LocalDateTime date2 = LocalDateTime.parse(o2.getDate(), formatter);
        return date2.compareTo(date1);
    }
}
