package module3;

import inputCheckException.InputChecker;

public class Person {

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
        changeName(InputChecker.inputString("Input first name:"), "");
        changeName("", InputChecker.inputString("Input last name:"));
        this.birthYear = InputChecker.inputInteger("Input year of birth:");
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
        while(birthYear < 1950) {
            birthYear = InputChecker.inputInteger("Impossible year of birth!\nInput year of birth:");
        }
        this.birthYear = birthYear;
    }
}

class Main{
    public static void main(String[] args) {
        Person[] p = new Person[5];

        for (int i = 0; i < p.length; i++) {
            p[i] = new Person();
            p[i].setFirstName(InputChecker.inputString("Input first name:"));
            p[i].setLastName(InputChecker.inputString("Input last name:"));
            p[i].setBirthYear(InputChecker.inputInteger("Input year of birth:"));
        }

       /* p[1] = new Person("Den", "Two");
        p[1].setBirthYear(2002);

        p[2] = new Person("Ann", "Three");
        p[2].setBirthYear(2003);

        p[3] = new Person("Jack", "Four");
        p[3].setBirthYear(2004);

        p[4] = new Person("Unknown", "Five");*/

        for(Person per: p){
            per.output();
        }

        p[p.length-1].input();
        p[p.length-1].output();
    }
}
