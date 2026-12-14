public class Ex05SquareRoot {
    public static void main(String[] args) {
        printSquareRoot(9);
        printSquareRoot(-4);
    }

    public static double calculateSquareRoot(int number) {
        if (number < 0) {
            throw new IllegalArgumentException("negative number: " + number);
        }
        return Math.sqrt(number);
    }

    private static void printSquareRoot(int number) {
        try {
            double result = calculateSquareRoot(number);
            System.out.println("sqrt(" + number + ") = " + result);
        } catch (IllegalArgumentException e) {
            System.out.println("Cannot compute square root: " + e.getMessage());
        }
    }
}