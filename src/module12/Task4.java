package module12;

import java.util.Random;
import java.util.Scanner;

public class Task4 {
    public static final Scanner SCANNER = new Scanner(System.in);
    public static final String[] GREETINGS = new String[]{"Hello", "Hi", "Goodbye", "Bye"};

    public static void main(String[] args) {
        String pattern = "^([A-Z][a-z]+)(-[A-Z][a-z]+)* [A-Z][a-z]+(-[A-Z][a-z]+)*$";
        String[] ns, n, s;
        String fullName = "";
        while (!fullName.matches(pattern)) {
            System.out.println("""
                Input your name in format 'Name Surname'
                (if you have additional names or surnames - add them using '-',
                Ex.: Alice-Ann White-Black)""");
            fullName = SCANNER.nextLine();
        }
        ns = fullName.split(" ");
        n = ns[0].split("-");
        s = ns[1].split("-");
        greet(n);
        greet(s);
    }

    private static void greet(String[] ns) {
        int r;
        for (int i = 0; i < ns.length; i++) {
            r = (int) Math.round(Math.random() * 3);
            System.out.printf("%s, %s!%n",GREETINGS[r], ns[i]);
        }
    }
}
