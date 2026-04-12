package module13;

import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.function.*;

public class Tasks_2_3 {

    public static DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM.dd.yy");
    // TODO: declare a Function<LocalDate, String> that formats a date with the formatter
    public static Function<LocalDate, String> FORMATTER = (date) -> {
        if (date == null) return null;
        return date.format(formatter);
    };
    public static String format(LocalDate date) { return FORMATTER.apply(date); }

    public static void main(String[] args) {

        // Task 2
        System.out.println("Standard format: " + LocalDate.now());
        System.out.println("Formatted: " + format(LocalDate.now()));

        // Task 3
        /*int year = LocalDateTime.now().getYear();
        System.out.println(isLeap(year));*/
        LocalDate date = LocalDate.now();
        date = date.plusYears(0);
        System.out.printf("The year '%d' is %s%n", date.getYear(), date.isLeapYear() ? "leap" : "not leap");
    }
    /*public static boolean isLeap(int year){
        return year % 400 == 0 || (year % 4 == 0 && year % 100 != 0);
    }*/
}
