package Ex14;

public class DigitsPrinter {

    public static void printDigitsLeftToRight(int n) {
        if (n < 10) {
            System.out.print(n + " ");
        } else {
            printDigitsLeftToRight(n / 10);
            System.out.print(n % 10 + " ");
        }
    }
}
