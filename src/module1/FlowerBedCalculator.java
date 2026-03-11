package module1;

import java.util.Scanner;

public class FlowerBedCalculator {
    public static final Scanner SCANNER =  new Scanner(System.in);

    public static void main(String[] args) {
        int radius = SCANNER.nextInt();
        double perimeter = 2 * Math.PI * radius;
        double area = Math.PI * radius * radius;
        System.out.printf("Perimeter is %.2f\n", perimeter);
        System.out.printf("Area is %.2f\n", area);
    }
}
