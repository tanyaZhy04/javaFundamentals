package module1;

import java.util.Scanner;

public class UserInfo {
    public static final Scanner SCANNER =  new Scanner(System.in);

    public static void main(String[] args){
        String name, address;
        System.out.println("What is your name?");
        name = SCANNER.nextLine();
        System.out.println("Where do you live, " + name + "?");
        address = SCANNER.nextLine();
        System.out.println("Name: " + name + ", Address: " + address);
    }
}
