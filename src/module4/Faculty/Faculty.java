package module4.Faculty;

import inputCheckException.InputChecker;

public class Faculty {
    private String name;
    private int numberOfStudents;
    private Season season;

    public void print(){
        System.out.println("Faculty name: " + name);
        System.out.println("Number of students: " + numberOfStudents);
        System.out.println("Season: " + season.getName());
        System.out.println("Academic period: " + season.getAcademicPeriod());
    }

    public void inputFaculty(){
        setName(InputChecker.inputString("Input faculty name: "));
        setNumberOfStudents(InputChecker.inputInteger("Input number of students: "));
        setSeason(InputChecker.inputFromEnum("Input season: ", Season.class));
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setNumberOfStudents(int numberOfStudents) {
        this.numberOfStudents = numberOfStudents;
    }

    public void setSeason(Season season) {
        this.season = season;
    }
}



