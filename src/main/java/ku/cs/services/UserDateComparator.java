package ku.cs.services;

import ku.cs.models.User;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Comparator;

public class UserDateComparator implements Comparator<User> {
    @Override
    public int compare(User o1, User o2) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy'T'HH:mm:ss");
        String dateStr1 = o1.getDate();
        String dateStr2 = o2.getDate();

        // Handle null cases
        if (dateStr1 == null && dateStr2 == null) {
            return 0; // Both dates are null, consider them equal
        } else if (dateStr1 == null) {
            return -1; // Null date is treated as the lowest value
        } else if (dateStr2 == null) {
            return 1; // Non-null date is greater than null date
        }

        LocalDateTime date1;
        LocalDateTime date2;
        try {
            date1 = LocalDateTime.parse(dateStr1, formatter);
        } catch (DateTimeParseException e) {
            date1 = LocalDateTime.MIN;
        }

        try {
            date2 = LocalDateTime.parse(dateStr2, formatter);
        } catch (DateTimeParseException e) {
            date2 = LocalDateTime.MIN;
        }

        return date2.compareTo(date1);
    }
}
