package module8.task1;

import java.util.Scanner;

public class Division {
    public static final Scanner SCANNER = new Scanner(System.in);

    public static void main(String[] args){
        System.out.println(div(input("Input dividend:"), input("Input divisor:")));
    }

    public static double div(double a, double b){
        while(b == 0.0){
            System.out.println("Divisor shouldn't be zero");
            b = input("Input divisor:");
        }
        return Math.round((a / b) * 100)/100.;
    }

    public static double input(String str){
        double d;
        while(true){
            try{
                System.out.println(str);
                d = Double.parseDouble(SCANNER.nextLine());
                return d;
            }catch(IllegalArgumentException e){
                System.out.println("Illegal argument! Please input double number.");
            }
        }
    }
}

