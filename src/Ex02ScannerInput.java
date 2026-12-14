import java.util.InputMismatchException;
import java.util.Scanner;

public class Ex02ScannerInput {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter an integer: ");
            int value = scanner.nextInt();
            System.out.println("You entered: " + value);
        } catch (InputMismatchException e) {
            System.out.println("Not a valid integer");
        }
    }
}