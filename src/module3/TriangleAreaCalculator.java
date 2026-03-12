package module3;

import java.util.Scanner;

public class TriangleAreaCalculator {
     public static final Scanner SCANNER = new Scanner(System.in);
    public static void main(String[] args) {
        int[] s = new int[3];
        double area;
        double p = 0;
        for(int i = 0; i < 3; i++){
            System.out.printf(" Input side %d: \n", i + 1);
            s[i] = SCANNER.nextInt();
            p += s[i];
        }
        p /= 2;
        area = Math.sqrt(p*(p-s[0])*(p-s[1])*(p-s[2]));
        System.out.printf("The area of the triangle is %.2f", area);
    }
}
