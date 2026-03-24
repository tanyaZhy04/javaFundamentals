package module8.task2;

import java.util.Arrays;
import java.util.Scanner;

public class ReadNumbers {
    private static final Scanner SCANNER = new Scanner(System.in);
    private static final int START = 1;
    public static final int END = 100;

    public static void main(String[] args) {
        int[] arr = new int[12];
        arr[0] = START;
        arr[arr.length - 1] = END;
        for (int i = 1, start = START; i < arr.length - 1; i++) {
            arr[i] = readNumber(start, END - 10 + i, i);
            start = arr[i];
        }
        printArr(arr);
    }

    private static int readNumber(int start, int end, int current){
        int i;
        while(true){
            try{
                System.out.printf("Input integer number%d from the gap (%d, %d)\n", current, start, end);
                i = Integer.parseInt(SCANNER.nextLine());
                if(i <= start || i >= end) throw new IllegalArgumentException();
                return i;
            }catch(IllegalArgumentException e){
                System.out.println("Illegal argument!");
            }
        }
    }

    private static void printArr(int[] arr){
        for (int i = 0; i < arr.length; i++) {
            System.out.printf(arr[i] + "%s", i != arr.length - 1?" < ":"");
        }
    }
}
