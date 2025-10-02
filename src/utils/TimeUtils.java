package utils;

import java.time.LocalTime;
import java.time.format.DateTimeParseException;

public class TimeUtils {
    public static boolean isValidTime(String time) {
        try {
            LocalTime.parse(time);
            return true;
        } catch (DateTimeParseException e) {
            return false;
        }
    }
}
