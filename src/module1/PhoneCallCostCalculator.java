package module1;

import inputCheckException.InputChecker;

public class PhoneCallCostCalculator {

    public static void main(String[] args){
        double[] cost = new double[]{
                InputChecker.inputDouble("Input the cost per minute for the first call: "),
                InputChecker.inputDouble("Input the cost per minute for the second call: "),
                InputChecker.inputDouble("Input the cost per minute for the third call: ")
        };
        int[] time = new int[]{
                InputChecker.inputInteger("Input the time of the first call: "),
                InputChecker.inputInteger("Input the time of the second call: "),
                InputChecker.inputInteger("Input the time of the third call: ")
        };

        double cost1 = cost[0] * time[0], cost2 = cost[1] * time[1], cost3 = cost[2] * time[2];
        double totalCost = cost1 + cost2 + cost3;
        System.out.println("Cost for the fist call - " + cost1);
        System.out.println("Cost for the second call - " + cost2);
        System.out.println("Cost for the third call - " + cost3);
        System.out.println("Total cost - " + totalCost);
    }
}
