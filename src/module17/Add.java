package module17;
import java.io.*;
class Add {
    public static void main(String args[]) throws IOException {
        try(InputStream obj = new FileInputStream("data.txt")) {
            System.out.print(obj.available());
        }    }
}
