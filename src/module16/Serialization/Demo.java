package module16.Serialization;

import java.io.*;

public class Demo {
    public static void main(String[] args) throws IOException {
        Student student = new Student("ComputerScience", "Alice", "12345");
        System.out.println(student); // save object in file
        File fw = new File("demo.bin");
        try {
            ObjectOutputStream ostream = new ObjectOutputStream(new FileOutputStream(fw));
            ostream.writeObject(student);
            ostream.close();
        } catch (IOException e) {
            System.err.println(e.getMessage());
        }
// change value of static field
        Student.bachelor = "Mathematic";
        File fr = new File("demo.bin");
        try {
            ObjectInputStream istream = new ObjectInputStream(new FileInputStream(fr));
            Student unknown = (Student) istream.readObject();
            istream.close();
            System.out.println(unknown);
        } catch (ClassNotFoundException | IOException e) {
            System.err.println(e.getMessage());
        }
    }
}