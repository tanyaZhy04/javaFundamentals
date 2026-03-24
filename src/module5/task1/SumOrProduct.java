package module5.task1;

import inputCheckException.InputChecker;

import java.util.Scanner;

public class SumOrProduct {

    public static int culcSumOrProduct(int[] nums){
        int sum = 0;
        int product = 1;
        boolean isPositive = true;
        for(int i = 0; i < 5; i++){
            if(nums[i] <= 0) {
                isPositive = false;
                break;
            }
            sum += nums[i];
        }
        if(!isPositive) {
            for(int i = 5; i < 10; i++){
                product *= nums[i];
            }
        }
        return isPositive?sum:product;
    }

    public static void main(String[] args) {
        int[] nums = new int[10];

        for (int i = 0; i < 10; i++) {
            nums[i] = InputChecker.inputInteger("Input " + (i + 1) + " number");
        }

        System.out.println("Result : " + culcSumOrProduct(nums));
    }
}
