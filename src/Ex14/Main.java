package Ex14;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите натуральное число: ");
        int n = scanner.nextInt();

        System.out.println("Цифры числа слева направо:");
        Ex14.DigitsPrinter.printDigitsLeftToRight(n);

        scanner.close();
    }
}