package module5.tests;

import module5.task3.Car;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CarTest {

    Car[] cars = new Car[]{
            new Car("Sedan", 2005, 4),
            new Car("Cabriolet", 2015, 2),
            new Car("Limousine", 2005, 8),
            new Car("SUV", 2018, 6),
            new Car("micro", 2012, 2),
            new Car("Van", 2000, 10),
            new Car("Crossover", 2017, 6),
            new Car("Universal", 2019, 5)
    };

    @Test
    void sortByYear() {
        Car[] expected = new Car[]{
                new Car("Van", 2000, 10),
                new Car("Sedan", 2005, 4),
                new Car("Limousine", 2005, 8),
                new Car("micro", 2012, 2),
                new Car("Cabriolet", 2015, 2),
                new Car("Crossover", 2017, 6),
                new Car("SUV", 2018, 6),
                new Car("Universal", 2019, 5)
        };
        assertArrayEquals(expected, Car.sortByYear(cars));
    }

    @Test
    void findByYear() {
        Car[] expected = new Car[]{
                new Car("Sedan", 2005, 4),
                new Car("Limousine", 2005, 8),
        };
        assertArrayEquals(expected, Car.findByYear(cars, 2005));
    }
}