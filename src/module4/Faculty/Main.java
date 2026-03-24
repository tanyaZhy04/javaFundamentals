package module4.Faculty;

import java.util.Scanner;

public class Main {

    public static final Scanner SC = new Scanner(System.in);

    public static void main(String[] args) {
        Faculty f = new Faculty();
        f.inputFaculty();
        f.print();
    }
}
