package module6;

public class Employee {
    private String name;
    private int age;
    private double salary;

    public Employee(String name, int age, double salary) {
        this.name = name;
        this.age = age;
        this.salary = salary;
    }

    public String report(){
        return String.format("Name: %s, Age: %d, Salary: \u20B4 %.2f", name, age, salary);
    }
}

class Developer extends Employee{

    private String position;

    public Developer(String name, int age, double salary, String position) {
        super(name, age, salary);
        this.position = position;
    }

    @Override
    public String report(){
        String s = super.report();
        s = s.substring(0, s.indexOf("Salary") - 2) + String.format(", Position: %s", position) + s.substring(s.indexOf("Salary") - 2, s.length());
        return s;
    }
}

class Main{
    public static void main(String[] args) {
        Employee[] em = new Employee[]{
                new Employee("Lesya", 28, 20000),
                new Developer("Taras", 32, 32735.35, "Average java developer")
        };
        System.out.println(em[0].report());
        System.out.println(em[1].report());
    }
}
