package module4.Faculty;

import java.util.Scanner;

public class Main {

    public static final Scanner SC = new Scanner(System.in);

    public static void main(String[] args) {
        Faculty f = new Faculty();
        System.out.println("Input faculty name: ");
        f.setName(SC.nextLine());
        System.out.println("Input number of students: ");
        f.setNumberOfStudents(SC.nextInt());
        SC.nextLine();
        System.out.println("Input season: ");
        f.setSeason(Season.valueOf(SC.nextLine()));

        f.print();
    }
}
