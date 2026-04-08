import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;

public class Test {
    public static void main(String[] args) {
        String DEFAULT_DATE_FORMAT = "yyyy-MM-dd";
        String DEFAULT_TIME_FORMAT = "HH:mm:ss";
        DateTimeFormatter DEFAULT_DATE_TIME_FORMATTER = new DateTimeFormatterBuilder()
                .appendPattern(DEFAULT_DATE_FORMAT)
                .optionalStart().appendLiteral(' ').optionalEnd()
                .optionalStart().appendLiteral('T').optionalEnd()
                .appendPattern(DEFAULT_TIME_FORMAT)
                .toFormatter();
        
        System.out.println(LocalDateTime.parse("2025-08-25T16:03:20", DEFAULT_DATE_TIME_FORMATTER));
    }
}