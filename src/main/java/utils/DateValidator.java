package utils;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;

/**
 * Utility class for validating date strings strictly using the yyyy-MM-dd format.
 */
public class DateValidator {
    
    // Using 'uuuu' instead of 'yyyy' for Year when ResolverStyle.STRICT is used.
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter
            .ofPattern("uuuu-MM-dd")
            .withResolverStyle(ResolverStyle.STRICT);

    /**
     * Validates if the given string is a valid date in yyyy-MM-dd format.
     * @param dateStr the date string to validate
     * @return true if valid, false otherwise
     */
    public static boolean isValid(String dateStr) {
        if (dateStr == null || dateStr.length() != 10) {
            return false;
        }
        
        try {
            // Attempt to parse the date with strict resolution
            LocalDate.parse(dateStr, DATE_FORMATTER);
            return true;
        } catch (DateTimeParseException e) {
            return false;
        }
    }
}
