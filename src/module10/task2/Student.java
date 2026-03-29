package module10.task2;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

public class Student{
    private String name;
    private int group;
    private int course;
    private int[] grades;
    private double average;

    public Student(String name, int group, int course, int[] grades) {
        this.name = name;
        this.course = course;
        this.group = group;
        this.grades = grades;
        this.average = calcAvr(grades);
    }

    @Override
    public String toString() {
        return "{Name: %s, Group: %d, Course: %d, Average grade: %.2f}".formatted(name, group, course, average);
    }

    public String info(){
        String s = toString();
        return s.substring(0, s.length() - 1) + ", Grades: " + Arrays.toString(grades) + "}";
    }

    private static double calcAvr(int[] grades) {
        double sum = 0;
        for (int grade : grades) {
            sum += grade;
        }
        return Math.round((sum / grades.length) * 100) / 100.;
    }

    public static List<Student> checkAverage(List<Student> students){
        List<Student> list = new LinkedList<>(students);
        for (int i = 0; i < list.size(); i++) {
            if(list.get(i).average < 3) {
                list.remove(i--);
            }
            else list.get(i).course++;
        }
        return list;
    }

    public static List<String> printStudents(List<Student> students, int group){
        List<String> list = new ArrayList<>();
        for (int i = 0; i < students.size(); i++) {
            if(students.get(i).group == group) {
                list.add(students.get(i).name);
            }
        }
        return list;
    }
}
