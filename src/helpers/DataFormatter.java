package helpers;

import java.time.Instant;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;

public class DataFormatter {
    public static String formatDate(long data) {
        return Instant.ofEpochMilli(data)
                .atOffset(ZoneOffset.UTC)
                .format(DateTimeFormatter.ISO_INSTANT);
    }
}