package module5.task2;

import java.util.Scanner;

public class DoWhile {

    public static final Scanner SC = new Scanner(System.in);
    public static void main(String[] args) {
        int a, b;
        do{
            System.out.println("Input first number: ");
            a = SC.nextInt();
            SC.nextLine();
            System.out.println("Input second number: ");
            b = SC.nextInt();
            SC.nextLine();
            System.out.printf("Sum '%d' + '%d' = '%d'\n", a, b, a + b);
            System.out.println("Repeat? (yes/no)");
        }while(SC.nextLine().toLowerCase().equals("yes"));
    }
}
