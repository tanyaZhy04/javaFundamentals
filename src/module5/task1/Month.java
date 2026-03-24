package module5.task1;

import inputCheckException.InputChecker;

import java.util.Scanner;

public class Month {
    private static final int[] numberOfDaysInMonth = new int[]{31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};

    public static int countNumberOfDaysInMonth(int month){
        while (true) {
            try {
                if(month < 1 || month > 12) throw new IllegalArgumentException("Month number should belong to the gap [1, 12]");
                return numberOfDaysInMonth[month - 1];
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());;
            }
            month = InputChecker.inputInteger("Input month number:");
        }
    }

    public static void main(String[] args) {
        System.out.println(countNumberOfDaysInMonth(InputChecker.inputInteger("Input month number:")));
    }

}
