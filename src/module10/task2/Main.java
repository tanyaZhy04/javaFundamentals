package module10.task2;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Student> students = new ArrayList<>();
        students.add(new Student("Ann", 4799, 1, new int[]{5, 5, 4}));
        students.add(new Student("Alice", 4798, 1, new int[]{3, 3, 2}));
        students.add(new Student("Den", 4799, 1, new int[]{3, 2, 2}));
        students.add(new Student("Jack", 4798, 1, new int[]{3, 5, 4}));
        students.add(new Student("Bob", 4799, 1, new int[]{1, 2, 4}));
        students.add(new Student("Kate", 4798, 1, new int[]{3, 3, 4}));
        students.add(new Student("Alex", 4799, 1, new int[]{3, 4, 4}));
        students.add(new Student("Milly", 4798, 1, new int[]{3, 1, 2}));
        System.out.println(students);
        List<Student> studentsAfterCheck = Student.checkAverage(students);
        System.out.println(studentsAfterCheck);
        System.out.println(Student.printStudents(students, 4798));
        System.out.println(Student.printStudents(studentsAfterCheck, 4798));
        //System.out.println(studentsAfterCheck.get(0).info());
    }
}
