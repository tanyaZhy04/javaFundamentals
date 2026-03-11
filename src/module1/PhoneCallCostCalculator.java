package module1;

import java.util.Scanner;

public class PhoneCallCostCalculator {
    public static final Scanner SCANNER =  new Scanner(System.in);

    public static void main(String[] args){
        double c1, c2, c3;
        int t1, t2, t3;
        System.out.println("Input the cost per minute for the first call: ");
        c1 = SCANNER.nextDouble();
        System.out.println("Input the cost per minute for the second call: ");
        c2 = SCANNER.nextDouble();
        System.out.println("Input the cost per minute for the third call: ");
        c3 = SCANNER.nextDouble();

        System.out.println("Input the time of the first call: ");
        t1 = SCANNER.nextInt();
        System.out.println("Input the time of the second call: ");
        t2 = SCANNER.nextInt();
        System.out.println("Input the time of the third call: ");
        t3 = SCANNER.nextInt();

        double cost1 = c1 * t1, cost2 = c2 * t2, cost3 = c3 * t3;
        double totalCost = cost1 + cost2 + cost3;
        System.out.println("Cost for the fist call - " + cost1);
        System.out.println("Cost for the second call - " + cost2);
        System.out.println("Cost for the third call - " + cost3);
        System.out.println("Total cost - " + totalCost);
    }
}
