package module13;

import java.time.LocalDate;
import java.time.Month;

public class Task4 {
    public static void main(String[] args) {
        LocalDate birthday = LocalDate.of(2000, Month.OCTOBER, 4);
        print(birthday);
    }

    public static void print(LocalDate date) {
        System.out.println("Date: " + date.toString() + ", day of week: " + date.getDayOfWeek());
        System.out.println("Date: " + (date = date.plusMonths(6)) + ", day of week: " + date.getDayOfWeek());
        System.out.println("Date: " + (date = date.plusMonths(6)) + ", day of week: " + date.getDayOfWeek());
    }
}
