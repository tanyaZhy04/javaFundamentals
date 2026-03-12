package module3;

import java.util.Scanner;

public class FindTheSmallest {

    public static final Scanner SCANNER = new Scanner(System.in);
    public static void main(String[] args) {
        int[] num = new int[3];
        for(int i = 0; i < 3; i++){
            System.out.printf(" Input number %d: \n", i + 1);
            num[i] = SCANNER.nextInt();
        }
        System.out.println("The smallest number is " + min(min(num[0],num[1]), num[2]));
    }

    public static int min(int a, int b){
        return a < b?a:b;
    }
}
