package module12;

import java.util.*;

public class Task1 {
    public static final Scanner SCANNER = new Scanner(System.in);

    public static void main(String[] args) {
        String str, regex = "[^\\p{L}\\p{N}_]", second;
        do {
            System.out.println("Input sentence, that consists of five words:");
            str = SCANNER.nextLine();
        } while (!str.matches(regex + "*([\\p{L}\\p{N}_]+" + regex + "+){5}"));

        List<String> words = new ArrayList<>(Arrays.asList(str.split(regex + "+")));
        short im = 0, max = (short) words.get(0).length();
        for (short i = 0; i < words.size(); i++) {
            if (words.get(i).isEmpty()) {
                words.remove(i);
            }
            if (words.get(i).length() > max) {
                max = (short) words.get(i).length();
                im = i;
            }
        }
        System.out.printf("The longest word is '%s', with the number of letters '%d'%n", words.get(im), max);
        second = words.get(1);
        System.out.printf("Second word is '%s', in reverse it is '%s'%n", second, String.valueOf(new StringBuilder(second).reverse()));
    }
}





