package inputCheckException;

import module4.Dog.Breed;

import java.util.Arrays;
import java.util.Scanner;

public class InputChecker {
    private static final Scanner SCANNER =  new Scanner(System.in);

    public static double inputDouble(String message){
        double d;
        while(true){
            try{
                System.out.println(message);
                d = Double.parseDouble(SCANNER.nextLine());
                return d;
            }catch(IllegalArgumentException e){
                System.out.println("Illegal argument! Please input double number.");
            }
        }
    }

    public static int inputInteger(String message){
        int i;
        while(true){
            try{
                System.out.println(message);
                i = Integer.parseInt(SCANNER.nextLine());
                return i;
            }catch(IllegalArgumentException e){
                System.out.println("Illegal argument! Please input integer number.");
            }
        }
    }

    public static String inputString(String message){
        String s;
        while(true){
            try{
                System.out.println(message);
                s = SCANNER.nextLine();
                if(s.isBlank()) throw new IllegalArgumentException(); // || s.matches(".*\\d.*")
                return s;
            }catch(IllegalArgumentException e){
                System.out.println("Illegal argument! Please input string.");
            }
        }
    }

    public static <E extends Enum<E>> E inputFromEnum(String message, Class<E> enumClass){
        String s;
        E enumValue;
        while(true){
            try{
                System.out.println(message);
                System.out.println("Value should be from the list:\n" + (Arrays.toString(enumClass.getEnumConstants())));
                s = SCANNER.nextLine();
                enumValue = Enum.valueOf(enumClass, s);
                return enumValue;
            }catch(IllegalArgumentException e){
                System.out.println("\nIllegal argument! Please input correct value.");
            }
        }
    }
}
