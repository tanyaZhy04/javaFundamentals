package module5.task2;

import inputCheckException.InputChecker;

public class DoWhile {

    public static void main(String[] args) {
        int a, b;
        do{
            a = InputChecker.inputInteger("Input first number: ");
            b = InputChecker.inputInteger("Input second number: ");
            System.out.printf("Sum '%d' + '%d' = '%d'\n", a, b, a + b);
        }while(InputChecker.inputString("Repeat? (yes/no)").toLowerCase().equals("yes"));
    }
}
