package module14.task2;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Employee {

    private static int count = 0;
    private int id;
    private String name;

    public Employee(String name) {
        this.id = ++count;
        this.name = name;
    }

    public String getName() {
        return name;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Employee employee)) return false;
        return Objects.equals(name, employee.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }

    public static void print(List<Employee> emps) {
        for (Employee e : emps) {
            System.out.println(e);
        }
    }

    @Override
    public String toString() {
        return id + ". Employee name ='" + name + "'";
    }

    static Optional<String> mostPopularName(Stream<Employee> employees) {
        return employees.filter(e -> {
                    return e != null && e.getName() != null;
                })
                //.filter(e -> e.getName() != null)
                .collect(Collectors.groupingBy(
                        Employee::getName,
                        Collectors.counting()))
                .entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey);
    }
}