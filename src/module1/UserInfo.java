package module1;

import inputCheckException.InputChecker;

public class UserInfo {

    public static void main(String[] args){
        String name, address;
        name = InputChecker.inputString("What is your name?");
        address = InputChecker.inputString("Where do you live, " + name + "?");
        System.out.println("Name: " + name + ", Address: " + address);
    }
}
