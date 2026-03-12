package module3;

import java.util.Scanner;

public class Person {

    public static final Scanner SCANNER = new Scanner(System.in);

    private String firstName;
    private String lastName;
    private int birthYear;

    public Person() {}
    public Person(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public int getAge(int currentYear){
        return currentYear - birthYear;
    }

    public void input(){
        System.out.println("Input first name: ");
        changeName(SCANNER.nextLine(), "");

        System.out.println("Input last name: ");
        changeName("", SCANNER.nextLine());

        System.out.println("Input year of birth: ");
        this.birthYear = SCANNER.nextInt();
    }

    public void output(){
        System.out.println("First name: " + firstName);
        System.out.println("Last name: " + lastName);
        System.out.println("Year of birth: " + birthYear);
        System.out.println("Age: " + getAge(2026));
    }

    public void changeName(String firstName, String lastName) {
        this.firstName = firstName.isBlank()?this.firstName:firstName;
        this.lastName = lastName.isBlank()?this.lastName:lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public int getBirthYear() {
        return birthYear;
    }

    public void setBirthYear(int birthYear) {
        this.birthYear = birthYear;
    }
}

class Main{
    public static void main(String[] args) {
        Person[] p = new Person[5];

        p[0] = new Person();
        p[0].setFirstName("Alice");
        p[0].setLastName("One");
        p[0].setBirthYear(2001);

        p[1] = new Person("Den", "Two");
        p[1].setBirthYear(2002);

        p[2] = new Person("Ann", "Three");
        p[2].setBirthYear(2003);

        p[3] = new Person("Jack", "Four");
        p[3].setBirthYear(2004);

        p[4] = new Person("Unknown", "Five");

        for(Person per: p){
            per.output();
        }

        p[4].input();
        p[4].output();
    }
}
