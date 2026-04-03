package module11.task3;

import module9.Person;

import java.util.Iterator;
import java.util.List;

public class Student implements Comparable<Student>{
    private String name;
    private int course;

    public Student(String name, int course) {
        this.name = name;
        this.course = course;
    }

    public static void printStudents(List<Student> list, int course) {
        Iterator<Student> it = list.iterator();
        System.out.printf("Students in course %d:\n", course);
        while (it.hasNext()) {
            Student s = it.next();
            if(s.course == course) System.out.println(s.getName());
        }
    }

    @Override
    public int compareTo(Student s) {
        int courseCompare = Integer.compare(this.course, s.course);
        if(courseCompare != 0) return courseCompare;

        return this.name.compareTo(s.name);
    }

    @Override
    public String toString() {
        return  name + "(course = " + course + ")";
    }

    public String getName() {
        return name;
    }

    public int getCourse() {
        return course;
    }
}
