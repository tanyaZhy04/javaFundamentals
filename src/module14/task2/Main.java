package module14.task2;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        List<Employee> emps = new ArrayList<>(List.of(
                new Employee("Alice"),
                new Employee("Bob"),
                new Employee("Sam"),
                new Employee("Din"),
                new Employee("Bob"),
                new Employee(null)
                ));
        emps.add(null);
        System.out.println(Employee.mostPopularName(emps.stream()));
    }
}
