package module5.task1;

import java.util.Scanner;

public class Month {
    private static final int[] numberOfDaysInMonth = new int[]{31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
    private static final Scanner SC = new Scanner(System.in);

    public static int countNumberOfDaysInMonth(int month){
        if(month < 1 || month > 12) throw new IllegalArgumentException("Month number should belong to the gap [1, 12]");
        return numberOfDaysInMonth[month - 1];
    }

    public static void main(String[] args) {
        System.out.println("Input month number:");
        System.out.println(countNumberOfDaysInMonth(SC.nextInt()));
    }

}
