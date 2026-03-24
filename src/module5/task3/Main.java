package module5.task3;

import java.util.Arrays;
import java.util.Scanner;

public class Main {

    public static final Scanner SC = new Scanner(System.in);
    public static void main(String[] args) {
        /*Car[] cars = new Car[]{
            new Car("Sedan", 2000, 4),
            new Car("Cabriolet", 1995, 6),
            new Car("Limousine", 2000, 10),
            new Car("SUV", 2018, 8)};*/

        Car c = new Car();
        c.inputCar();

        Car[] cars = new Car[]{ c,
                new Car("Sedan", 2005, 4),
                new Car("Limousine", 2005, 8),
                new Car("Van", 2000, 10),
                new Car("micro", 2012, 2),
                new Car("Cabriolet", 2015, 2),
                new Car("Crossover", 2017, 6),
                new Car("SUV", 2018, 6),
                new Car("Universal", 2019, 5)
        };

        System.out.println("Initial cars array:\n" + Arrays.toString(cars));

        System.out.println("\nInput year of production:");
        int year = SC.nextInt();
        SC.nextLine();
        System.out.println("\nModel "+ year + " year :\n" + Arrays.toString(Car.findByYear(cars,  year)));
        System.out.println("\nSorted by year cars array:\n" + Arrays.toString(Car.sortByYear(cars)));
    }
}
