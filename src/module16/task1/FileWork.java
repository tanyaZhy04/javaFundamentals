package module16.task1;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.Comparator;

public class FileWork {
    public static void main(String[] args) throws IOException {
        Path path = Path.of("src", "module16", "task1", "text1.txt");
        String someText = """
                This is some text,
                which will be written to the file,
                and then be read!
                """;
        Files.writeString(path, someText);
        System.out.println("The file is written");

        String s = Files.readString(path);
        String[] ss = s.split("\n");
        String res = "Number of lines: " + ss.length +
                ";\nLongest line: " + Arrays.stream(ss)
                .max(Comparator.comparingInt(String::length))
                .orElse(null)
                + "\nTetiana, " + LocalDate.of(2000, 10, 4);
        Files.writeString(Path.of("src", "module16", "task1", "text2.txt"), res);
    }
}
