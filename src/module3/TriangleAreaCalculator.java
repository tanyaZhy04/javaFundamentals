package module3;

import inputCheckException.InputChecker;

public class TriangleAreaCalculator {
    public static void main(String[] args) {
        int[] s = new int[3];
        double area;
        double p = 0;
        for(int i = 0; i < 3; i++){
            s[i] = InputChecker.inputInteger("Input side %d: ".formatted(i + 1));
            p += s[i];
        }
        p /= 2;
        area = Math.sqrt(p*(p-s[0])*(p-s[1])*(p-s[2]));
        System.out.printf("The area of the triangle is %.2f", area);
    }
}
