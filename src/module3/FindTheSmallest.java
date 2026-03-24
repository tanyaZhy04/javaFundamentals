package module3;

import inputCheckException.InputChecker;

public class FindTheSmallest {


    public static void main(String[] args) {
        int[] num = new int[3];
        for(int i = 0; i < 3; i++){
            num[i] = InputChecker.inputInteger("Input number %d: ".formatted(i + 1));
        }
        System.out.println("The smallest number is " + min(min(num[0],num[1]), num[2]));
    }

    public static int min(int a, int b){
        return a < b?a:b;
    }
}
