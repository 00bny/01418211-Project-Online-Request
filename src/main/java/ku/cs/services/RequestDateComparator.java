package ku.cs.services;

import ku.cs.models.Request;

import java.util.Comparator;

public class RequestDateComparator implements Comparator<Request> {
    @Override
    public int compare(Request o1, Request o2) {
        return o2.getDate().compareTo(o1.getDate());
    }
}
