public class Ex01Division {
    public static void main(String[] args) {
        divideAndPrint(10, 2);
        divideAndPrint(10, 0);
    }

    private static void divideAndPrint(int a, int b) {
        try {
            int result = a / b;
            System.out.println(a + " / " + b + " = " + result);
        } catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero");
        }
    }
}