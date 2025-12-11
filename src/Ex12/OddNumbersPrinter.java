package Ex12;

import java.util.Scanner;

public class OddNumbersPrinter {
    private static Scanner scanner = new Scanner(System.in);

    public static void printOddNumbers() {
        System.out.println("Нечетные числа из последовательности:");
        printOddNumbersHelper();
        scanner.close();
    }

    private static void printOddNumbersHelper() {
        int num = scanner.nextInt();

        if (num == 0) {
            return;
        }

        if (num % 2 == 1) { // Проверка на нечетность
            System.out.println(num);
        }

        printOddNumbersHelper();
    }
}