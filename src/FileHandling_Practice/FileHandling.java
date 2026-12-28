/*
package FileHandling_Practice;
import java.nio.file.Files;
import java.nio.file.Path;
import java.io.IOException;
import java.nio.file.StandardOpenOption;
public class FileHandling {

        public static void main(String[] args) {

            Path path = Path.of("student.txt");

            try {
                Files.writeString(path, "Hello! I am learning Java File I/O.");
                Files.writeString(
                        path,
                        "\nI am practising File Handling.",
                        StandardOpenOption.APPEND
                );
                System.out.println("File created successfully!");
                String data = Files.readString(path);
                System.out.println(data);

            } catch (IOException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
    */
/*
package FileHandling_Practice;
import java.nio.file.Files;
import java.nio.file.Path;
import java.io.IOException;
import java.nio.file.StandardOpenOption;
public class FileHandling {

    public static void main(String[] args) {


        Path path = Path.of("student.txt");

        try {
            if (Files.exists(path)) {
                System.out.println("File exists!");

                Files.delete(path);
                System.out.println("File deleted successfully!");
            } else {
                System.out.println("File does not exist!");
            }

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
} */

package FileHandling_Practice;
import java.nio.file.Files;
import java.nio.file.Path;
import java.io.IOException;
import java.nio.file.StandardOpenOption;
public class FileHandling {

    public static void main(String[] args) {


        Path path = Path.of("student.txt");
        try {
            Files.writeString(path, "Hello! I am learning Java File I/O.");
            System.out.println("File created successfully!");
         String data =   Files.readString(path);
            System.out.println(data);
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
