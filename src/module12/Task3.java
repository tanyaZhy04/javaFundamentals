package module12;

import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Task3 {
    public static final Scanner SCANNER = new Scanner(System.in);

    public static void main(String[] args) {
        Pattern p = Pattern.compile("(?<!\\w)\\$\\d+\\.\\d{2}(?!\\w)");
        Matcher m;
        String str;
        System.out.println("Input some text containing US currency format (ex.: $156.00):");
        str = "$152.25 $1150,20 1500.00 $1250.00, $0.00f f$15.00 $12.123 $12.50";
        //str = SCANNER.nextLine();
        m = p.matcher(str);
        System.out.println("Numbers that corresponds to required format:");
        while (m.find()) {
            System.out.println(m.group());
        }
    }
}
