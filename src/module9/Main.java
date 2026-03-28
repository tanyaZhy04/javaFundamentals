package module9;

public class Main {
    public static void main(String[] args) {
        Student s1 = new Student(new Person.FullName("Alice", "White"), 20, 3);
        Student s2 = new Student(new Person.FullName("Alan", "Dark"), 21, 3);

        System.out.println(s1.info());
        System.out.println(s2.info());

        Student s3 = s1.clone();
        s3.setCourse(4);
        s3.getFullName().setFirstName("Jack");
        System.out.println(s3.info());
    }
}
