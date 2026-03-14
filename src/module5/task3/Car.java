package module5.task3;

import java.util.Objects;

public class Car {
    private String type;
    private int yearOfProduction;
    private int capacity;

    public Car(String type, int yearOfProduction, int capacity) {
        this.type = type;
        this.yearOfProduction = yearOfProduction;
        this.capacity = capacity;
    }

    public static Car[] sortByYear(Car[] cars){
        for (int i = 0; i < cars.length - 1; i++) {
            for (int j = 0; j < cars.length - 1 - i; j++) {
                if(cars[j].yearOfProduction > cars[j+1].yearOfProduction){
                    Car temp = cars[j];
                    cars[j] = cars[j+1];
                    cars[j+1] = temp;
                }
            }
        }
        return cars;
    }

    public static Car[] findByYear(Car[] cars, int year){
        Car[] carsYear = new Car[cars.length], carsCut;
        int count = 0;
        for(Car c : cars){
            if(c.yearOfProduction == year) {
                carsYear[count] = c;
                count++;
            }
        }
        carsCut = new Car[count];
        for (int i = 0; i < carsCut.length; i++) {
            carsCut[i] = carsYear[i];
        }
        return carsCut;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Car car = (Car) o;
        return yearOfProduction == car.yearOfProduction && capacity == car.capacity && Objects.equals(type, car.type);
    }

    @Override
    public int hashCode() {
        return Objects.hash(type, yearOfProduction, capacity);
    }

    @Override
    public String toString() {
        return "\nCar{ " +
                "model: '" + type + '\'' +
                ", year of production: " + yearOfProduction +
                ", capacity: " + capacity +
                '}';
    }

    public String getType() {
        return type;
    }

    public int getYearOfProduction() {
        return yearOfProduction;
    }

    public int getCapacity() {
        return capacity;
    }
}
