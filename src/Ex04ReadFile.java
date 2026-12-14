import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Ex04ReadFile {
    public static void main(String[] args) {
        readFile("data.txt");
        readFile("missing.txt");
    }

    private static void readFile(String filePath) {
        try {
            String content = Files.readString(Path.of(filePath));
            System.out.println("=== Content of " + filePath + " ===");
            System.out.println(content);
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + filePath);
        } catch (IOException e) {
            System.out.println("File not found or cannot be read: " + filePath + " (" + e.getMessage() + ")");
        }
    }
}