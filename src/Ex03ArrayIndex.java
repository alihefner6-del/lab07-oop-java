import java.util.InputMismatchException;
import java.util.Scanner;

public class Ex03ArrayIndex {
    public static void main(String[] args) {
        int[] numbers = {10, 20, 30, 40, 50};

        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter index: ");
            int index = scanner.nextInt();
            System.out.println("value: " + numbers[index]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Index out of range");
        } catch (InputMismatchException e) {
            System.out.println("Not a valid integer");
        }
    }
}