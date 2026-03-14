package module5.task4;

import java.util.Scanner;

public class GuessTheNumber {

    public static final Scanner SC = new Scanner(System.in);
    public static void main(String[] args) {
        int num = (int)(Math.random()*100) + 1;
        int guess = 0;

        System.out.println("Guess the number from 1 to 100:");
        while(guess != num){
            guess = SC.nextInt();
            SC.nextLine();
            if(guess > num) System.out.println("Too high, try again.");
            if(guess < num) System.out.println("Too low, try again.");
        }
        System.out.println("Congratulation!!! You guessed right)");
    }
}
