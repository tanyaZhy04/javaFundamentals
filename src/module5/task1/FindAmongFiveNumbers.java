package module5.task1;

import inputCheckException.InputChecker;

import java.util.Scanner;

public class FindAmongFiveNumbers {

    public static int searchPositionOfSecondPositive(int[] nums){
        int index = -1;
        for (int i = 0, counter = 0; i < nums.length; i++) {
            if(nums[i] > 0){
                counter++;
            }
            if(counter == 2) {
                index = i;
                break;
            }
        }
        return index;
    }

    public static int[] positionAndValueOfMin(int[] nums){
        int index = 0;
        int value = nums[index];
        for(int i = 0; i < nums.length; i++){
            if(nums[i] < value){
                value = nums[i];
                index = i;
            }
        }
        return new int[]{value, index};
    }

    public static int productOfEvenNumbers(int[] nums){
        int product = 1;
        for(int num : nums){
            if(num % 2 == 0 && num != 0){
                product *= num;
            }
        }
        return product;
    }

    public static void main(String[] args) {
        int[] nums = new int[5];

        for (int i = 0; i < nums.length; i++) {
            nums[i] = InputChecker.inputInteger("Input " + (i + 1) + " number");
        }

        System.out.println("Index of the second positive : " + searchPositionOfSecondPositive(nums));
        System.out.println("Minimal value: " + positionAndValueOfMin(nums)[0]
                + ", index: " + positionAndValueOfMin(nums)[1]);
        System.out.println("Product of all even numbers (except 0): " + productOfEvenNumbers(nums));
    }
}
