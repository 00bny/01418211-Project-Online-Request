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

        // Try parsing dates
        LocalDateTime date1;
        LocalDateTime date2;
        try {
            date1 = LocalDateTime.parse(dateStr1, formatter);
        } catch (DateTimeParseException e) {
            System.err.println("Error parsing date for User 1: " + e.getMessage());
            date1 = LocalDateTime.MIN; // Use the minimum value if parsing fails
        }

        try {
            date2 = LocalDateTime.parse(dateStr2, formatter);
        } catch (DateTimeParseException e) {
            System.err.println("Error parsing date for User 2: " + e.getMessage());
            date2 = LocalDateTime.MIN; // Use the minimum value if parsing fails
        }

        // Compare the parsed dates
        return date1.compareTo(date2); // date1 is compared to date2
    }
}
