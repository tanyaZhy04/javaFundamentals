package module11.task3;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        List<Student> students = new ArrayList<>(5);
        students.add(new Student("Ann", 1));
        students.add(new Student("Den", 2));
        students.add(new Student("Tom", 1));
        students.add(new Student("Kate", 2));
        students.add(new Student("Alice", 3));
        System.out.println(students);
        Student.printStudents(students, 2);
        Collections.sort(students);
        System.out.println(students);
    }
}
