package module16.task2;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class PublicToPrivate {
    public static void main(String[] args) throws IOException {
        Path pathOfSomeClass = Path.of("src", "module4", "Dog", "Dog.java");
        Path pathForWriting = Path.of("src", "module16", "task2", "NewJavaClass");
        String content = Files.readString(pathOfSomeClass);
        Files.writeString(pathForWriting, content.replaceAll(".*public(?!\\s+class)", "private"));
    }
}
