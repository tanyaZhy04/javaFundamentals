package module1;


import inputCheckException.InputChecker;

public class FlowerBedCalculator {

    public static void main(String[] args) {
        double radius = InputChecker.inputDouble("Input radius:");
        double perimeter = 2 * Math.PI * radius;
        double area = Math.PI * radius * radius;
        System.out.printf("Perimeter is %.2f\n", perimeter);
        System.out.printf("Area is %.2f\n", area);
    }
}
