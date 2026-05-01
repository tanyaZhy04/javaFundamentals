package module16.Serialization;

import java.io.Serial;
import java.io.Serializable;

class Student implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    private static int count = 0;

    private int id;
    protected static String bachelor;
    private String name;
    private transient String password;

    public Student(String bachelor, String name, String password) {
        Student.bachelor = bachelor;
        this.id = ++count;
        this.name = name;
        this.password = password;
    }

    public String toString() {
        return "Fac: " + bachelor + ", id: " + id + ", name: " + name + ", pas: " + password;
    }
}
