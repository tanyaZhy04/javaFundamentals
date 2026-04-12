package module12;

import java.util.Scanner;

public class Task2 {
    public static final Scanner SCANNER = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.println("Input string with many consecutive spaces:");
        String str = SCANNER.nextLine();
        str = str.replaceAll("\\s+", " ");
        System.out.println(str);
    }
}
