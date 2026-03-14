package module5.task1;

import java.util.Scanner;

public class SumOrProduct {

    public static final Scanner SC = new Scanner(System.in);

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
            System.out.printf("Input %d number\n", i + 1);
            nums[i] = SC.nextInt();
            SC.nextLine();
        }

        System.out.println("Result : " + culcSumOrProduct(nums));
    }
}
